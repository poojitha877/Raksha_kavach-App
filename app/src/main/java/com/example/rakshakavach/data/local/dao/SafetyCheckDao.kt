package com.example.rakshakavach.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.rakshakavach.data.local.entity.SafetyCheckEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SafetyCheckDao {
    @Insert
    suspend fun insertSafetyCheck(check: SafetyCheckEntity)

    @Query("SELECT * FROM safety_checks WHERE userId = :userId ORDER BY dateTime DESC")
    fun observeSafetyChecks(userId: Long): Flow<List<SafetyCheckEntity>>
}
