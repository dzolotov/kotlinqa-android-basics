package com.example.architectureexamples.mvi

sealed class UserListEffect {
    data class NavigateToDetail(val userId: Int) : UserListEffect()
    data class ShowToast(val message: String) : UserListEffect()
}