package com.example.backgroundservicedemo

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.backgroundservicedemo.services.DownloadService
import com.example.backgroundservicedemo.services.MusicService

class MainActivity : AppCompatActivity() {
    
    private lateinit var statusText: TextView
    private lateinit var startDownloadButton: Button
    private lateinit var stopDownloadButton: Button
    private lateinit var startMusicButton: Button
    private lateinit var stopMusicButton: Button
    
    private val NOTIFICATION_PERMISSION_REQUEST = 100
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        initViews()
        setupClickListeners()
        requestNotificationPermission()
    }
    
    private fun initViews() {
        statusText = findViewById(R.id.status_text)
        startDownloadButton = findViewById(R.id.start_download_button)
        stopDownloadButton = findViewById(R.id.stop_download_button)
        startMusicButton = findViewById(R.id.start_music_button)
        stopMusicButton = findViewById(R.id.stop_music_button)
        
        updateStatus("Сервисы остановлены")
    }
    
    private fun setupClickListeners() {
        startDownloadButton.setOnClickListener {
            startDownloadService()
        }
        
        stopDownloadButton.setOnClickListener {
            stopDownloadService()
        }
        
        startMusicButton.setOnClickListener {
            startMusicService()
        }
        
        stopMusicButton.setOnClickListener {
            stopMusicService()
        }
    }
    
    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    NOTIFICATION_PERMISSION_REQUEST
                )
            }
        }
    }
    
    private fun startDownloadService() {
        val intent = Intent(this, DownloadService::class.java)
        intent.putExtra("file_url", "https://example.com/largefile.zip")
        intent.putExtra("file_name", "demo_file.zip")
        
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(intent)
        } else {
            startService(intent)
        }
        
        updateStatus("Загрузка запущена...")
        updateButtonStates(downloadRunning = true)
    }
    
    private fun stopDownloadService() {
        val intent = Intent(this, DownloadService::class.java)
        stopService(intent)
        
        updateStatus("Загрузка остановлена")
        updateButtonStates(downloadRunning = false)
    }
    
    private fun startMusicService() {
        val intent = Intent(this, MusicService::class.java)
        intent.putExtra("track_name", "Demo Track")
        intent.putExtra("artist_name", "Demo Artist")
        
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(intent)
        } else {
            startService(intent)
        }
        
        updateStatus("Музыка играет...")
        updateButtonStates(musicRunning = true)
    }
    
    private fun stopMusicService() {
        val intent = Intent(this, MusicService::class.java)
        stopService(intent)
        
        updateStatus("Музыка остановлена")
        updateButtonStates(musicRunning = false)
    }
    
    private fun updateStatus(message: String) {
        statusText.text = message
    }
    
    private fun updateButtonStates(
        downloadRunning: Boolean = false,
        musicRunning: Boolean = false
    ) {
        startDownloadButton.isEnabled = !downloadRunning
        stopDownloadButton.isEnabled = downloadRunning
        startMusicButton.isEnabled = !musicRunning
        stopMusicButton.isEnabled = musicRunning
    }
    
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        
        when (requestCode) {
            NOTIFICATION_PERMISSION_REQUEST -> {
                if (grantResults.isNotEmpty() && 
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    updateStatus("Разрешения получены. Готов к работе!")
                } else {
                    updateStatus("Для работы сервисов нужны разрешения на уведомления")
                }
            }
        }
    }
}