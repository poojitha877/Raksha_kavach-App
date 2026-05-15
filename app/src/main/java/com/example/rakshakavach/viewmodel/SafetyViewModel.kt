package com.example.rakshakavach.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.rakshakavach.data.local.AppDatabase
import com.example.rakshakavach.data.local.entity.SafetyCheckEntity
import com.example.rakshakavach.data.model.DashboardStats
import com.example.rakshakavach.data.model.SafetyTask
import com.example.rakshakavach.data.repository.SafetyRepository
import com.example.rakshakavach.utils.SafetyCatalog
import com.example.rakshakavach.utils.SafetyScoreCalculator
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@OptIn(ExperimentalCoroutinesApi::class)
class SafetyViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = SafetyRepository(AppDatabase.getDatabase(application))
    private val currentUserId = MutableStateFlow(SafetyCatalog.GUEST_USER_ID)

    val safetyChecks: StateFlow<List<SafetyCheckEntity>> = currentUserId
        .flatMapLatest { repository.observeSafetyChecks(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val incidents = currentUserId
        .flatMapLatest { repository.observeIncidents(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val quizResults = currentUserId
        .flatMapLatest { repository.observeQuizResults(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val dashboardStats: StateFlow<DashboardStats> = combine(
        safetyChecks,
        incidents,
        quizResults
    ) { checks, incidentLogs, quizHistory ->
        SafetyScoreCalculator.buildStats(checks, incidentLogs, quizHistory)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DashboardStats())

    fun setUserId(userId: Long) {
        currentUserId.value = userId
    }

    fun submitSafetyCheck(
        userId: Long,
        task: SafetyTask,
        checkedItems: Set<String>,
        onSaved: () -> Unit
    ) {
        val total = task.ppeItems.size.coerceAtLeast(1)
        val percentage = ((checkedItems.size.toFloat() / total) * 100).roundToInt()
        val riskLevel = SafetyCatalog.riskForPercentage(percentage)
        viewModelScope.launch {
            repository.saveSafetyCheck(
                SafetyCheckEntity(
                    userId = userId,
                    taskName = task.name,
                    completedItems = checkedItems.size,
                    totalItems = task.ppeItems.size,
                    safetyPercentage = percentage,
                    riskLevel = riskLevel.label,
                    dateTime = System.currentTimeMillis()
                )
            )
            onSaved()
        }
    }
}
