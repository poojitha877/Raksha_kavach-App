package com.example.rakshakavach.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.rakshakavach.data.local.entity.IncidentEntity
import com.example.rakshakavach.data.local.entity.QuizResultEntity
import com.example.rakshakavach.data.local.entity.SafetyCheckEntity
import com.example.rakshakavach.data.model.DashboardStats
import com.example.rakshakavach.ui.components.InfoCard
import com.example.rakshakavach.ui.components.SafetyScaffold
import com.example.rakshakavach.ui.components.ScoreProgress
import com.example.rakshakavach.ui.theme.RiskGreen
import com.example.rakshakavach.ui.theme.RiskOrange
import com.example.rakshakavach.ui.theme.RiskRed
import com.example.rakshakavach.utils.toDisplayDateTime

@Composable
fun SafetyHistoryScreen(
    stats: DashboardStats,
    checks: List<SafetyCheckEntity>,
    incidents: List<IncidentEntity>,
    quizResults: List<QuizResultEntity>,
    onBack: () -> Unit
) {
    SafetyScaffold(title = "Safety History", onBack = onBack) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text("Progress", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
            }
            item {
                InfoCard {
                    ScoreProgress(score = stats.safetyScore)
                    Text("Safe streak: ${stats.safeStreakDays} days")
                    Text("Completed checks: ${stats.completedChecks}")
                }
            }
            item { SectionTitle("Completed safety checks") }
            if (checks.isEmpty()) {
                item { EmptyHistoryCard("No safety checks saved yet.") }
            } else {
                items(checks, key = { it.id }) { check ->
                    InfoCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(check.taskName, style = MaterialTheme.typography.titleMedium)
                                Text(check.dateTime.toDisplayDateTime(), color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            RiskBadge(check.riskLevel)
                        }
                        Text("${check.completedItems}/${check.totalItems} PPE items confirmed")
                        Text("${check.safetyPercentage}% completion")
                    }
                }
            }
            item { SectionTitle("Incident logs") }
            if (incidents.isEmpty()) {
                item { EmptyHistoryCard("No incident logs saved yet.") }
            } else {
                items(incidents, key = { it.id }) { incident ->
                    InfoCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(incident.taskName, style = MaterialTheme.typography.titleMedium)
                                Text(incident.incidentType, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            SeverityBadge(incident.severity)
                        }
                        Text(incident.description)
                        Text(incident.dateTime.toDisplayDateTime(), color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            item { SectionTitle("Quiz scores") }
            if (quizResults.isEmpty()) {
                item { EmptyHistoryCard("No quiz results saved yet.") }
            } else {
                items(quizResults, key = { it.id }) { result ->
                    InfoCard {
                        Text(
                            "Score: ${result.score}/${result.totalQuestions}",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(result.dateTime.toDisplayDateTime(), color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            item { Spacer(Modifier.height(18.dp)) }
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(text, style = MaterialTheme.typography.titleLarge)
}

@Composable
private fun EmptyHistoryCard(text: String) {
    InfoCard {
        Text(text, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun RiskBadge(riskLevel: String) {
    val color = when (riskLevel) {
        "High Risk" -> RiskRed
        "Medium Risk" -> RiskOrange
        else -> RiskGreen
    }
    BadgeText(text = riskLevel, color = color)
}

@Composable
private fun SeverityBadge(severity: String) {
    val color = when (severity) {
        "High" -> RiskRed
        "Medium" -> RiskOrange
        else -> RiskGreen
    }
    BadgeText(text = severity, color = color)
}

@Composable
private fun BadgeText(text: String, color: Color) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = color.copy(alpha = 0.14f),
        contentColor = color
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            style = MaterialTheme.typography.labelLarge
        )
    }
}
