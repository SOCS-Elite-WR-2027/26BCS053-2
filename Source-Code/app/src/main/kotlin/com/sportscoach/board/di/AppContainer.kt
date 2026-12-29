package com.sportscoach.board.di

import com.sportscoach.board.data.repository.InMemoryCoachRepository
import com.sportscoach.board.domain.repository.CoachRepository

interface AppContainer {
    val coachRepository: CoachRepository
}

class DefaultAppContainer : AppContainer {
    override val coachRepository: CoachRepository by lazy {
        InMemoryCoachRepository()
    }
}
