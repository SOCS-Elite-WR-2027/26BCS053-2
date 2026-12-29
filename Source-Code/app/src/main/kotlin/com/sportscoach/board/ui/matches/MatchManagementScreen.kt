package com.sportscoach.board.ui.matches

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

data class MatchFixture(
    val id: String,
    val opponent: String,
    val date: String,
    val venue: String,
    val competition: String,
    val isCompleted: Boolean = false,
    val score: String = ""
)

@Composable
fun MatchManagementScreen(
    fixtures: List<MatchFixture>,
    modifier: Modifier = Modifier
) {
    var showCompleted by remember { mutableStateOf(false) }
    val filtered = fixtures.filter { it.isCompleted == showCompleted }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = AthleticSpacing.md),
        verticalArrangement = Arrangement.spacedBy(AthleticSpacing.sm)
    ) {
        Text("Matches", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = AthleticSpacing.sm))
        Row(horizontalArrangement = Arrangement.spacedBy(AthleticSpacing.xs)) {
            FilterChip(selected = !showCompleted, onClick = { showCompleted = false }, label = { Text("Upcoming") })
            FilterChip(selected = showCompleted, onClick = { showCompleted = true }, label = { Text("Completed") })
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(AthleticSpacing.xs)) {
            items(filtered, key = { it.id }) { fixture ->
                AthleticCard(modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column(verticalArrangement = Arrangement.spacedBy(AthleticSpacing.xxs)) {
                            Text("vs ${fixture.opponent}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text("${fixture.date} • ${fixture.venue}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(fixture.competition, style = MaterialTheme.typography.bodySmall)
                        }
                        AthleticBadge(
                            label = if (fixture.isCompleted) fixture.score.ifBlank { "FT" } else "UPCOMING",
                            tone = if (fixture.isCompleted) BadgeTone.SUCCESS else BadgeTone.INFO
                        )
                    }
                }
            }
        }
    }
}
