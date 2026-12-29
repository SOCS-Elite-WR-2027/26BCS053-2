package com.sportscoach.board.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.sportscoach.board.domain.model.Drill
import com.sportscoach.board.domain.model.FormationPreset
import com.sportscoach.board.domain.model.UserRole
import com.sportscoach.board.domain.repository.AuthRepository
import com.sportscoach.board.domain.repository.CoachRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class DashboardActivity(
    val id: String,
    val title: String,
    val timeAgo: String
)

data class DashboardUiState(
    val userName: String = "Coach",
    val role: UserRole = UserRole.COACH,
    val totalPlayers: Int = 0,
    val availablePlayers: Int = 0,
    val averageFitness: Int = 0,
    val attendancePercent: Int = 92,
    val upcomingMatches: Int = 2,
    val completedDrills: Int = 0,
    val totalDrills: Int = 0,
    val activeFormation: FormationPreset = FormationPreset.F_4_3_3,
    val nextDrills: List<Drill> = emptyList(),
    val recentActivities: List<DashboardActivity> = listOf(
        DashboardActivity("a1", "Session attendance recorded (92%)", "2h ago"),
        DashboardActivity("a2", "Tactical board updated to 4-3-3", "Yesterday"),
        DashboardActivity("a3", "Upcoming fixture confirmed vs City FC", "2d ago")
    )
)

class DashboardViewModel(
    repository: CoachRepository,
    authRepository: AuthRepository? = null
) : ViewModel() {

    private val baseFlow = combine(
        repository.observePlayers(),
        repository.observeDrills(),
        repository.observeFormation()
    ) { players, drills, formation ->
        Triple(players, drills, formation)
    }

    val uiState: StateFlow<DashboardUiState> = if (authRepository != null) {
        combine(baseFlow, authRepository.observeCurrentUser()) { (players, drills, formation), user ->
            DashboardUiState(
                userName = user?.fullName ?: "Coach",
                role = user?.role ?: UserRole.COACH,
                totalPlayers = players.size,
                availablePlayers = players.count { it.isAvailable },
                averageFitness = if (players.isEmpty()) 0 else players.map { it.fitnessScore }.average().toInt(),
                completedDrills = drills.count { it.isCompleted },
                totalDrills = drills.size,
                activeFormation = formation,
                nextDrills = drills.filterNot { it.isCompleted }.take(3)
            )
        }
    } else {
        combine(
            repository.observePlayers(),
            repository.observeDrills(),
            repository.observeFormation()
        ) { players, drills, formation ->
            DashboardUiState(
                totalPlayers = players.size,
                availablePlayers = players.count { it.isAvailable },
                averageFitness = if (players.isEmpty()) 0 else players.map { it.fitnessScore }.average().toInt(),
                completedDrills = drills.count { it.isCompleted },
                totalDrills = drills.size,
                activeFormation = formation,
                nextDrills = drills.filterNot { it.isCompleted }.take(3)
            )
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DashboardUiState()
    )

    companion object {
        fun factory(
            repository: CoachRepository,
            authRepository: AuthRepository? = null
        ): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return DashboardViewModel(repository, authRepository) as T
                }
            }
    }
}
