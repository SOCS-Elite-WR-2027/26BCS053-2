package com.sportscoach.board.ui.roster

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.sportscoach.board.domain.model.Player
import com.sportscoach.board.domain.model.PlayerPosition
import com.sportscoach.board.domain.repository.CoachRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class RosterUiState(
    val selectedPosition: PlayerPosition? = null,
    val players: List<Player> = emptyList()
)

class RosterViewModel(
    private val repository: CoachRepository
) : ViewModel() {

    private val selectedPosition = MutableStateFlow<PlayerPosition?>(null)

    val uiState: StateFlow<RosterUiState> = combine(
        repository.observePlayers(),
        selectedPosition
    ) { players, filter ->
        RosterUiState(
            selectedPosition = filter,
            players = if (filter == null) players else players.filter { it.position == filter }
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = RosterUiState()
    )

    fun selectPosition(position: PlayerPosition?) {
        selectedPosition.value = position
    }

    fun toggleAvailability(playerId: String) {
        viewModelScope.launch {
            repository.togglePlayerAvailability(playerId)
        }
    }

    companion object {
        fun factory(repository: CoachRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return RosterViewModel(repository) as T
                }
            }
    }
}
