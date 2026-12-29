package com.sportscoach.board.ui.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.sportscoach.board.domain.model.UserRole
import com.sportscoach.board.domain.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class OnboardingUiState(
    val step: Int = 0,
    val totalSteps: Int = 3,
    val selectedRole: UserRole = UserRole.COACH,
    val organizationName: String = "",
    val selectedSport: String = "Football",
    val teamName: String = "",
    val inviteCode: String = "",
    val errorMessage: String? = null
)

class OnboardingViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState: StateFlow<OnboardingUiState> = _uiState.asStateFlow()

    val sports = listOf("Football", "Basketball", "Hockey", "Athletics", "Volleyball")

    fun selectRole(role: UserRole) {
        _uiState.update { it.copy(selectedRole = role, errorMessage = null) }
    }

    fun updateOrganizationName(value: String) {
        _uiState.update { it.copy(organizationName = value, errorMessage = null) }
    }

    fun selectSport(sport: String) {
        _uiState.update { it.copy(selectedSport = sport) }
    }

    fun updateTeamName(value: String) {
        _uiState.update { it.copy(teamName = value, errorMessage = null) }
    }

    fun updateInviteCode(value: String) {
        _uiState.update { it.copy(inviteCode = value.uppercase(), errorMessage = null) }
    }

    fun nextStep(onComplete: () -> Unit) {
        val s = _uiState.value
        if (s.step < s.totalSteps - 1) {
            _uiState.update { it.copy(step = it.step + 1, errorMessage = null) }
            return
        }
        if (s.selectedRole == UserRole.COACH && s.organizationName.isBlank()) {
            _uiState.update { it.copy(errorMessage = "Please enter your organization name.") }
            return
        }
        if (s.selectedRole == UserRole.PLAYER && s.inviteCode.length < 4) {
            _uiState.update { it.copy(errorMessage = "Enter a valid team invite code (at least 4 characters).") }
            return
        }
        viewModelScope.launch {
            val org = if (s.selectedRole == UserRole.COACH) s.organizationName else "Joined via ${s.inviteCode}"
            val team = if (s.selectedRole == UserRole.COACH) s.teamName.ifBlank { "${s.selectedSport} Squad" } else "Team ${s.inviteCode}"
            authRepository.completeOnboarding(org, team)
            onComplete()
        }
    }

    fun previousStep() {
        _uiState.update { it.copy(step = (it.step - 1).coerceAtLeast(0), errorMessage = null) }
    }

    fun skip(onComplete: () -> Unit) {
        viewModelScope.launch {
            authRepository.completeOnboarding("Default Club", "First Team")
            onComplete()
        }
    }

    companion object {
        fun factory(authRepository: AuthRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return OnboardingViewModel(authRepository) as T
                }
            }
    }
}
