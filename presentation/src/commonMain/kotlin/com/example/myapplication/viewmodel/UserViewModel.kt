package com.example.myapplication.viewmodel

import com.example.domain.usecase.GetDataFromAPIUseCase
import com.example.myapplication.uistate.UserIntent
import com.example.myapplication.uistate.UserState
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*


class UserViewModel(
    private val getUsersUseCase: GetDataFromAPIUseCase
) {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    private val _state = MutableStateFlow(UserState())
    val state: StateFlow<UserState> = _state.asStateFlow()

    fun process(intent: UserIntent) {
        when (intent) {
            UserIntent.LoadUsers -> loadUsers()
        }
    }

    private fun loadUsers() {
        scope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                val users = getUsersUseCase()
                _state.update {
                    it.copy(isLoading = false, users = users)
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(isLoading = false, error = e.message)
                }
            }
        }
    }

    fun clear() {
        scope.cancel()
    }
}
