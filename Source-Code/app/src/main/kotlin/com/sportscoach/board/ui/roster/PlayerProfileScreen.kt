package com.sportscoach.board.ui.roster

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.sportscoach.board.domain.model.Player
import com.sportscoach.board.ui.components.AthleticBadge
import com.sportscoach.board.ui.components.AthleticCard
import com.sportscoach.board.ui.components.AthleticMetricBarChart
import com.sportscoach.board.ui.components.AthleticPrimaryButton
import com.sportscoach.board.ui.components.AthleticTextField
import com.sportscoach.board.ui.components.BadgeTone
import com.sportscoach.board.ui.components.ChartBarData
import com.sportscoach.board.ui.theme.AthleticSpacing

@Composable
fun PlayerProfileScreen(
    player: Player,
    isCoach: Boolean,
    onSaveNote: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var privateNote by remember(player.id) { mutableStateOf(player.notes) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AthleticSpacing.md),
        verticalArrangement = Arrangement.spacedBy(AthleticSpacing.sm)
    ) {
        AthleticCard(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(AthleticSpacing.xxs)) {
                    Text("#${player.number} ${player.name}", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text(player.position.label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                AthleticBadge(
                    label = if (player.isAvailable) "AVAILABLE" else "RECOVERY",
                    tone = if (player.isAvailable) BadgeTone.SUCCESS else BadgeTone.WARNING
                )
            }
        }

        AthleticCard(modifier = Modifier.fillMaxWidth()) {
            Text("Fitness Progress", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            AthleticMetricBarChart(
                bars = listOf(
                    ChartBarData("W1", (player.fitnessScore - 6).coerceAtLeast(50).toFloat()),
                    ChartBarData("W2", (player.fitnessScore - 4).coerceAtLeast(50).toFloat()),
                    ChartBarData("W3", (player.fitnessScore - 1).coerceAtLeast(50).toFloat()),
                    ChartBarData("W4", player.fitnessScore.toFloat())
                ),
                maxValue = 100f,
                modifier = Modifier.padding(top = AthleticSpacing.sm)
            )
        }

        if (isCoach) {
            AthleticCard(modifier = Modifier.fillMaxWidth()) {
                Text("Private Coach Notes", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                AthleticTextField(
                    value = privateNote,
                    onValueChange = { privateNote = it },
                    label = "Performance & tactical notes",
                    singleLine = false,
                    modifier = Modifier.padding(vertical = AthleticSpacing.xs)
                )
                AthleticPrimaryButton(
                    text = "Save Note",
                    onClick = { onSaveNote(privateNote) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
