package com.sportscoach.board.ui.training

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
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.sportscoach.board.ui.components.AthleticBadge
import com.sportscoach.board.ui.components.AthleticCard
import com.sportscoach.board.ui.components.BadgeTone
import com.sportscoach.board.ui.theme.AthleticSpacing

data class TrainingSession(
    val id: String,
    val title: String,
    val date: String,
    val time: String,
    val venue: String,
    val durationMinutes: Int,
    val objective: String,
    val equipment: String,
    val isCancelled: Boolean = false
)

@Composable
fun TrainingSessionPlannerScreen(
    sessions: List<TrainingSession>,
    onCreateSession: () -> Unit,
    onDuplicateSession: (String) -> Unit,
    onCancelSession: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        floatingActionButton = {
            FloatingActionButton(onClick = onCreateSession, containerColor = MaterialTheme.colorScheme.primary) {
                Icon(Icons.Default.Add, contentDescription = "Schedule session", tint = MaterialTheme.colorScheme.onPrimary)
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
                    text = "Training Session Planner",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = AthleticSpacing.sm)
                )
            }
            items(sessions, key = { it.id }) { session ->
                AthleticCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(AthleticSpacing.xxs)) {
                            Text(session.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(
                                "${session.date} • ${session.time} • ${session.durationMinutes} min",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text("${session.venue} • Equipment: ${session.equipment}", style = MaterialTheme.typography.bodySmall)
                            Text("Objective: ${session.objective}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        AthleticBadge(
                            label = if (session.isCancelled) "CANCELLED" else "SCHEDULED",
                            tone = if (session.isCancelled) BadgeTone.NEUTRAL else BadgeTone.SUCCESS
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(AthleticSpacing.xs)) {
                        TextButton(onClick = { onDuplicateSession(session.id) }) { Text("Duplicate") }
                        if (!session.isCancelled) {
                            TextButton(onClick = { onCancelSession(session.id) }) {
                                Text("Cancel", color = MaterialTheme.colorScheme.error)
                            }
                        }
                    }
                }
            }
        }
    }
}
