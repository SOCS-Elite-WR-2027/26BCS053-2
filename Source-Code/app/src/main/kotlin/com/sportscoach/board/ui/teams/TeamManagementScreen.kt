package com.sportscoach.board.ui.teams

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.sportscoach.board.domain.model.Team
import com.sportscoach.board.ui.components.AthleticBadge
import com.sportscoach.board.ui.components.AthleticCard
import com.sportscoach.board.ui.components.AthleticConfirmDialog
import com.sportscoach.board.ui.components.BadgeTone
import com.sportscoach.board.ui.theme.AthleticSpacing

@Composable
fun TeamManagementScreen(
    teams: List<Team>,
    activeTeamId: String?,
    onSelectTeam: (String) -> Unit,
    onCreateTeam: (String, String, String, String) -> Unit,
    onToggleArchive: (String) -> Unit,
    onDeleteTeam: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var pendingDeleteId by remember { mutableStateOf<String?>(null) }

    Scaffold(
        modifier = modifier,
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onCreateTeam("U-17 Development", "Football", "Academy", "2026-27") },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Create team", tint = MaterialTheme.colorScheme.onPrimary)
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = AthleticSpacing.md),
            verticalArrangement = Arrangement.spacedBy(AthleticSpacing.sm)
        ) {
            item {
                Text(
                    text = "Teams",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = AthleticSpacing.sm)
                )
            }
            items(teams, key = { it.id }) { team ->
                AthleticCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(AthleticSpacing.xxs)) {
                            Text(team.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(
                                "${team.sport} • ${team.category} • ${team.ageGroup} • ${team.season}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        AthleticBadge(
                            label = if (team.isArchived) "ARCHIVED" else if (team.id == activeTeamId) "ACTIVE" else "SQUAD",
                            tone = if (team.isArchived) BadgeTone.NEUTRAL else if (team.id == activeTeamId) BadgeTone.SUCCESS else BadgeTone.INFO
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(AthleticSpacing.xs)) {
                        if (!team.isArchived && team.id != activeTeamId) {
                            TextButton(onClick = { onSelectTeam(team.id) }) { Text("Switch") }
                        }
                        TextButton(onClick = { onToggleArchive(team.id) }) {
                            Text(if (team.isArchived) "Restore" else "Archive")
                        }
                        TextButton(onClick = { pendingDeleteId = team.id }) {
                            Text("Delete", color = MaterialTheme.colorScheme.error)
                        }
                    }
                }
            }
        }
    }

    pendingDeleteId?.let { id ->
        AthleticConfirmDialog(
            title = "Delete Team",
            message = "This will remove the team from your workspace.",
            confirmText = "Delete",
            onConfirm = {
                onDeleteTeam(id)
                pendingDeleteId = null
            },
            onDismiss = { pendingDeleteId = null }
        )
    }
}
