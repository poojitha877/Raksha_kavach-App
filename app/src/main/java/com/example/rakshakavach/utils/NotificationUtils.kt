package com.example.rakshakavach.utils

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.example.rakshakavach.worker.SafetyReminderWorker
import java.time.Duration
import java.time.LocalDateTime
import java.util.concurrent.TimeUnit

object NotificationUtils {
    const val CHANNEL_ID = "raksha_kavach_safety_reminders"
    const val CHANNEL_NAME = "Safety reminders"
    private const val DAILY_WORK_NAME = "raksha_kavach_start_of_day_reminder"
    private const val REMINDER_HOUR = 8

    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Start-of-day PPE safety check reminders"
            }
            val manager = context.getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }

    fun scheduleDailyReminder(context: Context) {
        val request = PeriodicWorkRequestBuilder<SafetyReminderWorker>(24, TimeUnit.HOURS)
            .setInitialDelay(delayUntilNextReminderMillis(), TimeUnit.MILLISECONDS)
            .build()

        WorkManager.getInstance(context.applicationContext).enqueueUniquePeriodicWork(
            DAILY_WORK_NAME,
            ExistingPeriodicWorkPolicy.UPDATE,
            request
        )
    }

    private fun delayUntilNextReminderMillis(): Long {
        val now = LocalDateTime.now()
        var nextRun = now
            .withHour(REMINDER_HOUR)
            .withMinute(0)
            .withSecond(0)
            .withNano(0)
        if (!nextRun.isAfter(now)) {
            nextRun = nextRun.plusDays(1)
        }
        return Duration.between(now, nextRun).toMillis()
    }
}
