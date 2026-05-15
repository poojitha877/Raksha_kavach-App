package com.example.rakshakavach.data.model

data class DashboardStats(
    val safetyScore: Int = 60,
    val safeStreakDays: Int = 0,
    val completedChecks: Int = 0,
    val incidentCount: Int = 0,
    val quizAverage: Int = 0
)
