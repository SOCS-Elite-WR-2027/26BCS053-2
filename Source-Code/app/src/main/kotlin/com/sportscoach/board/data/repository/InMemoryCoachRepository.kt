package com.sportscoach.board.data.repository

import com.sportscoach.board.domain.model.BoardToken
import com.sportscoach.board.domain.model.Drill
import com.sportscoach.board.domain.model.DrillIntensity
import com.sportscoach.board.domain.model.FormationPreset
import com.sportscoach.board.domain.model.Player
import com.sportscoach.board.domain.model.PlayerPosition
import com.sportscoach.board.domain.repository.CoachRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class InMemoryCoachRepository : CoachRepository {

    private val players = MutableStateFlow(seedPlayers())
    private val drills = MutableStateFlow(seedDrills())
    private val formation = MutableStateFlow(FormationPreset.F_4_3_3)
    private val boardTokens = MutableStateFlow(tokensFor(FormationPreset.F_4_3_3))

    override fun observePlayers(): Flow<List<Player>> = players.asStateFlow()

    override fun observeDrills(): Flow<List<Drill>> = drills.asStateFlow()

    override fun observeBoardTokens(): Flow<List<BoardToken>> = boardTokens.asStateFlow()

    override fun observeFormation(): Flow<FormationPreset> = formation.asStateFlow()

    override suspend fun togglePlayerAvailability(playerId: String) {
        players.update { list ->
            list.map { player ->
                if (player.id == playerId) player.copy(isAvailable = !player.isAvailable) else player
            }
        }
    }

    override suspend fun toggleDrillCompleted(drillId: String) {
        drills.update { list ->
            list.map { drill ->
                if (drill.id == drillId) drill.copy(isCompleted = !drill.isCompleted) else drill
            }
        }
    }

    override suspend fun moveBoardToken(tokenId: String, xFraction: Float, yFraction: Float) {
        boardTokens.update { list ->
            list.map { token ->
                if (token.id == tokenId) {
                    token.copy(
                        xFraction = xFraction.coerceIn(0.06f, 0.94f),
                        yFraction = yFraction.coerceIn(0.06f, 0.94f)
                    )
                } else {
                    token
                }
            }
        }
    }

    override suspend fun applyFormation(preset: FormationPreset) {
        formation.value = preset
        boardTokens.value = tokensFor(preset)
    }

    private fun seedPlayers(): List<Player> = listOf(
        Player("p1", "Arjun Mehta", 1, PlayerPosition.GK, 94, true, "Shot-stopping & distribution"),
        Player("p2", "Daniel Brooks", 4, PlayerPosition.DEF, 89, true, "Strong aerial duels"),
        Player("p3", "Rohan Iyer", 5, PlayerPosition.DEF, 91, true, "Left-footed ball progression"),
        Player("p4", "Lucas Silva", 6, PlayerPosition.MID, 95, true, "Deep-lying playmaker"),
        Player("p5", "Kabir Sharma", 8, PlayerPosition.MID, 86, true, "Box-to-box engine"),
        Player("p6", "Ethan Cole", 10, PlayerPosition.MID, 82, false, "Light hamstring recovery"),
        Player("p7", "Mateo Ruiz", 9, PlayerPosition.FWD, 93, true, "High press & finishing"),
        Player("p8", "Noah Patel", 11, PlayerPosition.FWD, 90, true, "1v1 wide dribbling")
    )

    private fun seedDrills(): List<Drill> = listOf(
        Drill("d1", "Rondo 6v2 Press", "Possession", 15, DrillIntensity.MEDIUM, true),
        Drill("d2", "Third-Man Runs", "Attacking", 20, DrillIntensity.HIGH, false),
        Drill("d3", "Compact Back-Four Shift", "Defending", 25, DrillIntensity.MEDIUM, false),
        Drill("d4", "Finishing Under Fatigue", "Finishing", 15, DrillIntensity.HIGH, false),
        Drill("d5", "Mobility & Recovery Flow", "Recovery", 10, DrillIntensity.LOW, true)
    )

    private fun tokensFor(preset: FormationPreset): List<BoardToken> {
        val home = when (preset) {
            FormationPreset.F_4_3_3 -> listOf(
                BoardToken("h1", "1", 0.50f, 0.88f),
                BoardToken("h2", "2", 0.16f, 0.72f),
                BoardToken("h3", "4", 0.38f, 0.74f),
                BoardToken("h4", "5", 0.62f, 0.74f),
                BoardToken("h5", "3", 0.84f, 0.72f),
                BoardToken("h6", "6", 0.50f, 0.56f),
                BoardToken("h7", "8", 0.28f, 0.44f),
                BoardToken("h8", "10", 0.72f, 0.44f),
                BoardToken("h9", "7", 0.18f, 0.24f),
                BoardToken("h10", "9", 0.50f, 0.18f),
                BoardToken("h11", "11", 0.82f, 0.24f)
            )
            FormationPreset.F_4_4_2 -> listOf(
                BoardToken("h1", "1", 0.50f, 0.88f),
                BoardToken("h2", "2", 0.16f, 0.72f),
                BoardToken("h3", "4", 0.38f, 0.74f),
                BoardToken("h4", "5", 0.62f, 0.74f),
                BoardToken("h5", "3", 0.84f, 0.72f),
                BoardToken("h6", "7", 0.16f, 0.46f),
                BoardToken("h7", "6", 0.38f, 0.48f),
                BoardToken("h8", "8", 0.62f, 0.48f),
                BoardToken("h9", "11", 0.84f, 0.46f),
                BoardToken("h10", "9", 0.36f, 0.20f),
                BoardToken("h11", "10", 0.64f, 0.20f)
            )
            FormationPreset.F_3_5_2 -> listOf(
                BoardToken("h1", "1", 0.50f, 0.88f),
                BoardToken("h2", "4", 0.26f, 0.74f),
                BoardToken("h3", "5", 0.50f, 0.76f),
                BoardToken("h4", "3", 0.74f, 0.74f),
                BoardToken("h5", "2", 0.12f, 0.46f),
                BoardToken("h6", "6", 0.34f, 0.54f),
                BoardToken("h7", "8", 0.50f, 0.42f),
                BoardToken("h8", "10", 0.66f, 0.54f),
                BoardToken("h9", "11", 0.88f, 0.46f),
                BoardToken("h10", "9", 0.36f, 0.20f),
                BoardToken("h11", "7", 0.64f, 0.20f)
            )
        }
        return home
    }
}
