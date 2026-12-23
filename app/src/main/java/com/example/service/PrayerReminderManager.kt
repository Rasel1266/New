package com.example.service

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.RingtoneManager
import android.os.Build
import androidx.core.app.NotificationCompat
import com.example.MainActivity
import com.example.data.UserSettings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class ActiveReminder(
    val prayerName: String,
    val prayerStartTime: String,
    val reminderTriggerTime: String,
    val isStrict: Boolean = true
)

class PrayerReminderManager(private val context: Context) {
    private val notificationManager =
        context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

    private val _pendingReminder = MutableStateFlow<ActiveReminder?>(null)
    val pendingReminder: StateFlow<ActiveReminder?> = _pendingReminder.asStateFlow()

    init {
        createNotificationChannel()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "নামাজের ৩০ মিনিট তাগিদ রিমাইন্ডার",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "নামাজের ওয়াক্ত শুরুর ৩০ মিনিট পর পূর্ণাঙ্গ তাগিদ ও নিশ্চয়তা স্ক্রিন"
                enableVibration(true)
                enableLights(true)
            }
            notificationManager.createNotificationChannel(channel)
        }
    }

    fun trigger30MinReminder(prayerName: String, startTime: String, settings: UserSettings) {
        val reminder = ActiveReminder(
            prayerName = prayerName,
            prayerStartTime = startTime,
            reminderTriggerTime = "ওয়াক্ত শুরুর ${settings.reminderDelayMinutes} মিনিট পর",
            isStrict = settings.strictMode
        )
        _pendingReminder.value = reminder

        // Create Full-screen Intent notification
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            putExtra("OPEN_PRAYER_CONFIRMATION", true)
            putExtra("PRAYER_NAME", prayerName)
        }

        val pendingIntent = PendingIntent.getActivity(
            context,
            1001,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val soundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)

        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle("$prayerName নামাজের তাগিদ (৩০ মিনিট অতিক্রান্ত)")
            .setContentText("আপনি কি $prayerName নামাজ আদায় করেছেন? অনুগ্রহ করে রেকর্ড নিশ্চিত করুন।")
            .setPriority(NotificationCompat.PRIORITY_MAX)
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setAutoCancel(!settings.strictMode)
            .setOngoing(settings.strictMode)
            .setContentIntent(pendingIntent)
            .setFullScreenIntent(pendingIntent, true)

        if (settings.vibration) {
            builder.setVibrate(longArrayOf(0, 500, 200, 500))
        }
        if (settings.notificationSound) {
            builder.setSound(soundUri)
        }

        notificationManager.notify(NOTIFICATION_ID, builder.build())
    }

    fun dismissReminder() {
        _pendingReminder.value = null
        notificationManager.cancel(NOTIFICATION_ID)
    }

    companion object {
        const val CHANNEL_ID = "prayer_30min_reminder_channel"
        const val NOTIFICATION_ID = 9001
    }
}
