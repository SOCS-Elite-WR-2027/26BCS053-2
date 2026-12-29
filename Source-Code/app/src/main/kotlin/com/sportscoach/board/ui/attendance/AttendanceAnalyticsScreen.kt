package com.sportscoach.board.ui.attendance

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.sportscoach.board.ui.components.AthleticMetricBarChart
import com.sportscoach.board.ui.components.BadgeTone
import com.sportscoach.board.ui.components.ChartBarData
import com.sportscoach.board.ui.theme.AthleticSpacing

enum class AttendancePeriod(val label: String) { WEEKLY("Weekly"), MONTHLY("Monthly"), SEASON("Season") }

@Composable
fun AttendanceAnalyticsScreen(
    topAttendees: List<Pair<String, Int>>,
    repeatedAbsences: List<Pair<String, Int>>,
    modifier: Modifier = Modifier
) {
    var period by remember { mutableStateOf(AttendancePeriod.WEEKLY) }
    val chartBars = when (period) {
        AttendancePeriod.WEEKLY -> listOf(
            ChartBarData("Mon", 92f), ChartBarData("Tue", 88f), ChartBarData("Wed", 95f),
            ChartBarData("Thu", 85f), ChartBarData("Fri", 94f)
        )
        AttendancePeriod.MONTHLY -> listOf(
            ChartBarData("W1", 89f), ChartBarData("W2", 91f), ChartBarData("W3", 94f), ChartBarData("W4", 92f)
        )
        AttendancePeriod.SEASON -> listOf(
            ChartBarData("Aug", 86f), ChartBarData("Sep", 90f), ChartBarData("Oct", 93f), ChartBarData("Nov", 95f)
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AthleticSpacing.md),
        verticalArrangement = Arrangement.spacedBy(AthleticSpacing.sm)
    ) {
        Text("Attendance Analytics", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Row(horizontalArrangement = Arrangement.spacedBy(AthleticSpacing.xs)) {
            AttendancePeriod.entries.forEach { option ->
                FilterChip(
                    selected = period == option,
                    onClick = { period = option },
                    label = { Text(option.label) }
                )
            }
        }
        AthleticCard(modifier = Modifier.fillMaxWidth()) {
            Text("${period.label} Trend (%)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            AthleticMetricBarChart(
                bars = chartBars,
                maxValue = 100f,
                modifier = Modifier.padding(top = AthleticSpacing.sm)
            )
        }
        AthleticCard(modifier = Modifier.fillMaxWidth()) {
            Text("Highest Attendance", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            topAttendees.forEach { (name, pct) ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = AthleticSpacing.xxs),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(name, style = MaterialTheme.typography.bodyMedium)
                    AthleticBadge(label = "$pct%", tone = BadgeTone.SUCCESS)
                }
            }
        }
        AthleticCard(modifier = Modifier.fillMaxWidth()) {
            Text("Repeated Absences", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            repeatedAbsences.forEach { (name, count) ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = AthleticSpacing.xxs),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(name, style = MaterialTheme.typography.bodyMedium)
                    AthleticBadge(label = "$count missed", tone = BadgeTone.WARNING)
                }
            }
        }
    }
}
