package com.example.rakshakavach.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "safety_checks")
data class SafetyCheckEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val userId: Long,
    val taskName: String,
    val completedItems: Int,
    val totalItems: Int,
    val safetyPercentage: Int,
    val riskLevel: String,
    val dateTime: Long
)
