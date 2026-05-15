package com.example.rakshakavach.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.rakshakavach.data.model.DashboardStats
import com.example.rakshakavach.ui.components.DashboardActionCard
import com.example.rakshakavach.ui.components.InfoCard
import com.example.rakshakavach.ui.components.LargeSafetyButton
import com.example.rakshakavach.ui.components.SafetyScaffold
import com.example.rakshakavach.ui.components.ScoreProgress
import com.example.rakshakavach.ui.components.StatCard
import com.example.rakshakavach.ui.theme.RiskGreen
import com.example.rakshakavach.ui.theme.RiskOrange
import com.example.rakshakavach.ui.theme.SafetyYellow

@Composable
fun DashboardScreen(
    userName: String,
    stats: DashboardStats,
    onStartDailyCheck: () -> Unit,
    onIncidentLog: () -> Unit,
    onDailyQuiz: () -> Unit,
    onHistory: () -> Unit
) {
    SafetyScaffold(title = "Dashboard") { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Welcome, $userName",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = "Start with PPE, finish with a safer shift.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
            item {
                BoxWithConstraints {
                    if (maxWidth > 640.dp) {
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            StatCard(
                                label = "Safety Score",
                                value = "${stats.safetyScore}/100",
                                icon = Icons.Default.Star,
                                accent = SafetyYellow,
                                modifier = Modifier.weight(1f)
                            )
                            StatCard(
                                label = "Safe Streak",
                                value = "${stats.safeStreakDays} days",
                                icon = Icons.Default.CheckCircle,
                                accent = RiskGreen,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            StatCard(
                                label = "Safety Score",
                                value = "${stats.safetyScore}/100",
                                icon = Icons.Default.Star,
                                accent = SafetyYellow
                            )
                            StatCard(
                                label = "Safe Streak",
                                value = "${stats.safeStreakDays} days",
                                icon = Icons.Default.CheckCircle,
                                accent = RiskGreen
                            )
                        }
                    }
                }
            }
            item {
                InfoCard {
                    ScoreProgress(score = stats.safetyScore)
                    Text(
                        text = "${stats.completedChecks} checks, ${stats.incidentCount} incidents, ${stats.quizAverage}% average quiz score",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            item {
                LargeSafetyButton(
                    text = "Start Daily Safety Check",
                    onClick = onStartDailyCheck,
                    icon = Icons.Default.PlayArrow
                )
            }
            item {
                BoxWithConstraints {
                    if (maxWidth > 640.dp) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            DashboardActionCard(
                                title = "Incident Log",
                                subtitle = "Record near misses and hazards",
                                icon = Icons.Default.Warning,
                                onClick = onIncidentLog,
                                modifier = Modifier.weight(1f)
                            )
                            DashboardActionCard(
                                title = "Daily Quiz",
                                subtitle = "Earn score bonus points",
                                icon = Icons.Default.Info,
                                onClick = onDailyQuiz,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            DashboardActionCard(
                                title = "Incident Log",
                                subtitle = "Record near misses and hazards",
                                icon = Icons.Default.Warning,
                                onClick = onIncidentLog
                            )
                            DashboardActionCard(
                                title = "Daily Quiz",
                                subtitle = "Earn score bonus points",
                                icon = Icons.Default.Info,
                                onClick = onDailyQuiz
                            )
                        }
                    }
                }
            }
            item {
                DashboardActionCard(
                    title = "Safety History",
                    subtitle = "Review checks, incidents, quiz scores, and score progress",
                    icon = Icons.Default.CheckCircle,
                    onClick = onHistory
                )
            }
            item { Spacer(Modifier.height(18.dp)) }
        }
    }
}
