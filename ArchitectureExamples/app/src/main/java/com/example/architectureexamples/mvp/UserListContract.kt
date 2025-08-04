package com.example.architectureexamples.mvp

import com.example.architectureexamples.data.User

interface UserListContract {
    
    interface View {
        fun showLoading()
        fun hideLoading()
        fun showUsers(users: List<User>)
        fun showError(message: String)
        fun showEmptyState()
        fun navigateToUserDetail(userId: Int)
    }
    
    interface Presenter {
        fun attachView(view: View)
        fun detachView()
        fun loadUsers()
        fun onUserClicked(user: User)
        fun onRefresh()
    }
}