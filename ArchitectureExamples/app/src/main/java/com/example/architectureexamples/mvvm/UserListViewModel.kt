package com.example.architectureexamples.mvvm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.architectureexamples.data.User
import com.example.architectureexamples.data.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class UserListUiState(
    val isLoading: Boolean = false,
    val users: List<User> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class UserListViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(UserListUiState())
    val uiState: StateFlow<UserListUiState> = _uiState.asStateFlow()
    
    private val _navigateToDetail = MutableSharedFlow<Int>()
    val navigateToDetail: SharedFlow<Int> = _navigateToDetail.asSharedFlow()
    
    init {
        loadUsers()
    }
    
    fun loadUsers() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            try {
                val users = userRepository.getUsers()
                _uiState.update { 
                    it.copy(
                        isLoading = false, 
                        users = users,
                        error = null
                    )
                }
            } catch (e: Exception) {
                _uiState.update { 
                    it.copy(
                        isLoading = false,
                        error = e.message
                    )
                }
            }
        }
    }
    
    fun onUserClicked(user: User) {
        viewModelScope.launch {
            _navigateToDetail.emit(user.id)
        }
    }
    
    fun onRefresh() {
        loadUsers()
    }
    
    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
}