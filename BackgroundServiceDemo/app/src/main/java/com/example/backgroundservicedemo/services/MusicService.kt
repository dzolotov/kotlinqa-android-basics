package com.example.backgroundservicedemo.services

import android.app.*
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.example.backgroundservicedemo.MainActivity
import com.example.backgroundservicedemo.R

class MusicService : Service() {
    
    companion object {
        const val CHANNEL_ID = "music_channel"
        const val NOTIFICATION_ID = 2
    }
    
    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }
    
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val trackName = intent?.getStringExtra("track_name") ?: "Unknown Track"
        val artistName = intent?.getStringExtra("artist_name") ?: "Unknown Artist"
        
        startForeground(NOTIFICATION_ID, createMusicNotification(trackName, artistName))
        
        // В реальном приложении здесь была бы инициализация MediaPlayer
        // или ExoPlayer для воспроизведения музыки
        
        return START_STICKY // Сервис перезапустится при убийстве системой
    }
    
    override fun onDestroy() {
        super.onDestroy()
        // Здесь останавливаем воспроизведение музыки
    }
    
    override fun onBind(intent: Intent?): IBinder? = null
    
    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Music Player",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Показывает информацию о воспроизводимой музыке"
                setShowBadge(false)
            }
            
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }
    
    private fun createMusicNotification(trackName: String, artistName: String): Notification {
        val intent = Intent(this, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            this, 0, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        
        // Создаем действия для уведомления
        val pauseIntent = createPendingIntent("PAUSE")
        val nextIntent = createPendingIntent("NEXT")
        val prevIntent = createPendingIntent("PREVIOUS")
        
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle(trackName)
            .setContentText(artistName)
            .setSmallIcon(android.R.drawable.ic_media_play)
            // В реальном приложении - обложка альбома
            .setContentIntent(pendingIntent)
            .setDeleteIntent(createPendingIntent("STOP"))
            .addAction(android.R.drawable.ic_media_previous, "Previous", prevIntent)
            .addAction(android.R.drawable.ic_media_pause, "Pause", pauseIntent)
            .addAction(android.R.drawable.ic_media_next, "Next", nextIntent)
            .setOngoing(true)
            .build()
    }
    
    private fun createPendingIntent(action: String): PendingIntent {
        val intent = Intent(this, MusicService::class.java).apply {
            this.action = action
        }
        return PendingIntent.getService(
            this, action.hashCode(), intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }
}