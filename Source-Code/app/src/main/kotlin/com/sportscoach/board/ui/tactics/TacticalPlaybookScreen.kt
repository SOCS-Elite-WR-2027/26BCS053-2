package com.sportscoach.board.ui.tactics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.sportscoach.board.ui.components.AthleticBadge
import com.sportscoach.board.ui.components.AthleticCard
import com.sportscoach.board.ui.components.BadgeTone
import com.sportscoach.board.ui.theme.AthleticSpacing

enum class PlayCategory(val label: String) {
    ATTACKING("Attacking"),
    DEFENDING("Defending"),
    TRANSITION("Transitions"),
    SET_PIECE("Set Pieces")
}

data class TacticalPlay(
    val id: String,
    val title: String,
    val category: PlayCategory,
    val formation: String,
    val instructions: String
)

@Composable
fun TacticalPlaybookScreen(
    plays: List<TacticalPlay>,
    modifier: Modifier = Modifier
) {
    var selectedCategory by remember { mutableStateOf<PlayCategory?>(null) }
    val filtered = if (selectedCategory == null) plays else plays.filter { it.category == selectedCategory }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = AthleticSpacing.md),
        verticalArrangement = Arrangement.spacedBy(AthleticSpacing.sm)
    ) {
        Text("Tactical Playbook", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = AthleticSpacing.sm))
        Row(horizontalArrangement = Arrangement.spacedBy(AthleticSpacing.xs)) {
            FilterChip(selected = selectedCategory == null, onClick = { selectedCategory = null }, label = { Text("All") })
            PlayCategory.entries.forEach { cat ->
                FilterChip(selected = selectedCategory == cat, onClick = { selectedCategory = cat }, label = { Text(cat.label) })
            }
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(AthleticSpacing.xs)) {
            items(filtered, key = { it.id }) { play ->
                AthleticCard(modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(play.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        AthleticBadge(label = play.formation, tone = BadgeTone.SUCCESS)
                    }
                    Text(play.category.label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                    Text(play.instructions, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = AthleticSpacing.xxs))
                }
            }
        }
    }
}
