package com.sportscoach.board.domain.model

enum class UserRole(val label: String) {
    COACH("Coach"),
    PLAYER("Player")
}

data class AuthUser(
    val id: String,
    val fullName: String,
    val email: String,
    val role: UserRole,
    val organizationName: String = "",
    val teamName: String = "",
    val onboardingCompleted: Boolean = false
)

sealed interface AuthResult {
    data class Success(val user: AuthUser) : AuthResult
    data class Error(val message: String) : AuthResult
}

data class AuthSessionState(
    val currentUser: AuthUser? = null,
    val isLoading: Boolean = false
) {
    val isAuthenticated: Boolean get() = currentUser != null
    val isCoach: Boolean get() = currentUser?.role == UserRole.COACH
}
