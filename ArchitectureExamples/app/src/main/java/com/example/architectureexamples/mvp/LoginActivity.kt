package com.example.architectureexamples.mvp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.architectureexamples.R

// Activity реализует View интерфейс и содержит только UI логику
class LoginActivity : AppCompatActivity(), LoginContract.View {
    
    private lateinit var presenter: LoginContract.Presenter
    
    private lateinit var emailInput: EditText
    private lateinit var passwordInput: EditText
    private lateinit var loginButton: Button
    private lateinit var loadingIndicator: ProgressBar
    private lateinit var errorMessage: TextView
    private lateinit var successMessage: TextView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mvp_login)
        
        initViews()
        initPresenter()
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
    
    private fun initPresenter() {
        presenter = LoginPresenter()
        presenter.attachView(this)
    }
    
    private fun setupClickListeners() {
        loginButton.setOnClickListener {
            hideMessages()
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()
            presenter.login(email, password)
        }
    }
    
    // Реализация View интерфейса
    override fun showLoading() {
        loadingIndicator.visibility = View.VISIBLE
        loginButton.isEnabled = false
    }
    
    override fun hideLoading() {
        loadingIndicator.visibility = View.GONE
        loginButton.isEnabled = true
    }
    
    override fun showEmailError(message: String) {
        emailInput.error = message
    }
    
    override fun showPasswordError(message: String) {
        passwordInput.error = message
    }
    
    override fun showLoginSuccess(userName: String) {
        successMessage.text = "Добро пожаловать, $userName!"
        successMessage.visibility = View.VISIBLE
    }
    
    override fun showLoginError(message: String) {
        errorMessage.text = message
        errorMessage.visibility = View.VISIBLE
    }
    
    override fun navigateToMainScreen() {
        // В реальном приложении здесь был бы переход на главный экран
        finish()
    }
    
    private fun hideMessages() {
        errorMessage.visibility = View.GONE
        successMessage.visibility = View.GONE
        emailInput.error = null
        passwordInput.error = null
    }
    
    override fun onDestroy() {
        super.onDestroy()
        presenter.detachView()
    }
}