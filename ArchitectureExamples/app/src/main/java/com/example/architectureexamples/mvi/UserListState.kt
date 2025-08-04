package com.example.architectureexamples.mvi

import com.example.architectureexamples.data.User

data class UserListState(
    val isLoading: Boolean = false,
    val users: List<User> = emptyList(),
    val error: String? = null,
    val isRefreshing: Boolean = false
)