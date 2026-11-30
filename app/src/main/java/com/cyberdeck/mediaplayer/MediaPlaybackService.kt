package com.cyberdeck.mediaplayer

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import androidx.media.app.NotificationCompat.MediaStyle

class MediaPlaybackService : Service() {

    companion object {
        const val CHANNEL_ID = "cyberdeck_media_channel"
        const val NOTIF_ID = 101
        const val ACTION_UPDATE = "com.cyberdeck.ACTION_UPDATE"
        const val ACTION_PLAY_PAUSE = "com.cyberdeck.ACTION_PLAY_PAUSE"
        const val ACTION_NEXT = "com.cyberdeck.ACTION_NEXT"
        const val ACTION_PREV = "com.cyberdeck.ACTION_PREV"

        var onMediaAction: ((String) -> Unit)? = null
    }

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_PLAY_PAUSE -> onMediaAction?.invoke("play_pause")
            ACTION_NEXT -> onMediaAction?.invoke("next")
            ACTION_PREV -> onMediaAction?.invoke("prev")
            else -> {
                val title = intent?.getStringExtra("title") ?: "CYBERDECK_OS"
                val artist = intent?.getStringExtra("artist") ?: "Dark Blue Media Player"
                val isPlaying = intent?.getBooleanExtra("isPlaying", false) ?: false
                startForeground(NOTIF_ID, buildNotification(title, artist, isPlaying))
            }
        }
        return START_STICKY
    }

    private fun buildNotification(title: String, artist: String, isPlaying: Boolean): Notification {
        val openIntent = PendingIntent.getActivity(
            this, 0, Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        val prevIntent = servicePendingIntent(ACTION_PREV, 1)
        val playPauseIntent = servicePendingIntent(ACTION_PLAY_PAUSE, 2)
        val nextIntent = servicePendingIntent(ACTION_NEXT, 3)

        val playIcon = if (isPlaying) android.R.drawable.ic_media_pause else android.R.drawable.ic_media_play
        val playLabel = if (isPlaying) "Pause" else "Play"

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_media_play)
            .setContentTitle(title)
            .setContentText(artist)
            .setColor(Color.parseColor("#041029"))
            .setColorized(true)
            .setOngoing(isPlaying)
            .setContentIntent(openIntent)
            .addAction(android.R.drawable.ic_media_previous, "Prev", prevIntent)
            .addAction(playIcon, playLabel, playPauseIntent)
            .addAction(android.R.drawable.ic_media_next, "Next", nextIntent)
            .setStyle(MediaStyle().setShowActionsInCompactView(0, 1, 2))
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .build()
    }

    private fun servicePendingIntent(action: String, reqCode: Int): PendingIntent {
        val intent = Intent(this, MediaPlaybackService::class.java).apply { this.action = action }
        return PendingIntent.getService(
            this, reqCode, intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "CYBERDECK Background Playback",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Controls for background MP3 and Video playback"
                setShowBadge(false)
            }
            getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
