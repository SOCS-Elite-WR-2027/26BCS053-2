package com.sportscoach.board.domain.repository

import com.sportscoach.board.domain.model.BoardToken
import com.sportscoach.board.domain.model.Drill
import com.sportscoach.board.domain.model.FormationPreset
import com.sportscoach.board.domain.model.Player
import kotlinx.coroutines.flow.Flow

interface CoachRepository {
    fun observePlayers(): Flow<List<Player>>
    fun observeDrills(): Flow<List<Drill>>
    fun observeBoardTokens(): Flow<List<BoardToken>>
    fun observeFormation(): Flow<FormationPreset>

    suspend fun togglePlayerAvailability(playerId: String)
    suspend fun toggleDrillCompleted(drillId: String)
    suspend fun moveBoardToken(tokenId: String, xFraction: Float, yFraction: Float)
    suspend fun applyFormation(preset: FormationPreset)
}
