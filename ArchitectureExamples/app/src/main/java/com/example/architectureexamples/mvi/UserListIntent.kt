package com.example.architectureexamples.mvi

import com.example.architectureexamples.data.User

sealed class UserListIntent {
    object LoadUsers : UserListIntent()
    object RefreshUsers : UserListIntent()
    data class SelectUser(val user: User) : UserListIntent()
    object ClearError : UserListIntent()
}