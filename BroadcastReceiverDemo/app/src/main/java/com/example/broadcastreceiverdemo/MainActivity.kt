package com.example.broadcastreceiverdemo

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.net.ConnectivityManager
import android.os.Bundle
import android.widget.Button
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.example.broadcastreceiverdemo.receivers.NetworkReceiver
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {
    
    private lateinit var statusText: TextView
    private lateinit var eventsLog: TextView
    private lateinit var eventsScrollView: ScrollView
    private lateinit var sendBroadcastButton: Button
    private lateinit var clearLogButton: Button
    
    private lateinit var networkReceiver: NetworkReceiver
    private lateinit var customReceiver: BroadcastReceiver
    
    private val dateFormat = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        initViews()
        setupReceivers()
        setupClickListeners()
        
        addLogEntry("Приложение запущено")
    }
    
    private fun initViews() {
        statusText = findViewById(R.id.status_text)
        eventsLog = findViewById(R.id.events_log)
        eventsScrollView = findViewById(R.id.events_scroll_view)
        sendBroadcastButton = findViewById(R.id.send_broadcast_button)
        clearLogButton = findViewById(R.id.clear_log_button)
        
        statusText.text = "Слушаем системные события..."
    }
    
    private fun setupReceivers() {
        // Динамический receiver для сети
        networkReceiver = NetworkReceiver { isConnected ->
            val status = if (isConnected) "подключен" else "отключен"
            addLogEntry("📶 Интернет $status")
            updateStatus("Интернет: $status")
        }
        
        // Локальный broadcast receiver для пользовательских событий
        customReceiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context?, intent: Intent?) {
                when (intent?.action) {
                    "com.example.CUSTOM_EVENT" -> {
                        val message = intent.getStringExtra("message") ?: "Нет сообщения"
                        addLogEntry("📢 Пользовательское событие: $message")
                    }
                }
            }
        }
    }
    
    private fun setupClickListeners() {
        sendBroadcastButton.setOnClickListener {
            sendCustomBroadcast()
        }
        
        clearLogButton.setOnClickListener {
            clearLog()
        }
    }
    
    override fun onResume() {
        super.onResume()
        registerReceivers()
    }
    
    override fun onPause() {
        super.onPause()
        unregisterReceivers()
    }
    
    private fun registerReceivers() {
        // Регистрируем динамический receiver для сети
        val networkFilter = IntentFilter().apply {
            addAction(ConnectivityManager.CONNECTIVITY_ACTION)
        }
        registerReceiver(networkReceiver, networkFilter)
        
        // Регистрируем локальный broadcast receiver
        val customFilter = IntentFilter("com.example.CUSTOM_EVENT")
        LocalBroadcastManager.getInstance(this)
            .registerReceiver(customReceiver, customFilter)
        
        addLogEntry("✅ Receivers зарегистрированы")
    }
    
    private fun unregisterReceivers() {
        try {
            unregisterReceiver(networkReceiver)
            LocalBroadcastManager.getInstance(this)
                .unregisterReceiver(customReceiver)
            addLogEntry("❌ Receivers отписались")
        } catch (e: Exception) {
            // Receivers уже были отписаны
        }
    }
    
    private fun sendCustomBroadcast() {
        val intent = Intent("com.example.CUSTOM_EVENT").apply {
            putExtra("message", "Тестовое сообщение ${System.currentTimeMillis()}")
        }
        
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent)
        addLogEntry("📤 Отправлен custom broadcast")
    }
    
    private fun addLogEntry(message: String) {
        val timestamp = dateFormat.format(Date())
        val logEntry = "[$timestamp] $message\n"
        
        runOnUiThread {
            eventsLog.append(logEntry)
            eventsScrollView.post {
                eventsScrollView.fullScroll(ScrollView.FOCUS_DOWN)
            }
        }
    }
    
    private fun updateStatus(message: String) {
        runOnUiThread {
            statusText.text = message
        }
    }
    
    private fun clearLog() {
        eventsLog.text = ""
        addLogEntry("Лог очищен")
    }
}