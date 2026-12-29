package com.sportscoach.board.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.sportscoach.board.domain.model.Drill
import com.sportscoach.board.domain.model.FormationPreset
import com.sportscoach.board.domain.repository.CoachRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class DashboardUiState(
    val totalPlayers: Int = 0,
    val availablePlayers: Int = 0,
    val averageFitness: Int = 0,
    val completedDrills: Int = 0,
    val totalDrills: Int = 0,
    val activeFormation: FormationPreset = FormationPreset.F_4_3_3,
    val nextDrills: List<Drill> = emptyList()
)

class DashboardViewModel(
    repository: CoachRepository
) : ViewModel() {

    val uiState: StateFlow<DashboardUiState> = combine(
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
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DashboardUiState()
    )

    companion object {
        fun factory(repository: CoachRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return DashboardViewModel(repository) as T
                }
            }
    }
}
