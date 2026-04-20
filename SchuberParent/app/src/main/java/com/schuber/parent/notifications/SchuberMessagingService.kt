package com.schuber.parent.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.schuber.parent.R
import com.schuber.parent.common.Constants
import com.schuber.parent.common.SessionManager
import com.schuber.parent.dashboard.HomeDashboardActivity

class SchuberMessagingService : FirebaseMessagingService() {

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        SessionManager(this).fcmToken = token
        // TODO: send token to backend
    }

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        val title = message.notification?.title ?: message.data["title"] ?: "Schuber Alert"
        val body  = message.notification?.body  ?: message.data["body"]  ?: ""
        val type  = message.data["type"] ?: "GENERAL"
        val channelId = when (type) {
            "BOARDING", "DROP" -> Constants.CHANNEL_ID_BOARDING
            "EMERGENCY", "SOS" -> Constants.CHANNEL_ID_EMERGENCY
            else               -> Constants.CHANNEL_ID_GENERAL
        }
        showNotification(title, body, channelId)
    }

    private fun showNotification(title: String, body: String, channelId: String) {
        createChannels()
        val intent = Intent(this, HomeDashboardActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val pending = PendingIntent.getActivity(
            this, 0, intent,
            PendingIntent.FLAG_ONE_SHOT or PendingIntent.FLAG_IMMUTABLE
        )
        val notification = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(title)
            .setContentText(body)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pending)
            .build()

        val nm = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        nm.notify(System.currentTimeMillis().toInt(), notification)
    }

    private fun createChannels() {
        val nm = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        listOf(
            Triple(Constants.CHANNEL_ID_BOARDING,  "Boarding Alerts",   NotificationManager.IMPORTANCE_HIGH),
            Triple(Constants.CHANNEL_ID_EMERGENCY, "Emergency Alerts",  NotificationManager.IMPORTANCE_MAX),
            Triple(Constants.CHANNEL_ID_GENERAL,   "General Alerts",    NotificationManager.IMPORTANCE_DEFAULT),
        ).forEach { (id, name, importance) ->
            if (nm.getNotificationChannel(id) == null) {
                nm.createNotificationChannel(NotificationChannel(id, name, importance))
            }
        }
    }
}
