package com.example.xmlespressodemo

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    
    private lateinit var emailInput: EditText
    private lateinit var passwordInput: EditText
    private lateinit var loginButton: Button
    private lateinit var profileButton: Button
    private lateinit var settingsButton: Button
    private lateinit var listButton: Button
    private lateinit var intentsButton: Button
    private lateinit var errorMessage: TextView
    private lateinit var successMessage: TextView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        initViews()
        setupClickListeners()
    }
    
    private fun initViews() {
        emailInput = findViewById(R.id.email_input)
        passwordInput = findViewById(R.id.password_input)
        loginButton = findViewById(R.id.login_button)
        profileButton = findViewById(R.id.profile_button)
        settingsButton = findViewById(R.id.settings_button)
        listButton = findViewById(R.id.list_button)
        intentsButton = findViewById(R.id.intents_button)
        errorMessage = findViewById(R.id.error_message)
        successMessage = findViewById(R.id.success_message)
    }
    
    private fun setupClickListeners() {
        loginButton.setOnClickListener {
            performLogin()
        }
        
        profileButton.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
        
        settingsButton.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
        
        listButton.setOnClickListener {
            startActivity(Intent(this, ListActivity::class.java))
        }
        
        intentsButton.setOnClickListener {
            startActivity(Intent(this, IntentsActivity::class.java))
        }
    }
    
    private fun performLogin() {
        val email = emailInput.text.toString().trim()
        val password = passwordInput.text.toString().trim()
        
        // Сброс предыдущих сообщений
        hideMessages()
        
        // Простая валидация для демо
        when {
            email.isEmpty() -> {
                showError(getString(R.string.email_error))
            }
            password.length < 6 -> {
                showError(getString(R.string.password_error))
            }
            else -> {
                // Имитация успешного входа
                showSuccess()
                // В реальном приложении здесь был бы API запрос
            }
        }
    }
    
    private fun showError(message: String) {
        errorMessage.text = message
        errorMessage.visibility = View.VISIBLE
        successMessage.visibility = View.GONE
    }
    
    private fun showSuccess() {
        successMessage.visibility = View.VISIBLE
        errorMessage.visibility = View.GONE
    }
    
    private fun hideMessages() {
        errorMessage.visibility = View.GONE
        successMessage.visibility = View.GONE
    }
    
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        // Сохраняем состояние формы для демонстрации lifecycle
        outState.putString("email", emailInput.text.toString())
        outState.putString("password", passwordInput.text.toString())
    }
    
    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        // Восстанавливаем состояние формы
        emailInput.setText(savedInstanceState.getString("email", ""))
        passwordInput.setText(savedInstanceState.getString("password", ""))
    }
}