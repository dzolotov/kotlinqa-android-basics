package com.example.architectureexamples.mvi

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.architectureexamples.R
import kotlinx.coroutines.launch

// Activity в MVI отправляет Intent-ы и наблюдает за State
class MVILoginActivity : AppCompatActivity() {
    
    private lateinit var viewModel: LoginMVIViewModel
    
    private lateinit var emailInput: EditText
    private lateinit var passwordInput: EditText
    private lateinit var loginButton: Button
    private lateinit var loadingIndicator: ProgressBar
    private lateinit var errorMessage: TextView
    private lateinit var successMessage: TextView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mvi_login)
        
        initViews()
        initViewModel()
        setupIntentSenders()
        observeState()
        observeEffects()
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
        viewModel = ViewModelProvider(this)[LoginMVIViewModel::class.java]
    }
    
    private fun setupIntentSenders() {
        // Отправляем Intent при изменении email
        emailInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                viewModel.processIntent(LoginIntent.EmailChanged(s.toString()))
            }
        })
        
        // Отправляем Intent при изменении пароля
        passwordInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                viewModel.processIntent(LoginIntent.PasswordChanged(s.toString()))
            }
        })
        
        // Отправляем Intent при нажатии кнопки входа
        loginButton.setOnClickListener {
            viewModel.processIntent(LoginIntent.LoginClicked)
        }
    }
    
    private fun observeState() {
        lifecycleScope.launch {
            viewModel.state.collect { state ->
                renderState(state)
            }
        }
    }
    
    private fun observeEffects() {
        lifecycleScope.launch {
            viewModel.effects.collect { effect ->
                handleEffect(effect)
            }
        }
    }
    
    private fun renderState(state: LoginState) {
        // Обновляем UI в соответствии с состоянием
        
        // Ошибки валидации
        emailInput.error = state.emailError
        passwordInput.error = state.passwordError
        
        // Состояние загрузки
        loadingIndicator.visibility = if (state.isLoading) View.VISIBLE else View.GONE
        loginButton.isEnabled = state.canLogin
        
        // Ошибка входа
        if (state.loginError != null) {
            errorMessage.text = state.loginError
            errorMessage.visibility = View.VISIBLE
        } else {
            errorMessage.visibility = View.GONE
        }
        
        // Успешный вход
        if (state.isLoginSuccessful && state.userName != null) {
            successMessage.text = "Добро пожаловать, ${state.userName}!"
            successMessage.visibility = View.VISIBLE
        }
    }
    
    private fun handleEffect(effect: LoginEffect) {
        when (effect) {
            is LoginEffect.ShowToast -> {
                Toast.makeText(this, effect.message, Toast.LENGTH_SHORT).show()
            }
            is LoginEffect.NavigateToMain -> {
                // Переход на главный экран через 2 секунды
                successMessage.postDelayed({
                    finish()
                }, 2000)
            }
        }
    }
}