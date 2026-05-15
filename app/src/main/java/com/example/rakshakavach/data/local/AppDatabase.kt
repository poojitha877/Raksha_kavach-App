package com.example.rakshakavach.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.rakshakavach.data.local.dao.IncidentDao
import com.example.rakshakavach.data.local.dao.QuizResultDao
import com.example.rakshakavach.data.local.dao.SafetyCheckDao
import com.example.rakshakavach.data.local.dao.UserDao
import com.example.rakshakavach.data.local.entity.IncidentEntity
import com.example.rakshakavach.data.local.entity.QuizResultEntity
import com.example.rakshakavach.data.local.entity.SafetyCheckEntity
import com.example.rakshakavach.data.local.entity.UserEntity

@Database(
    entities = [
        UserEntity::class,
        SafetyCheckEntity::class,
        IncidentEntity::class,
        QuizResultEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun safetyCheckDao(): SafetyCheckDao
    abstract fun incidentDao(): IncidentDao
    abstract fun quizResultDao(): QuizResultDao

    companion object {
        @Volatile
        private var instance: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "raksha_kavach.db"
                ).build().also { instance = it }
            }
        }
    }
}
