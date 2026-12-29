package com.sportscoach.board.ui.roster

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.sportscoach.board.domain.model.PlayerPosition
import com.sportscoach.board.ui.components.AthleticBadge
import com.sportscoach.board.ui.components.AthleticCard
import com.sportscoach.board.ui.components.AthleticTextField
import com.sportscoach.board.ui.components.BadgeTone
import com.sportscoach.board.ui.theme.AthleticSpacing

@Composable
fun RosterScreen(
    uiState: RosterUiState,
    onSelectPosition: (PlayerPosition?) -> Unit,
    onToggleAvailability: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    var sortByFitness by remember { mutableStateOf(false) }

    val visiblePlayers = uiState.players
        .filter { player ->
            searchQuery.isBlank() ||
                player.name.contains(searchQuery, ignoreCase = true) ||
                player.number.toString() == searchQuery.trim()
        }
        .let { list ->
            if (sortByFitness) list.sortedByDescending { it.fitnessScore } else list.sortedBy { it.number }
        }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = AthleticSpacing.md),
        verticalArrangement = Arrangement.spacedBy(AthleticSpacing.sm)
    ) {
        Text(
            text = "Player Management",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = AthleticSpacing.sm)
        )

        AthleticTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = "Search players",
            placeholder = "Name or jersey #",
            leadingIcon = Icons.Default.Search
        )

        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(AthleticSpacing.xs)
        ) {
            FilterChip(
                selected = uiState.selectedPosition == null,
                onClick = { onSelectPosition(null) },
                label = { Text("All") }
            )
            PlayerPosition.entries.forEach { position ->
                FilterChip(
                    selected = uiState.selectedPosition == position,
                    onClick = { onSelectPosition(position) },
                    label = { Text(position.name) }
                )
            }
            FilterChip(
                selected = sortByFitness,
                onClick = { sortByFitness = !sortByFitness },
                label = { Text("Sort: Fitness") }
            )
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(AthleticSpacing.xs)) {
            items(visiblePlayers, key = { it.id }) { player ->
                AthleticCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(AthleticSpacing.xxs)
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(AthleticSpacing.xs),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "#${player.number} ${player.name}",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold
                                )
                                AthleticBadge(
                                    label = player.position.name,
                                    tone = if (player.isAvailable) BadgeTone.SUCCESS else BadgeTone.WARNING
                                )
                            }
                            Text(
                                text = "${player.position.label} • Fitness ${player.fitnessScore}%",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            if (player.notes.isNotBlank()) {
                                Text(
                                    text = player.notes,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Switch(
                            checked = player.isAvailable,
                            onCheckedChange = { onToggleAvailability(player.id) }
                        )
                    }
                }
            }
        }
    }
}
