package com.example.architectureexamples.mvp

import kotlinx.coroutines.*

// Presenter содержит всю бизнес-логику
class LoginPresenter(
    private val authRepository: AuthRepository = AuthRepository()
) : LoginContract.Presenter {
    
    private var view: LoginContract.View? = null
    private val presenterJob = SupervisorJob()
    private val presenterScope = CoroutineScope(Dispatchers.Main + presenterJob)
    
    override fun attachView(view: LoginContract.View) {
        this.view = view
    }
    
    override fun detachView() {
        this.view = null
        presenterJob.cancel()
    }
    
    override fun login(email: String, password: String) {
        // Валидация входных данных
        if (!validateInputs(email, password)) {
            return
        }
        
        view?.showLoading()
        
        // Асинхронный запрос авторизации
        presenterScope.launch {
            try {
                val user = authRepository.login(email, password)
                view?.hideLoading()
                
                if (user != null) {
                    view?.showLoginSuccess(user.name)
                    delay(1000) // Показываем успех на секунду
                    view?.navigateToMainScreen()
                } else {
                    view?.showLoginError("Неверные учетные данные")
                }
            } catch (e: Exception) {
                view?.hideLoading()
                view?.showLoginError("Ошибка сети: ${e.message}")
            }
        }
    }
    
    override fun validateEmail(email: String): Boolean {
        return when {
            email.isEmpty() -> {
                view?.showEmailError("Email не может быть пустым")
                false
            }
            !email.contains("@") -> {
                view?.showEmailError("Неверный формат email")
                false
            }
            else -> true
        }
    }
    
    override fun validatePassword(password: String): Boolean {
        return when {
            password.isEmpty() -> {
                view?.showPasswordError("Пароль не может быть пустым")
                false
            }
            password.length < 6 -> {
                view?.showPasswordError("Пароль должен содержать минимум 6 символов")
                false
            }
            else -> true
        }
    }
    
    private fun validateInputs(email: String, password: String): Boolean {
        val isEmailValid = validateEmail(email)
        val isPasswordValid = validatePassword(password)
        return isEmailValid && isPasswordValid
    }
}

// Простая модель для демонстрации
data class User(val id: Long, val name: String, val email: String)

// Репозиторий для работы с API (мок для демо)
class AuthRepository {
    suspend fun login(email: String, password: String): User? {
        // Имитация сетевого запроса
        delay(2000)
        
        // Простая проверка для демо
        return if (email == "demo@example.com" && password == "password123") {
            User(1, "Демо Пользователь", email)
        } else {
            null
        }
    }
}