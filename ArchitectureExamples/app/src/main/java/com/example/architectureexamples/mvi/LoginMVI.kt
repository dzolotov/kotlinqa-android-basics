package com.example.architectureexamples.mvi

import com.example.architectureexamples.mvp.AuthRepository

// Intent (намерения пользователя)
sealed class LoginIntent {
    data class EmailChanged(val email: String) : LoginIntent()
    data class PasswordChanged(val password: String) : LoginIntent()
    object LoginClicked : LoginIntent()
    object ClearErrors : LoginIntent()
}

// State (единое состояние экрана)
data class LoginState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val emailError: String? = null,
    val passwordError: String? = null,
    val loginError: String? = null,
    val isLoginSuccessful: Boolean = false,
    val userName: String? = null
) {
    // Computed properties для удобства
    val isFormValid: Boolean
        get() = email.isNotEmpty() && password.length >= 6 && 
                emailError == null && passwordError == null
    
    val canLogin: Boolean
        get() = isFormValid && !isLoading
}

// Effect (побочные эффекты, одноразовые события)
sealed class LoginEffect {
    data class ShowToast(val message: String) : LoginEffect()
    object NavigateToMain : LoginEffect()
}

// Reducer - чистая функция для изменения состояния
class LoginReducer {
    
    fun reduce(currentState: LoginState, intent: LoginIntent): LoginState {
        return when (intent) {
            is LoginIntent.EmailChanged -> {
                val emailError = validateEmail(intent.email)
                currentState.copy(
                    email = intent.email,
                    emailError = emailError,
                    loginError = null
                )
            }
            
            is LoginIntent.PasswordChanged -> {
                val passwordError = validatePassword(intent.password)
                currentState.copy(
                    password = intent.password,
                    passwordError = passwordError,
                    loginError = null
                )
            }
            
            is LoginIntent.LoginClicked -> {
                if (currentState.canLogin) {
                    currentState.copy(isLoading = true, loginError = null)
                } else {
                    currentState
                }
            }
            
            is LoginIntent.ClearErrors -> {
                currentState.copy(
                    emailError = null,
                    passwordError = null,
                    loginError = null
                )
            }
        }
    }
    
    private fun validateEmail(email: String): String? {
        return when {
            email.isEmpty() -> "Email не может быть пустым"
            !email.contains("@") -> "Неверный формат email"
            else -> null
        }
    }
    
    private fun validatePassword(password: String): String? {
        return when {
            password.isEmpty() -> "Пароль не может быть пустым"
            password.length < 6 -> "Пароль должен содержать минимум 6 символов"
            else -> null
        }
    }
}

// Action - результат выполнения асинхронных операций
sealed class LoginAction {
    object LoginStarted : LoginAction()
    data class LoginSuccess(val userName: String) : LoginAction()
    data class LoginFailure(val error: String) : LoginAction()
}

// ActionProcessor - обрабатывает асинхронные операции
class LoginActionProcessor(
    private val authRepository: AuthRepository = AuthRepository()
) {
    
    suspend fun processAction(
        state: LoginState,
        intent: LoginIntent
    ): Pair<LoginState, LoginEffect?> {
        
        return when (intent) {
            is LoginIntent.LoginClicked -> {
                if (state.canLogin) {
                    try {
                        val user = authRepository.login(state.email, state.password)
                        if (user != null) {
                            val newState = state.copy(
                                isLoading = false,
                                isLoginSuccessful = true,
                                userName = user.name
                            )
                            newState to LoginEffect.NavigateToMain
                        } else {
                            val newState = state.copy(
                                isLoading = false,
                                loginError = "Неверные учетные данные"
                            )
                            newState to LoginEffect.ShowToast("Проверьте введенные данные")
                        }
                    } catch (e: Exception) {
                        val newState = state.copy(
                            isLoading = false,
                            loginError = "Ошибка сети: ${e.message}"
                        )
                        newState to LoginEffect.ShowToast("Ошибка подключения")
                    }
                } else {
                    state to null
                }
            }
            else -> state to null
        }
    }
}