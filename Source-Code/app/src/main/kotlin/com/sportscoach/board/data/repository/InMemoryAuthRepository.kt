package com.sportscoach.board.data.repository

import android.content.Context
import com.sportscoach.board.domain.model.AuthResult
import com.sportscoach.board.domain.model.AuthUser
import com.sportscoach.board.domain.model.UserRole
import com.sportscoach.board.domain.repository.AuthRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

private data class StoredAccount(
    val user: AuthUser,
    val password: String
)

class InMemoryAuthRepository(context: Context? = null) : AuthRepository {

    private val prefs = context?.getSharedPreferences("sportscoach_auth", Context.MODE_PRIVATE)
    private val accounts = mutableMapOf(
        "coach@sportscoach.app" to StoredAccount(
            user = AuthUser(
                id = "u_coach_1",
                fullName = "Coach Arjun",
                email = "coach@sportscoach.app",
                role = UserRole.COACH,
                organizationName = "Elite FC Academy",
                teamName = "Senior First Team",
                onboardingCompleted = true
            ),
            password = "password123"
        ),
        "player@sportscoach.app" to StoredAccount(
            user = AuthUser(
                id = "u_player_1",
                fullName = "Mateo Ruiz",
                email = "player@sportscoach.app",
                role = UserRole.PLAYER,
                organizationName = "Elite FC Academy",
                teamName = "Senior First Team",
                onboardingCompleted = true
            ),
            password = "password123"
        )
    )

    private val currentUser = MutableStateFlow(restoreSession())

    override fun observeCurrentUser(): Flow<AuthUser?> = currentUser.asStateFlow()

    override suspend fun login(email: String, password: String): AuthResult {
        val normalized = email.trim().lowercase()
        if (!normalized.contains("@") || !normalized.contains(".")) {
            return AuthResult.Error("Enter a valid email address.")
        }
        if (password.length < 6) {
            return AuthResult.Error("Password must be at least 6 characters.")
        }
        delay(250)
        val account = accounts[normalized]
            ?: return AuthResult.Error("No account found for $normalized.")
        if (account.password != password) {
            return AuthResult.Error("Incorrect password. Please try again.")
        }
        persistSession(account.user)
        currentUser.value = account.user
        return AuthResult.Success(account.user)
    }

    override suspend fun register(
        fullName: String,
        email: String,
        password: String,
        role: UserRole
    ): AuthResult {
        val cleanName = fullName.trim()
        val normalized = email.trim().lowercase()
        if (cleanName.length < 2) {
            return AuthResult.Error("Enter your full name.")
        }
        if (!normalized.contains("@") || !normalized.contains(".")) {
            return AuthResult.Error("Enter a valid email address.")
        }
        if (password.length < 6) {
            return AuthResult.Error("Password must be at least 6 characters.")
        }
        if (accounts.containsKey(normalized)) {
            return AuthResult.Error("An account with this email already exists.")
        }
        delay(250)
        val newUser = AuthUser(
            id = "u_${System.currentTimeMillis()}",
            fullName = cleanName,
            email = normalized,
            role = role,
            onboardingCompleted = false
        )
        accounts[normalized] = StoredAccount(newUser, password)
        persistSession(newUser)
        currentUser.value = newUser
        return AuthResult.Success(newUser)
    }

    override suspend fun sendPasswordReset(email: String): Result<String> {
        val normalized = email.trim().lowercase()
        if (!normalized.contains("@") || !normalized.contains(".")) {
            return Result.failure(IllegalArgumentException("Enter a valid email address."))
        }
        delay(200)
        return Result.success("Password reset instructions sent to $normalized.")
    }

    override suspend fun logout() {
        prefs?.edit()?.clear()?.apply()
        currentUser.value = null
    }

    override suspend fun completeOnboarding(organizationName: String, teamName: String) {
        val user = currentUser.value ?: return
        val updated = user.copy(
            organizationName = organizationName.trim(),
            teamName = teamName.trim(),
            onboardingCompleted = true
        )
        accounts[user.email]?.let {
            accounts[user.email] = it.copy(user = updated)
        }
        persistSession(updated)
        currentUser.value = updated
    }

    private fun persistSession(user: AuthUser) {
        prefs?.edit()
            ?.putString("id", user.id)
            ?.putString("name", user.fullName)
            ?.putString("email", user.email)
            ?.putString("role", user.role.name)
            ?.putString("org", user.organizationName)
            ?.putString("team", user.teamName)
            ?.putBoolean("onboarded", user.onboardingCompleted)
            ?.apply()
    }

    private fun restoreSession(): AuthUser? {
        val p = prefs ?: return null
        val id = p.getString("id", null) ?: return null
        val name = p.getString("name", null) ?: return null
        val email = p.getString("email", null) ?: return null
        val roleName = p.getString("role", UserRole.COACH.name) ?: UserRole.COACH.name
        return AuthUser(
            id = id,
            fullName = name,
            email = email,
            role = runCatching { UserRole.valueOf(roleName) }.getOrDefault(UserRole.COACH),
            organizationName = p.getString("org", "") ?: "",
            teamName = p.getString("team", "") ?: "",
            onboardingCompleted = p.getBoolean("onboarded", false)
        )
    }
}
