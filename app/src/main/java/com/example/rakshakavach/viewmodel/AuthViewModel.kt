package com.example.rakshakavach.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.rakshakavach.data.local.AppDatabase
import com.example.rakshakavach.data.local.entity.UserEntity
import com.example.rakshakavach.data.repository.SafetyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AuthUiState(
    val name: String = "",
    val workerId: String = "",
    val role: String = "Worker",
    val password: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class AuthViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = SafetyRepository(AppDatabase.getDatabase(application))
    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun updateName(value: String) = _uiState.update { it.copy(name = value, errorMessage = null) }
    fun updateWorkerId(value: String) = _uiState.update { it.copy(workerId = value, errorMessage = null) }
    fun updateRole(value: String) = _uiState.update { it.copy(role = value, errorMessage = null) }
    fun updatePassword(value: String) = _uiState.update { it.copy(password = value, errorMessage = null) }

    fun register(onSuccess: (UserEntity) -> Unit) {
        val state = _uiState.value
        if (state.name.isBlank() || state.workerId.isBlank() || state.password.length < 4) {
            _uiState.update {
                it.copy(errorMessage = "Enter name, worker ID, and a password of at least 4 characters.")
            }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            val result = repository.registerUser(
                name = state.name,
                workerId = state.workerId,
                role = state.role,
                password = state.password
            )
            _uiState.update { it.copy(isLoading = false) }
            result.onSuccess(onSuccess)
                .onFailure { error -> _uiState.update { it.copy(errorMessage = error.message) } }
        }
    }

    fun login(onSuccess: (UserEntity) -> Unit) {
        val state = _uiState.value
        if (state.workerId.isBlank() || state.password.isBlank()) {
            _uiState.update { it.copy(errorMessage = "Enter worker ID and password.") }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            val result = repository.login(state.workerId, state.password)
            _uiState.update { it.copy(isLoading = false) }
            result.onSuccess(onSuccess)
                .onFailure { error -> _uiState.update { it.copy(errorMessage = error.message) } }
        }
    }
}
