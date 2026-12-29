package com.sportscoach.board.ui.matches

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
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
import com.sportscoach.board.domain.model.Player
import com.sportscoach.board.ui.components.AthleticBadge
import com.sportscoach.board.ui.components.AthleticCard
import com.sportscoach.board.ui.components.AthleticPrimaryButton
import com.sportscoach.board.ui.components.BadgeTone
import com.sportscoach.board.ui.theme.AthleticSpacing

@Composable
fun MatchPreparationScreen(
    opponentName: String,
    formation: String,
    squad: List<Player>,
    onSaveLineup: (Set<String>) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedIds by remember { mutableStateOf(squad.filter { it.isAvailable }.take(11).map { it.id }.toSet()) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = AthleticSpacing.md),
        verticalArrangement = Arrangement.spacedBy(AthleticSpacing.sm)
    ) {
        item {
            Column(modifier = Modifier.padding(top = AthleticSpacing.sm)) {
                Text("Match Prep vs $opponentName", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text("Formation: $formation • Selected: ${selectedIds.size}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        items(squad, key = { it.id }) { player ->
            val checked = player.id in selectedIds
            AthleticCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = checked,
                            enabled = player.isAvailable,
                            onCheckedChange = {
                                selectedIds = if (checked) selectedIds - player.id else selectedIds + player.id
                            }
                        )
                        Column {
                            Text("#${player.number} ${player.name}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                            Text(player.position.label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    AthleticBadge(
                        label = if (player.isAvailable) "FIT" else "INJURED",
                        tone = if (player.isAvailable) BadgeTone.SUCCESS else BadgeTone.WARNING
                    )
                }
            }
        }
        item {
            AthleticPrimaryButton(
                text = "Save Starting Lineup",
                onClick = { onSaveLineup(selectedIds) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = AthleticSpacing.md)
            )
        }
    }
}
