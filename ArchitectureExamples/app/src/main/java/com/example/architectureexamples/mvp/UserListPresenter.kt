package com.example.architectureexamples.mvp

import com.example.architectureexamples.data.User
import com.example.architectureexamples.data.UserRepository
import kotlinx.coroutines.*
import javax.inject.Inject

class UserListPresenter @Inject constructor(
    private val userRepository: UserRepository
) : UserListContract.Presenter {
    
    private var view: UserListContract.View? = null
    private val presenterScope = CoroutineScope(Dispatchers.Main + SupervisorJob())
    
    override fun attachView(view: UserListContract.View) {
        this.view = view
    }
    
    override fun detachView() {
        view = null
        presenterScope.cancel()
    }
    
    override fun loadUsers() {
        view?.showLoading()
        
        presenterScope.launch {
            try {
                val users = userRepository.getUsers()
                withContext(Dispatchers.Main) {
                    view?.hideLoading()
                    if (users.isEmpty()) {
                        view?.showEmptyState()
                    } else {
                        view?.showUsers(users)
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    view?.hideLoading()
                    view?.showError(e.message ?: "Unknown error")
                }
            }
        }
    }
    
    override fun onUserClicked(user: User) {
        view?.navigateToUserDetail(user.id)
    }
    
    override fun onRefresh() {
        loadUsers()
    }
}