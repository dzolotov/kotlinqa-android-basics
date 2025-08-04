package com.example.architectureexamples.mvvm

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.architectureexamples.R

// Activity в MVVM наблюдает за ViewModel через LiveData
class MVVMLoginActivity : AppCompatActivity() {
    
    private lateinit var viewModel: LoginViewModel
    
    private lateinit var emailInput: EditText
    private lateinit var passwordInput: EditText
    private lateinit var loginButton: Button
    private lateinit var loadingIndicator: ProgressBar
    private lateinit var errorMessage: TextView
    private lateinit var successMessage: TextView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mvvm_login)
        
        initViews()
        initViewModel()
        setupObservers()
        setupClickListeners()
    }
    
    private fun initViews() {
        emailInput = findViewById(R.id.email_input)
        passwordInput = findViewById(R.id.password_input)
        loginButton = findViewById(R.id.login_button)
        loadingIndicator = findViewById(R.id.loading_indicator)
        errorMessage = findViewById(R.id.error_message)
        successMessage = findViewById(R.id.success_message)
    }
    
    private fun initViewModel() {
        viewModel = ViewModelProvider(this)[LoginViewModel::class.java]
    }
    
    private fun setupObservers() {
        // Наблюдение за состоянием загрузки
        viewModel.isLoading.observe(this) { isLoading ->
            loadingIndicator.visibility = if (isLoading) View.VISIBLE else View.GONE
            loginButton.isEnabled = !isLoading
        }
        
        // Наблюдение за ошибками email
        viewModel.emailError.observe(this) { error ->
            emailInput.error = error
        }
        
        // Наблюдение за ошибками пароля
        viewModel.passwordError.observe(this) { error ->
            passwordInput.error = error
        }
        
        // Наблюдение за результатом входа
        viewModel.loginResult.observe(this) { result ->
            when (result) {
                is LoginResult.Success -> {
                    showSuccess("Добро пожаловать, ${result.userName}!")
                    // Переход на главный экран через 2 секунды
                    successMessage.postDelayed({
                        finish()
                    }, 2000)
                }
                is LoginResult.Error -> {
                    showError(result.message)
                }
                null -> {
                    hideMessages()
                }
            }
        }
    }
    
    private fun setupClickListeners() {
        loginButton.setOnClickListener {
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()
            viewModel.login(email, password)
        }
    }
    
    private fun showSuccess(message: String) {
        hideMessages()
        successMessage.text = message
        successMessage.visibility = View.VISIBLE
    }
    
    private fun showError(message: String) {
        hideMessages()
        errorMessage.text = message
        errorMessage.visibility = View.VISIBLE
    }
    
    private fun hideMessages() {
        errorMessage.visibility = View.GONE
        successMessage.visibility = View.GONE
    }
}