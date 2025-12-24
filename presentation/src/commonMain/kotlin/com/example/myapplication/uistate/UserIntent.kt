package com.example.myapplication.uistate

import com.example.domain.User

sealed class UserIntent {
    object LoadUsers : UserIntent()
}

data class UserState(
    val isLoading: Boolean = false,
    val users: List<String> = emptyList(),
    val error: String? = null
)
