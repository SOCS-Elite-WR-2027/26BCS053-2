package com.sportscoach.board.domain.repository

import com.sportscoach.board.domain.model.AuthResult
import com.sportscoach.board.domain.model.AuthUser
import com.sportscoach.board.domain.model.UserRole
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun observeCurrentUser(): Flow<AuthUser?>
    suspend fun login(email: String, password: String): AuthResult
    suspend fun register(fullName: String, email: String, password: String, role: UserRole): AuthResult
    suspend fun sendPasswordReset(email: String): Result<String>
    suspend fun logout()
    suspend fun completeOnboarding(organizationName: String, teamName: String)
}
