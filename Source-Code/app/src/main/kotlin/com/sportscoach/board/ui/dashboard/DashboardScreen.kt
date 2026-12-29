package com.sportscoach.board.ui.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.sportscoach.board.domain.model.UserRole
import com.sportscoach.board.ui.components.AthleticBadge
import com.sportscoach.board.ui.components.AthleticCard
import com.sportscoach.board.ui.components.BadgeTone
import com.sportscoach.board.ui.theme.AthleticSpacing

@Composable
fun DashboardScreen(
    uiState: DashboardUiState,
    onOpenTactics: () -> Unit,
    onOpenDrills: () -> Unit,
    onOpenTeams: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = AthleticSpacing.md),
        verticalArrangement = Arrangement.spacedBy(AthleticSpacing.sm)
    ) {
        item {
            Column(
                modifier = Modifier.padding(top = AthleticSpacing.sm, bottom = AthleticSpacing.xxs),
                verticalArrangement = Arrangement.spacedBy(AthleticSpacing.xxs)
            ) {
                AthleticBadge(
                    label = if (uiState.role == UserRole.COACH) "COACH WORKSPACE" else "PLAYER VIEW",
                    tone = BadgeTone.SUCCESS
                )
                Text(
                    text = "Welcome, ${uiState.userName}",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Active formation: ${uiState.activeFormation.label}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(AthleticSpacing.sm)
            ) {
                MetricCard("Squad", "${uiState.availablePlayers}/${uiState.totalPlayers}", "Available", Modifier.weight(1f))
                MetricCard("Attendance", "${uiState.attendancePercent}%", "This week", Modifier.weight(1f))
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(AthleticSpacing.sm)
            ) {
                MetricCard("Matches", "${uiState.upcomingMatches}", "Upcoming", Modifier.weight(1f))
                MetricCard("Avg Fitness", "${uiState.averageFitness}%", "Readiness", Modifier.weight(1f))
            }
        }

        item {
            AthleticCard(modifier = Modifier.fillMaxWidth()) {
                Text("Session Progress", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                val progress = if (uiState.totalDrills == 0) 0f
                else uiState.completedDrills.toFloat() / uiState.totalDrills.toFloat()
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = AthleticSpacing.xs)
                )
                Text(
                    "${uiState.completedDrills} of ${uiState.totalDrills} drills completed",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(AthleticSpacing.xs),
                    modifier = Modifier.padding(top = AthleticSpacing.xs)
                ) {
                    if (uiState.role == UserRole.COACH) {
                        item { AssistChip(onClick = onOpenTeams, label = { Text("Manage Teams") }) }
                        item { AssistChip(onClick = onOpenTactics, label = { Text("View Tactics") }) }
                        item { AssistChip(onClick = onOpenDrills, label = { Text("Schedule Training") }) }
                    } else {
                        item { AssistChip(onClick = onOpenDrills, label = { Text("My Drills") }) }
                        item { AssistChip(onClick = onOpenTactics, label = { Text("Team Tactics") }) }
                    }
                }
            }
        }

        item {
            Text(
                text = "Upcoming Training",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }

        items(uiState.nextDrills, key = { it.id }) { drill ->
            AthleticCard(modifier = Modifier.fillMaxWidth(), useGradient = false) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(AthleticSpacing.xxs)) {
                        Text(drill.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Medium)
                        Text(
                            "${drill.focus} • ${drill.intensity.label} intensity",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text("${drill.durationMinutes} min", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                }
            }
        }

        item {
            Text(
                text = "Recent Activity",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(top = AthleticSpacing.xs)
            )
        }

        items(uiState.recentActivities, key = { it.id }) { activity ->
            AthleticCard(modifier = Modifier.fillMaxWidth(), useGradient = false) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(activity.title, style = MaterialTheme.typography.bodyMedium)
                    Text(activity.timeAgo, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
private fun MetricCard(
    title: String,
    value: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    AthleticCard(modifier = modifier) {
        Text(title, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
