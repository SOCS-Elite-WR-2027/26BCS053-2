package com.sportscoach.board.ui.drills

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.sportscoach.board.domain.model.Drill
import com.sportscoach.board.domain.model.DrillIntensity
import com.sportscoach.board.domain.repository.CoachRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DrillsUiState(
    val selectedIntensity: DrillIntensity? = null,
    val drills: List<Drill> = emptyList()
)

class DrillsViewModel(
    private val repository: CoachRepository
) : ViewModel() {

    private val selectedIntensity = MutableStateFlow<DrillIntensity?>(null)

    val uiState: StateFlow<DrillsUiState> = combine(
        repository.observeDrills(),
        selectedIntensity
    ) { drills, filter ->
        DrillsUiState(
            selectedIntensity = filter,
            drills = if (filter == null) drills else drills.filter { it.intensity == filter }
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DrillsUiState()
    )

    fun selectIntensity(intensity: DrillIntensity?) {
        selectedIntensity.value = intensity
    }

    fun toggleDrillCompleted(drillId: String) {
        viewModelScope.launch {
            repository.toggleDrillCompleted(drillId)
        }
    }

    companion object {
        fun factory(repository: CoachRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return DrillsViewModel(repository) as T
                }
            }
    }
}
