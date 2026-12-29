package com.sportscoach.board.ui.tactics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.sportscoach.board.domain.model.BoardToken
import com.sportscoach.board.domain.model.FormationPreset
import com.sportscoach.board.domain.repository.CoachRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class TacticsUiState(
    val formation: FormationPreset = FormationPreset.F_4_3_3,
    val tokens: List<BoardToken> = emptyList()
)

class TacticsViewModel(
    private val repository: CoachRepository
) : ViewModel() {

    val uiState: StateFlow<TacticsUiState> = combine(
        repository.observeFormation(),
        repository.observeBoardTokens()
    ) { formation, tokens ->
        TacticsUiState(formation = formation, tokens = tokens)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = TacticsUiState()
    )

    fun selectFormation(preset: FormationPreset) {
        viewModelScope.launch {
            repository.applyFormation(preset)
        }
    }

    fun moveToken(tokenId: String, xFraction: Float, yFraction: Float) {
        viewModelScope.launch {
            repository.moveBoardToken(tokenId, xFraction, yFraction)
        }
    }

    fun resetFormation() {
        viewModelScope.launch {
            repository.applyFormation(uiState.value.formation)
        }
    }

    companion object {
        fun factory(repository: CoachRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return TacticsViewModel(repository) as T
                }
            }
    }
}
