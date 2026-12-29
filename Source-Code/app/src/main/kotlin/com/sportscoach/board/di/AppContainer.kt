package com.sportscoach.board.di

import android.content.Context
import com.sportscoach.board.data.repository.InMemoryAuthRepository
import com.sportscoach.board.data.repository.InMemoryCoachRepository
import com.sportscoach.board.domain.repository.AuthRepository
import com.sportscoach.board.domain.repository.CoachRepository

interface AppContainer {
    val authRepository: AuthRepository
    val coachRepository: CoachRepository
}

class DefaultAppContainer(context: Context? = null) : AppContainer {
    override val authRepository: AuthRepository by lazy {
        InMemoryAuthRepository(context)
    }
    override val coachRepository: CoachRepository by lazy {
        InMemoryCoachRepository()
    }
}
