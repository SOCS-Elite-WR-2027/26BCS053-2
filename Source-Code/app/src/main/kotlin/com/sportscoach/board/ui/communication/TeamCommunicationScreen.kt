package com.sportscoach.board.ui.communication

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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.sportscoach.board.ui.components.AthleticBadge
import com.sportscoach.board.ui.components.AthleticCard
import com.sportscoach.board.ui.components.AthleticPrimaryButton
import com.sportscoach.board.ui.components.AthleticTextField
import com.sportscoach.board.ui.components.BadgeTone
import com.sportscoach.board.ui.theme.AthleticSpacing

data class TeamAnnouncement(
    val id: String,
    val title: String,
    val message: String,
    val timestamp: String,
    val isRead: Boolean = false
)

@Composable
fun TeamCommunicationScreen(
    announcements: List<TeamAnnouncement>,
    isCoach: Boolean,
    onPublish: (String, String) -> Unit,
    onMarkRead: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var draftTitle by remember { mutableStateOf("") }
    var draftBody by remember { mutableStateOf("") }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = AthleticSpacing.md),
        verticalArrangement = Arrangement.spacedBy(AthleticSpacing.sm)
    ) {
        item {
            Text(
                text = "Team Communication",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = AthleticSpacing.sm)
            )
        }

        if (isCoach) {
            item {
                AthleticCard(modifier = Modifier.fillMaxWidth()) {
                    Text("Publish Announcement", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                    AthleticTextField(
                        value = draftTitle,
                        onValueChange = { draftTitle = it },
                        label = "Title",
                        modifier = Modifier.padding(top = AthleticSpacing.xs)
                    )
                    AthleticTextField(
                        value = draftBody,
                        onValueChange = { draftBody = it },
                        label = "Message",
                        singleLine = false,
                        modifier = Modifier.padding(vertical = AthleticSpacing.xs)
                    )
                    AthleticPrimaryButton(
                        text = "Send to Team",
                        enabled = draftTitle.isNotBlank() && draftBody.isNotBlank(),
                        onClick = {
                            onPublish(draftTitle.trim(), draftBody.trim())
                            draftTitle = ""
                            draftBody = ""
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        items(announcements, key = { it.id }) { item ->
            AthleticCard(modifier = Modifier.fillMaxWidth(), useGradient = !item.isRead) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(item.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    AthleticBadge(
                        label = if (item.isRead) "READ" else "NEW",
                        tone = if (item.isRead) BadgeTone.NEUTRAL else BadgeTone.SUCCESS
                    )
                }
                Text(
                    text = item.message,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = AthleticSpacing.xxs)
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = AthleticSpacing.xxs),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(item.timestamp, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    if (!item.isRead) {
                        TextButton(onClick = { onMarkRead(item.id) }) { Text("Mark Read") }
                    }
                }
            }
        }
    }
}
