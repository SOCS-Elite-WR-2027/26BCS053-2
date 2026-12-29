package com.sportscoach.board.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.sportscoach.board.domain.model.AuthResult
import com.sportscoach.board.domain.model.AuthUser
import com.sportscoach.board.domain.model.UserRole
import com.sportscoach.board.domain.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class AuthMode { LOGIN, REGISTER, FORGOT_PASSWORD }

data class AuthUiState(
    val mode: AuthMode = AuthMode.LOGIN,
    val currentUser: AuthUser? = null,
    val fullName: String = "",
    val email: String = "",
    val password: String = "",
    val selectedRole: UserRole = UserRole.COACH,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val infoMessage: String? = null
)

class AuthViewModel(
    private val repository: AuthRepository
) : ViewModel() {

    private val localState = MutableStateFlow(AuthUiState())

    val uiState: StateFlow<AuthUiState> = combine(
        repository.observeCurrentUser(),
        localState
    ) { user, state ->
        state.copy(currentUser = user)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AuthUiState()
    )

    fun switchMode(mode: AuthMode) {
        localState.value = localState.value.copy(mode = mode, errorMessage = null, infoMessage = null)
    }

    fun updateFullName(value: String) {
        localState.value = localState.value.copy(fullName = value, errorMessage = null)
    }

    fun updateEmail(value: String) {
        localState.value = localState.value.copy(email = value, errorMessage = null, infoMessage = null)
    }

    fun updatePassword(value: String) {
        localState.value = localState.value.copy(password = value, errorMessage = null)
    }

    fun selectRole(role: UserRole) {
        localState.value = localState.value.copy(selectedRole = role)
    }

    fun submit() {
        val state = localState.value
        viewModelScope.launch {
            localState.value = state.copy(isLoading = true, errorMessage = null, infoMessage = null)
            when (state.mode) {
                AuthMode.LOGIN -> when (val result = repository.login(state.email, state.password)) {
                    is AuthResult.Success -> localState.value = localState.value.copy(isLoading = false)
                    is AuthResult.Error -> localState.value = localState.value.copy(isLoading = false, errorMessage = result.message)
                }
                AuthMode.REGISTER -> when (val result = repository.register(state.fullName, state.email, state.password, state.selectedRole)) {
                    is AuthResult.Success -> localState.value = localState.value.copy(isLoading = false)
                    is AuthResult.Error -> localState.value = localState.value.copy(isLoading = false, errorMessage = result.message)
                }
                AuthMode.FORGOT_PASSWORD -> {
                    val result = repository.sendPasswordReset(state.email)
                    localState.value = result.fold(
                        onSuccess = { msg -> localState.value.copy(isLoading = false, infoMessage = msg) },
                        onFailure = { err -> localState.value.copy(isLoading = false, errorMessage = err.message) }
                    )
                }
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            repository.logout()
            localState.value = AuthUiState()
        }
    }

    companion object {
        fun factory(repository: AuthRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return AuthViewModel(repository) as T
                }
            }
    }
}
