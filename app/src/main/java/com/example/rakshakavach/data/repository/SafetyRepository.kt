package com.example.rakshakavach.data.repository

import android.database.sqlite.SQLiteConstraintException
import com.example.rakshakavach.data.local.AppDatabase
import com.example.rakshakavach.data.local.entity.IncidentEntity
import com.example.rakshakavach.data.local.entity.QuizResultEntity
import com.example.rakshakavach.data.local.entity.SafetyCheckEntity
import com.example.rakshakavach.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow

class SafetyRepository(database: AppDatabase) {
    private val userDao = database.userDao()
    private val safetyCheckDao = database.safetyCheckDao()
    private val incidentDao = database.incidentDao()
    private val quizResultDao = database.quizResultDao()

    suspend fun registerUser(
        name: String,
        workerId: String,
        role: String,
        password: String
    ): Result<UserEntity> {
        return try {
            val user = UserEntity(
                name = name.trim(),
                workerId = workerId.trim(),
                role = role,
                password = password
            )
            val id = userDao.insertUser(user)
            Result.success(user.copy(id = id))
        } catch (_: SQLiteConstraintException) {
            Result.failure(IllegalArgumentException("Worker ID already exists."))
        }
    }

    suspend fun login(workerId: String, password: String): Result<UserEntity> {
        val user = userDao.getUserByWorkerId(workerId.trim())
        return if (user != null && user.password == password) {
            Result.success(user)
        } else {
            Result.failure(IllegalArgumentException("Invalid worker ID or password."))
        }
    }

    fun observeSafetyChecks(userId: Long): Flow<List<SafetyCheckEntity>> {
        return safetyCheckDao.observeSafetyChecks(userId)
    }

    fun observeIncidents(userId: Long): Flow<List<IncidentEntity>> {
        return incidentDao.observeIncidents(userId)
    }

    fun observeQuizResults(userId: Long): Flow<List<QuizResultEntity>> {
        return quizResultDao.observeQuizResults(userId)
    }

    suspend fun saveSafetyCheck(check: SafetyCheckEntity) {
        safetyCheckDao.insertSafetyCheck(check)
    }

    suspend fun addIncident(incident: IncidentEntity) {
        incidentDao.insertIncident(incident)
    }

    suspend fun deleteIncident(incident: IncidentEntity) {
        incidentDao.deleteIncident(incident)
    }

    suspend fun saveQuizResult(result: QuizResultEntity) {
        quizResultDao.insertQuizResult(result)
    }
}
