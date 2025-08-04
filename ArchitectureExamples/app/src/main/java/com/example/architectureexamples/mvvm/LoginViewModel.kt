package com.example.architectureexamples.mvvm

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.architectureexamples.mvp.AuthRepository
import kotlinx.coroutines.launch

// ViewModel содержит UI состояние и бизнес-логику
class LoginViewModel(
    private val authRepository: AuthRepository = AuthRepository()
) : ViewModel() {
    
    // Приватные MutableLiveData для внутреннего использования
    private val _isLoading = MutableLiveData<Boolean>()
    private val _emailError = MutableLiveData<String?>()
    private val _passwordError = MutableLiveData<String?>()
    private val _loginResult = MutableLiveData<LoginResult?>()
    
    // Публичные LiveData для наблюдения из View
    val isLoading: LiveData<Boolean> = _isLoading
    val emailError: LiveData<String?> = _emailError
    val passwordError: LiveData<String?> = _passwordError
    val loginResult: LiveData<LoginResult?> = _loginResult
    
    fun login(email: String, password: String) {
        // Сброс предыдущих ошибок
        _emailError.value = null
        _passwordError.value = null
        
        // Валидация
        if (!validateInputs(email, password)) {
            return
        }
        
        _isLoading.value = true
        
        // Асинхронный запрос в viewModelScope (автоматически отменяется при уничтожении ViewModel)
        viewModelScope.launch {
            try {
                val user = authRepository.login(email, password)
                _isLoading.value = false
                
                if (user != null) {
                    _loginResult.value = LoginResult.Success(user.name)
                } else {
                    _loginResult.value = LoginResult.Error("Неверные учетные данные")
                }
            } catch (e: Exception) {
                _isLoading.value = false
                _loginResult.value = LoginResult.Error("Ошибка сети: ${e.message}")
            }
        }
    }
    
    fun validateEmail(email: String): Boolean {
        return when {
            email.isEmpty() -> {
                _emailError.value = "Email не может быть пустым"
                false
            }
            !email.contains("@") -> {
                _emailError.value = "Неверный формат email"
                false
            }
            else -> {
                _emailError.value = null
                true
            }
        }
    }
    
    fun validatePassword(password: String): Boolean {
        return when {
            password.isEmpty() -> {
                _passwordError.value = "Пароль не может быть пустым"
                false
            }
            password.length < 6 -> {
                _passwordError.value = "Пароль должен содержать минимум 6 символов"
                false
            }
            else -> {
                _passwordError.value = null
                true
            }
        }
    }
    
    private fun validateInputs(email: String, password: String): Boolean {
        val isEmailValid = validateEmail(email)
        val isPasswordValid = validatePassword(password)
        return isEmailValid && isPasswordValid
    }
    
    // Очистка результата после обработки
    fun clearLoginResult() {
        _loginResult.value = null
    }
}

// Sealed class для типобезопасного представления результатов
sealed class LoginResult {
    data class Success(val userName: String) : LoginResult()
    data class Error(val message: String) : LoginResult()
}