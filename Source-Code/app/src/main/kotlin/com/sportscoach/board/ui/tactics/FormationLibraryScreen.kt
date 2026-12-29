package com.sportscoach.board.ui.tactics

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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.sportscoach.board.ui.components.AthleticBadge
import com.sportscoach.board.ui.components.AthleticCard
import com.sportscoach.board.ui.components.AthleticPrimaryButton
import com.sportscoach.board.ui.components.BadgeTone
import com.sportscoach.board.ui.theme.AthleticSpacing

data class FormationTemplate(
    val id: String,
    val name: String,
    val style: String,
    val description: String
)

private val defaultFormations = listOf(
    FormationTemplate("433", "4-3-3", "Attacking", "Wide wingers with high press and central pivot."),
    FormationTemplate("442", "4-4-2", "Balanced", "Compact two banks of four with strike partnership."),
    FormationTemplate("352", "3-5-2", "Wing-back", "Overloads midfield with attacking wing-backs."),
    FormationTemplate("4231", "4-2-3-1", "Control", "Double pivot stability behind a creative #10."),
    FormationTemplate("343", "3-4-3", "Aggressive", "Front three pressing with wide midfield coverage.")
)

@Composable
fun FormationLibraryScreen(
    formations: List<FormationTemplate> = defaultFormations,
    onApplyFormation: (String) -> Unit,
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
                text = "Formation Library",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = AthleticSpacing.sm)
            )
        }
        items(formations, key = { it.id }) { formation ->
            AthleticCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(formation.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    AthleticBadge(label = formation.style.uppercase(), tone = BadgeTone.INFO)
                }
                Text(
                    text = formation.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(vertical = AthleticSpacing.xs)
                )
                AthleticPrimaryButton(
                    text = "Load on Board",
                    onClick = { onApplyFormation(formation.name) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
