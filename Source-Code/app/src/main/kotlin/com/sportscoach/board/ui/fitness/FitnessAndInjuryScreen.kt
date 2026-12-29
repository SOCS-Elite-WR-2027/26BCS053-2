package com.sportscoach.board.ui.fitness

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
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.sportscoach.board.ui.components.AthleticBadge
import com.sportscoach.board.ui.components.AthleticCard
import com.sportscoach.board.ui.components.AthleticMetricBarChart
import com.sportscoach.board.ui.components.BadgeTone
import com.sportscoach.board.ui.components.ChartBarData
import com.sportscoach.board.ui.theme.AthleticSpacing

data class FitnessAssessment(
    val playerName: String,
    val stamina: Int,
    val speed: Int,
    val strength: Int,
    val agility: Int,
    val endurance: Int,
    val date: String
)

data class InjuryRecord(
    val id: String,
    val playerName: String,
    val injuryType: String,
    val severity: String,
    val status: String,
    val returnDate: String
)

@Composable
fun FitnessAndInjuryScreen(
    assessment: FitnessAssessment,
    injuries: List<InjuryRecord>,
    isCoach: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AthleticSpacing.md),
        verticalArrangement = Arrangement.spacedBy(AthleticSpacing.sm)
    ) {
        Text("Fitness & Performance", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        AthleticCard(modifier = Modifier.fillMaxWidth()) {
            Text("${assessment.playerName} • ${assessment.date}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            AthleticMetricBarChart(
                bars = listOf(
                    ChartBarData("STM", assessment.stamina.toFloat()),
                    ChartBarData("SPD", assessment.speed.toFloat()),
                    ChartBarData("STR", assessment.strength.toFloat()),
                    ChartBarData("AGL", assessment.agility.toFloat()),
                    ChartBarData("END", assessment.endurance.toFloat())
                ),
                maxValue = 100f,
                modifier = Modifier.padding(top = AthleticSpacing.sm)
            )
        }
        Text("Injury & Recovery", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        injuries.forEach { injury ->
            AthleticCard(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column(verticalArrangement = Arrangement.spacedBy(AthleticSpacing.xxs)) {
                        Text(injury.playerName, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(
                            text = if (isCoach) "${injury.injuryType} • ${injury.severity} • Return: ${injury.returnDate}"
                            else "Status: ${injury.status}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    AthleticBadge(
                        label = injury.status.uppercase(),
                        tone = if (injury.status.equals("Cleared", ignoreCase = true)) BadgeTone.SUCCESS else BadgeTone.WARNING
                    )
                }
            }
        }
    }
}
