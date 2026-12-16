package com.example.prayeralarm

import android.app.Service
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import android.os.Build
import android.os.IBinder
import android.provider.Settings

class AlarmSoundService : Service() {

    private var player: MediaPlayer? = null

    override fun onCreate() {
        super.onCreate()

        val channel = NotificationChannel(
            "prayer_alarm",
            "تنبيهات الصلاة",
            NotificationManager.IMPORTANCE_HIGH
        )

        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(channel)

        val notification = Notification.Builder(this, "prayer_alarm")
            .setContentTitle("منبّه صلاتي")
            .setContentText("حان وقت الصلاة")
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setOngoing(true)
            .build()

        startForeground(1001, notification)
    }

    override fun onStartCommand(
        intent: Intent?,
        flags: Int,
        startId: Int
    ): Int {

        val sound = intent?.getStringExtra("sound")

        val uri = sound?.let { Uri.parse(it) }
            ?: Settings.System.DEFAULT_ALARM_ALERT_URI

        try {
            player?.release()

            player = MediaPlayer().apply {
                setDataSource(this@AlarmSoundService, uri)
                isLooping = true
                prepare()
                start()
            }

        } catch (_: Exception) {
            stopSelf()
        }

        return START_NOT_STICKY
    }

    override fun onDestroy() {
        player?.release()
        player = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
