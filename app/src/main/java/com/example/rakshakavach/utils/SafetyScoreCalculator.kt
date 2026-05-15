package com.example.rakshakavach.utils

import com.example.rakshakavach.data.local.entity.IncidentEntity
import com.example.rakshakavach.data.local.entity.QuizResultEntity
import com.example.rakshakavach.data.local.entity.SafetyCheckEntity
import com.example.rakshakavach.data.model.DashboardStats
import java.time.LocalDate
import kotlin.math.roundToInt

object SafetyScoreCalculator {
    fun buildStats(
        checks: List<SafetyCheckEntity>,
        incidents: List<IncidentEntity>,
        quizResults: List<QuizResultEntity>
    ): DashboardStats {
        val perfectCheckBonus = checks.count { it.safetyPercentage == 100 } * 4
        val quizBonus = quizResults.sumOf { result ->
            ((result.score.toFloat() / result.totalQuestions.coerceAtLeast(1)) * 6).roundToInt()
        }
        val incidentPenalty = incidents.sumOf { incident ->
            when (incident.severity) {
                "High" -> 7
                "Medium" -> 3
                else -> 1
            }
        }
        val score = (60 + perfectCheckBonus + quizBonus - incidentPenalty).coerceIn(0, 100)
        val quizAverage = if (quizResults.isEmpty()) {
            0
        } else {
            quizResults.map {
                ((it.score.toFloat() / it.totalQuestions.coerceAtLeast(1)) * 100).roundToInt()
            }.average().roundToInt()
        }

        return DashboardStats(
            safetyScore = score,
            safeStreakDays = calculateSafeStreak(checks),
            completedChecks = checks.size,
            incidentCount = incidents.size,
            quizAverage = quizAverage
        )
    }

    private fun calculateSafeStreak(checks: List<SafetyCheckEntity>): Int {
        val perfectDates = checks
            .filter { it.safetyPercentage == 100 }
            .map { it.dateTime.toLocalDate() }
            .toSet()
        var streak = 0
        var cursor = LocalDate.now()
        while (perfectDates.contains(cursor)) {
            streak += 1
            cursor = cursor.minusDays(1)
        }
        return streak
    }
}
