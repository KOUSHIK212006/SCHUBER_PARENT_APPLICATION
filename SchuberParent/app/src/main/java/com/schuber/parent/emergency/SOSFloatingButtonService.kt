package com.schuber.parent.emergency

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.schuber.parent.R
import com.schuber.parent.common.Constants

/**
 * SOSFloatingButtonService: foreground service that keeps track of active SOS.
 * The actual floating button UI is injected by BaseActivity on every screen.
 * This service exists for persistent SOS state management (future: overlay window).
 */
class SOSFloatingButtonService : Service() {

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
        startForeground(Constants.SOS_NOTIFICATION_ID, buildNotification())
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            Constants.SOS_CHANNEL_ID,
            "SOS Emergency",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Active SOS alert notifications"
            enableVibration(true)
        }
        val nm = getSystemService(NotificationManager::class.java)
        nm.createNotificationChannel(channel)
    }

    private fun buildNotification(): Notification {
        return NotificationCompat.Builder(this, Constants.SOS_CHANNEL_ID)
            .setContentTitle("🚨 Schuber SOS Active")
            .setContentText("Your emergency alert has been sent. Help is on the way.")
            .setSmallIcon(R.drawable.ic_sos)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setOngoing(true)
            .build()
    }
}
