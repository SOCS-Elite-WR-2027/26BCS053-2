package com.sportscoach.board.ui.intelligence

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.sportscoach.board.ui.components.AthleticBadge
import com.sportscoach.board.ui.components.AthleticCard
import com.sportscoach.board.ui.components.AthleticOutlinedButton
import com.sportscoach.board.ui.components.BadgeTone
import com.sportscoach.board.ui.theme.AthleticSpacing

data class TrainingRecommendation(
    val id: String,
    val title: String,
    val reason: String,
    val status: String = "Pending"
)

data class ExportReportItem(
    val id: String,
    val title: String,
    val format: String
)

@Composable
fun InsightsAndReportsScreen(
    recommendations: List<TrainingRecommendation>,
    reports: List<ExportReportItem>,
    isOfflineMode: Boolean,
    pendingSyncCount: Int,
    onAcceptRecommendation: (String) -> Unit,
    onRejectRecommendation: (String) -> Unit,
    onExportReport: (ExportReportItem) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = AthleticSpacing.md),
        verticalArrangement = Arrangement.spacedBy(AthleticSpacing.sm)
    ) {
        item {
            Text(
                text = "Insights, Reports & Sync",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = AthleticSpacing.sm)
            )
        }
        item {
            AthleticCard(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text("Offline Sync Status", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text("$pendingSyncCount pending change(s)", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    AthleticBadge(
                        label = if (isOfflineMode) "OFFLINE" else "SYNCED",
                        tone = if (isOfflineMode) BadgeTone.WARNING else BadgeTone.SUCCESS
                    )
                }
            }
        }
        item { Text("Smart Training Recommendations", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold) }
        items(recommendations, key = { it.id }) { rec ->
            AthleticCard(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(rec.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    AthleticBadge(label = rec.status.uppercase(), tone = BadgeTone.INFO)
                }
                Text(rec.reason, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = AthleticSpacing.xxs))
                Row(horizontalArrangement = Arrangement.spacedBy(AthleticSpacing.xs)) {
                    TextButton(onClick = { onAcceptRecommendation(rec.id) }) { Text("Accept") }
                    TextButton(onClick = { onRejectRecommendation(rec.id) }) { Text("Dismiss") }
                }
            }
        }
        item { Text("Reports & Exports", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold) }
        items(reports, key = { it.id }) { report ->
            AthleticCard(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text(report.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                        Text("Format: ${report.format}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    AthleticOutlinedButton(text = "Export", onClick = { onExportReport(report) })
                }
            }
        }
    }
}
