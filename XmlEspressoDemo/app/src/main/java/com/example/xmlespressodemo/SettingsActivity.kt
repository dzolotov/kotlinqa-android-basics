package com.example.xmlespressodemo

import android.os.Bundle
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {
    
    private lateinit var darkThemeSwitch: Switch
    private lateinit var notificationsSwitch: Switch
    private lateinit var settingsStatus: TextView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)
        
        // Настройка Action Bar
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.settings_title)
        
        initViews()
        setupSwitchListeners()
    }
    
    private fun initViews() {
//        darkThemeSwitch = findViewById(R.id.dark_theme_switch)
        notificationsSwitch = findViewById(R.id.notifications_switch)
        settingsStatus = findViewById(R.id.settings_status)
    }
    
    private fun setupSwitchListeners() {
//        darkThemeSwitch.setOnCheckedChangeListener { _, isChecked ->
//            updateStatus("Темная тема: ${if (isChecked) "включена" else "выключена"}")
//        }
        
        notificationsSwitch.setOnCheckedChangeListener { _, isChecked ->
            updateStatus("Уведомления: ${if (isChecked) "включены" else "выключены"}")
        }
    }
    
    private fun updateStatus(message: String) {
        settingsStatus.text = message
    }
    
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}