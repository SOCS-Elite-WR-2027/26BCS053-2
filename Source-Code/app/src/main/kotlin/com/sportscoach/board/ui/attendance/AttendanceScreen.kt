package com.sportscoach.board.ui.attendance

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
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.sportscoach.board.ui.components.AthleticBadge
import com.sportscoach.board.ui.components.AthleticCard
import com.sportscoach.board.ui.components.AthleticOutlinedButton
import com.sportscoach.board.ui.components.BadgeTone
import com.sportscoach.board.ui.theme.AthleticSpacing

enum class AttendanceStatus(val label: String) {
    PRESENT("Present"),
    ABSENT("Absent"),
    LATE("Late"),
    EXCUSED("Excused")
}

data class PlayerAttendanceEntry(
    val playerId: String,
    val playerName: String,
    val number: Int,
    val status: AttendanceStatus
)

@Composable
fun AttendanceScreen(
    entries: List<PlayerAttendanceEntry>,
    onUpdateStatus: (String, AttendanceStatus) -> Unit,
    onMarkAllPresent: () -> Unit,
    modifier: Modifier = Modifier
) {
    val presentCount = entries.count { it.status == AttendanceStatus.PRESENT || it.status == AttendanceStatus.LATE }
    val percent = if (entries.isEmpty()) 0 else (presentCount * 100) / entries.size

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = AthleticSpacing.md),
        verticalArrangement = Arrangement.spacedBy(AthleticSpacing.sm)
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = AthleticSpacing.sm),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("Attendance", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text("Team attendance: $percent%", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                AthleticBadge(label = "$percent%", tone = if (percent >= 80) BadgeTone.SUCCESS else BadgeTone.WARNING)
            }
        }
        item {
            AthleticOutlinedButton(
                text = "Mark All Present",
                onClick = onMarkAllPresent,
                modifier = Modifier.fillMaxWidth()
            )
        }
        items(entries, key = { it.playerId }) { entry ->
            AthleticCard(modifier = Modifier.fillMaxWidth()) {
                Text("#${entry.number} ${entry.playerName}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(AthleticSpacing.xxs),
                    modifier = Modifier.padding(top = AthleticSpacing.xs)
                ) {
                    AttendanceStatus.entries.forEach { status ->
                        FilterChip(
                            selected = entry.status == status,
                            onClick = { onUpdateStatus(entry.playerId, status) },
                            label = { Text(status.label) }
                        )
                    }
                }
            }
        }
    }
}
