package com.sportscoach.board.ui.drills

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import com.sportscoach.board.domain.model.DrillIntensity
import com.sportscoach.board.ui.components.AthleticBadge
import com.sportscoach.board.ui.components.AthleticCard
import com.sportscoach.board.ui.components.AthleticTextField
import com.sportscoach.board.ui.components.BadgeTone
import com.sportscoach.board.ui.theme.AthleticSpacing

@Composable
fun DrillsScreen(
    uiState: DrillsUiState,
    onSelectIntensity: (DrillIntensity?) -> Unit,
    onToggleCompleted: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    var favoriteIds by remember { mutableStateOf(setOf<String>()) }

    val filteredDrills = uiState.drills.filter { drill ->
        searchQuery.isBlank() ||
            drill.title.contains(searchQuery, ignoreCase = true) ||
            drill.focus.contains(searchQuery, ignoreCase = true)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = AthleticSpacing.md),
        verticalArrangement = Arrangement.spacedBy(AthleticSpacing.sm)
    ) {
        Text(
            text = "Training Drill Library",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = AthleticSpacing.sm)
        )

        AthleticTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = "Search drills",
            placeholder = "Title or category",
            leadingIcon = Icons.Default.Search
        )

        Row(horizontalArrangement = Arrangement.spacedBy(AthleticSpacing.xs)) {
            FilterChip(
                selected = uiState.selectedIntensity == null,
                onClick = { onSelectIntensity(null) },
                label = { Text("All") }
            )
            DrillIntensity.entries.forEach { intensity ->
                FilterChip(
                    selected = uiState.selectedIntensity == intensity,
                    onClick = { onSelectIntensity(intensity) },
                    label = { Text(intensity.label) }
                )
            }
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(AthleticSpacing.xs)) {
            items(filteredDrills, key = { it.id }) { drill ->
                val isFavorite = drill.id in favoriteIds
                AthleticCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = drill.isCompleted,
                            onCheckedChange = { onToggleCompleted(drill.id) }
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(AthleticSpacing.xxs)
                        ) {
                            Text(
                                text = drill.title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold,
                                textDecoration = if (drill.isCompleted) TextDecoration.LineThrough else TextDecoration.None
                            )
                            Text(
                                text = "${drill.focus} • ${drill.durationMinutes} min",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        AthleticBadge(
                            label = drill.intensity.label.uppercase(),
                            tone = when (drill.intensity) {
                                DrillIntensity.LOW -> BadgeTone.INFO
                                DrillIntensity.MEDIUM -> BadgeTone.SUCCESS
                                DrillIntensity.HIGH -> BadgeTone.WARNING
                            }
                        )
                        IconButton(
                            onClick = {
                                favoriteIds = if (isFavorite) favoriteIds - drill.id else favoriteIds + drill.id
                            }
                        ) {
                            Icon(
                                imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = "Favorite drill",
                                tint = if (isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}
