package com.example.architectureexamples.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.architectureexamples.data.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserListMviViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {
    
    private val _state = MutableStateFlow(UserListState())
    val state: StateFlow<UserListState> = _state.asStateFlow()
    
    private val _effect = Channel<UserListEffect>()
    val effect = _effect.receiveAsFlow()
    
    init {
        handleIntent(UserListIntent.LoadUsers)
    }
    
    fun handleIntent(intent: UserListIntent) {
        when (intent) {
            is UserListIntent.LoadUsers -> loadUsers()
            is UserListIntent.RefreshUsers -> refreshUsers()
            is UserListIntent.SelectUser -> selectUser(intent.user)
            is UserListIntent.ClearError -> clearError()
        }
    }
    
    private fun loadUsers() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            
            try {
                val users = userRepository.getUsers()
                _state.update { 
                    it.copy(
                        isLoading = false,
                        users = users,
                        error = null
                    )
                }
            } catch (e: Exception) {
                _state.update { 
                    it.copy(
                        isLoading = false,
                        error = e.message
                    )
                }
            }
        }
    }
    
    private fun refreshUsers() {
        viewModelScope.launch {
            _state.update { it.copy(isRefreshing = true, error = null) }
            
            try {
                val users = userRepository.getUsers()
                _state.update { 
                    it.copy(
                        isRefreshing = false,
                        users = users,
                        error = null
                    )
                }
                _effect.send(UserListEffect.ShowToast("Users refreshed"))
            } catch (e: Exception) {
                _state.update { 
                    it.copy(
                        isRefreshing = false,
                        error = e.message
                    )
                }
            }
        }
    }
    
    private fun selectUser(user: com.example.architectureexamples.data.User) {
        viewModelScope.launch {
            _effect.send(UserListEffect.NavigateToDetail(user.id))
        }
    }
    
    private fun clearError() {
        _state.update { it.copy(error = null) }
    }
}