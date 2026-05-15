package com.example.rakshakavach.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.rakshakavach.ui.screens.DashboardScreen
import com.example.rakshakavach.ui.screens.IncidentLogScreen
import com.example.rakshakavach.ui.screens.LandingScreen
import com.example.rakshakavach.ui.screens.LoginScreen
import com.example.rakshakavach.ui.screens.QuizScreen
import com.example.rakshakavach.ui.screens.RegisterScreen
import com.example.rakshakavach.ui.screens.SafetyChecklistScreen
import com.example.rakshakavach.ui.screens.SafetyHistoryScreen
import com.example.rakshakavach.ui.screens.SplashScreen
import com.example.rakshakavach.ui.screens.TaskSelectorScreen
import com.example.rakshakavach.utils.SafetyCatalog
import com.example.rakshakavach.viewmodel.AuthViewModel
import com.example.rakshakavach.viewmodel.IncidentViewModel
import com.example.rakshakavach.viewmodel.QuizViewModel
import com.example.rakshakavach.viewmodel.SafetyViewModel

private object Routes {
    const val Splash = "splash"
    const val Landing = "landing"
    const val Login = "login"
    const val Register = "register"
    const val Dashboard = "dashboard/{userId}/{userName}"
    const val TaskSelector = "tasks/{userId}/{userName}"
    const val Checklist = "checklist/{userId}/{userName}/{taskName}"
    const val Incident = "incident/{userId}/{userName}"
    const val Quiz = "quiz/{userId}/{userName}"
    const val History = "history/{userId}/{userName}"

    fun dashboard(userId: Long, userName: String) = "dashboard/$userId/${Uri.encode(userName)}"
    fun tasks(userId: Long, userName: String) = "tasks/$userId/${Uri.encode(userName)}"
    fun checklist(userId: Long, userName: String, taskName: String) =
        "checklist/$userId/${Uri.encode(userName)}/${Uri.encode(taskName)}"
    fun incident(userId: Long, userName: String) = "incident/$userId/${Uri.encode(userName)}"
    fun quiz(userId: Long, userName: String) = "quiz/$userId/${Uri.encode(userName)}"
    fun history(userId: Long, userName: String) = "history/$userId/${Uri.encode(userName)}"
}

@Composable
fun AppNavigation(
    authViewModel: AuthViewModel = viewModel(),
    safetyViewModel: SafetyViewModel = viewModel(),
    incidentViewModel: IncidentViewModel = viewModel(),
    quizViewModel: QuizViewModel = viewModel()
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.Splash) {
        composable(Routes.Splash) {
            SplashScreen(
                onFinished = {
                    navController.navigate(Routes.Landing) {
                        popUpTo(Routes.Splash) { inclusive = true }
                    }
                }
            )
        }
        composable(Routes.Landing) {
            LandingScreen(
                onLogin = { navController.navigate(Routes.Login) },
                onRegister = { navController.navigate(Routes.Register) },
                onGuest = {
                    navController.navigateToDashboard(
                        SafetyCatalog.GUEST_USER_ID,
                        SafetyCatalog.GUEST_NAME
                    )
                }
            )
        }
        composable(Routes.Register) {
            RegisterScreen(
                viewModel = authViewModel,
                onBack = { navController.popBackStack() },
                onRegistered = { user ->
                    navController.navigateToDashboard(user.id, user.name)
                }
            )
        }
        composable(Routes.Login) {
            LoginScreen(
                viewModel = authViewModel,
                onBack = { navController.popBackStack() },
                onLoggedIn = { user ->
                    navController.navigateToDashboard(user.id, user.name)
                }
            )
        }
        composable(
            route = Routes.Dashboard,
            arguments = routeUserArguments()
        ) { backStackEntry ->
            val userId = backStackEntry.userId()
            val userName = backStackEntry.userName()
            LaunchedEffect(userId) {
                safetyViewModel.setUserId(userId)
                incidentViewModel.setUserId(userId)
            }
            val stats by safetyViewModel.dashboardStats.collectAsState()
            DashboardScreen(
                userName = userName,
                stats = stats,
                onStartDailyCheck = { navController.navigate(Routes.tasks(userId, userName)) },
                onIncidentLog = { navController.navigate(Routes.incident(userId, userName)) },
                onDailyQuiz = { navController.navigate(Routes.quiz(userId, userName)) },
                onHistory = { navController.navigate(Routes.history(userId, userName)) }
            )
        }
        composable(
            route = Routes.TaskSelector,
            arguments = routeUserArguments()
        ) { backStackEntry ->
            val userId = backStackEntry.userId()
            val userName = backStackEntry.userName()
            TaskSelectorScreen(
                tasks = SafetyCatalog.tasks,
                onBack = { navController.popBackStack() },
                onTaskSelected = { task ->
                    navController.navigate(Routes.checklist(userId, userName, task.name))
                }
            )
        }
        composable(
            route = Routes.Checklist,
            arguments = routeUserArguments() + navArgument("taskName") {
                type = NavType.StringType
            }
        ) { backStackEntry ->
            val userId = backStackEntry.userId()
            val task = SafetyCatalog.taskByName(backStackEntry.taskName())
            SafetyChecklistScreen(
                task = task,
                onBack = { navController.popBackStack() },
                onSubmit = { checkedItems, onSaved ->
                    safetyViewModel.submitSafetyCheck(
                        userId = userId,
                        task = task,
                        checkedItems = checkedItems,
                        onSaved = onSaved
                    )
                }
            )
        }
        composable(
            route = Routes.Incident,
            arguments = routeUserArguments()
        ) { backStackEntry ->
            val userId = backStackEntry.userId()
            LaunchedEffect(userId) { incidentViewModel.setUserId(userId) }
            IncidentLogScreen(
                userId = userId,
                viewModel = incidentViewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(
            route = Routes.Quiz,
            arguments = routeUserArguments()
        ) { backStackEntry ->
            val userId = backStackEntry.userId()
            val userName = backStackEntry.userName()
            QuizScreen(
                userId = userId,
                viewModel = quizViewModel,
                onBack = { navController.popBackStack() },
                onDashboard = {
                    navController.popBackStack(
                        route = Routes.dashboard(userId, userName),
                        inclusive = false
                    )
                }
            )
        }
        composable(
            route = Routes.History,
            arguments = routeUserArguments()
        ) { backStackEntry ->
            val userId = backStackEntry.userId()
            LaunchedEffect(userId) { safetyViewModel.setUserId(userId) }
            val stats by safetyViewModel.dashboardStats.collectAsState()
            val checks by safetyViewModel.safetyChecks.collectAsState()
            val incidents by safetyViewModel.incidents.collectAsState()
            val quizResults by safetyViewModel.quizResults.collectAsState()
            SafetyHistoryScreen(
                stats = stats,
                checks = checks,
                incidents = incidents,
                quizResults = quizResults,
                onBack = { navController.popBackStack() }
            )
        }
    }
}

private fun NavController.navigateToDashboard(userId: Long, userName: String) {
    navigate(Routes.dashboard(userId, userName)) {
        popUpTo(Routes.Landing)
        launchSingleTop = true
    }
}

private fun routeUserArguments() = listOf(
    navArgument("userId") { type = NavType.LongType },
    navArgument("userName") { type = NavType.StringType }
)

private fun androidx.navigation.NavBackStackEntry.userId(): Long {
    return arguments?.getLong("userId") ?: SafetyCatalog.GUEST_USER_ID
}

private fun androidx.navigation.NavBackStackEntry.userName(): String {
    return Uri.decode(arguments?.getString("userName") ?: SafetyCatalog.GUEST_NAME)
}

private fun androidx.navigation.NavBackStackEntry.taskName(): String {
    return Uri.decode(arguments?.getString("taskName") ?: SafetyCatalog.tasks.first().name)
}
