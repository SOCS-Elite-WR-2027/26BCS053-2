package com.sportscoach.board.ui.calendar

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

enum class CalendarViewMode(val label: String) { MONTH("Month"), WEEK("Week"), DAY("Day") }
enum class CalendarEventType(val label: String) { TRAINING("Training"), MATCH("Match"), TOURNAMENT("Tournament"), REST("Rest Day") }

data class TeamCalendarEvent(
    val id: String,
    val title: String,
    val dateLabel: String,
    val timeLabel: String,
    val venue: String,
    val type: CalendarEventType
)

@Composable
fun TeamCalendarScreen(
    events: List<TeamCalendarEvent>,
    modifier: Modifier = Modifier
) {
    var mode by remember { mutableStateOf(CalendarViewMode.WEEK) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = AthleticSpacing.md),
        verticalArrangement = Arrangement.spacedBy(AthleticSpacing.sm)
    ) {
        Text(
            text = "Team Calendar",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = AthleticSpacing.sm)
        )
        Row(horizontalArrangement = Arrangement.spacedBy(AthleticSpacing.xs)) {
            CalendarViewMode.entries.forEach { option ->
                FilterChip(
                    selected = mode == option,
                    onClick = { mode = option },
                    label = { Text(option.label) }
                )
            }
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(AthleticSpacing.xs)) {
            items(events, key = { it.id }) { event ->
                AthleticCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(AthleticSpacing.xxs)) {
                            Text(event.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(
                                "${event.dateLabel} • ${event.timeLabel} • ${event.venue}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        AthleticBadge(
                            label = event.type.label.uppercase(),
                            tone = when (event.type) {
                                CalendarEventType.MATCH -> BadgeTone.WARNING
                                CalendarEventType.TOURNAMENT -> BadgeTone.INFO
                                CalendarEventType.REST -> BadgeTone.NEUTRAL
                                CalendarEventType.TRAINING -> BadgeTone.SUCCESS
                            }
                        )
                    }
                }
            }
        }
    }
}
