package com.example.architectureexamples.mvp

// Contract определяет интерфейсы для View и Presenter
interface LoginContract {
    
    interface View {
        fun showLoading()
        fun hideLoading()
        fun showEmailError(message: String)
        fun showPasswordError(message: String)
        fun showLoginSuccess(userName: String)
        fun showLoginError(message: String)
        fun navigateToMainScreen()
    }
    
    interface Presenter {
        fun attachView(view: View)
        fun detachView()
        fun login(email: String, password: String)
        fun validateEmail(email: String): Boolean
        fun validatePassword(password: String): Boolean
    }
}