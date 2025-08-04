package com.example.xmlespressodemo

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    
    private lateinit var nameInput: EditText
    private lateinit var emailDisplay: EditText
    private lateinit var saveButton: Button
    private lateinit var saveConfirmation: TextView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)
        
        // Настройка Action Bar
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.profile_title)
        
        initViews()
        setupClickListeners()
        loadUserData()
    }
    
    private fun initViews() {
        nameInput = findViewById(R.id.name_input)
        emailDisplay = findViewById(R.id.email_display)
        saveButton = findViewById(R.id.save_button)
        saveConfirmation = findViewById(R.id.save_confirmation)
    }
    
    private fun setupClickListeners() {
        saveButton.setOnClickListener {
            saveProfile()
        }
    }
    
    private fun loadUserData() {
        // Имитация загрузки данных пользователя
        // В реальном приложении здесь был бы запрос к API или БД
        nameInput.setText("Демо Пользователь")
        emailDisplay.setText("demo@example.com")
    }
    
    private fun saveProfile() {
        val name = nameInput.text.toString().trim()
        val email = emailDisplay.text.toString().trim()
        
        if (name.isNotEmpty() && email.isNotEmpty()) {
            // Имитация сохранения данных
            // В реальном приложении здесь был бы API запрос
            
            showSaveConfirmation()
        }
    }
    
    private fun showSaveConfirmation() {
        saveConfirmation.visibility = View.VISIBLE
        
        // Скрываем сообщение через 3 секунды
        saveConfirmation.postDelayed({
            saveConfirmation.visibility = View.GONE
        }, 3000)
    }
    
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}