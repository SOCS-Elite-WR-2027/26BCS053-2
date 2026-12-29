package com.sportscoach.board.ui.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sportscoach.board.domain.model.UserRole
import com.sportscoach.board.ui.components.AthleticBadge
import com.sportscoach.board.ui.components.AthleticCard
import com.sportscoach.board.ui.components.AthleticOutlinedButton
import com.sportscoach.board.ui.components.AthleticPrimaryButton
import com.sportscoach.board.ui.components.AthleticTextField
import com.sportscoach.board.ui.components.BadgeTone
import com.sportscoach.board.ui.theme.AthleticSpacing

@Composable
fun OnboardingScreen(
    uiState: OnboardingUiState,
    sports: List<String>,
    onSelectRole: (UserRole) -> Unit,
    onOrgNameChange: (String) -> Unit,
    onSelectSport: (String) -> Unit,
    onTeamNameChange: (String) -> Unit,
    onInviteCodeChange: (String) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
    onSkip: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(AthleticSpacing.lg),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(AthleticSpacing.sm)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AthleticBadge(
                    label = "STEP ${uiState.step + 1} OF ${uiState.totalSteps}",
                    tone = BadgeTone.INFO
                )
                TextButton(onClick = onSkip) { Text("Skip") }
            }

            LinearProgressIndicator(
                progress = { (uiState.step + 1).toFloat() / uiState.totalSteps.toFloat() },
                modifier = Modifier.fillMaxWidth()
            )
        }

        AthleticCard(modifier = Modifier.fillMaxWidth()) {
            when (uiState.step) {
                0 -> {
                    Icon(
                        imageVector = Icons.Default.SportsSoccer,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(AthleticSpacing.sm))
                    Text("Welcome to SportsCoach Board", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text(
                        "Plan training sessions, track attendance, and build winning tactics across phones and tablets.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                1 -> {
                    Icon(
                        imageVector = Icons.Default.VerifiedUser,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(AthleticSpacing.sm))
                    Text("Choose Your Role", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text(
                        "Coaches get full administrative access. Players see their schedule, drills, and team updates.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(AthleticSpacing.md))
                    Row(horizontalArrangement = Arrangement.spacedBy(AthleticSpacing.xs)) {
                        UserRole.entries.forEach { role ->
                            FilterChip(
                                selected = uiState.selectedRole == role,
                                onClick = { onSelectRole(role) },
                                label = { Text(role.label) }
                            )
                        }
                    }
                }
                else -> {
                    Icon(
                        imageVector = Icons.Default.Groups,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(AthleticSpacing.sm))
                    if (uiState.selectedRole == UserRole.COACH) {
                        Text("Setup Your Club & Team", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(AthleticSpacing.sm))
                        AthleticTextField(
                            value = uiState.organizationName,
                            onValueChange = onOrgNameChange,
                            label = "Organization Name",
                            placeholder = "e.g. Elite FC Academy"
                        )
                        Spacer(modifier = Modifier.height(AthleticSpacing.sm))
                        Text("Primary Sport", style = MaterialTheme.typography.labelLarge)
                        Spacer(modifier = Modifier.height(AthleticSpacing.xs))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(AthleticSpacing.xs)) {
                            items(sports) { sport ->
                                FilterChip(
                                    selected = uiState.selectedSport == sport,
                                    onClick = { onSelectSport(sport) },
                                    label = { Text(sport) }
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(AthleticSpacing.sm))
                        AthleticTextField(
                            value = uiState.teamName,
                            onValueChange = onTeamNameChange,
                            label = "First Team Name",
                            placeholder = "e.g. U-19 First Team"
                        )
                    } else {
                        Text("Join Your Team", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        Text(
                            "Ask your coach for the invitation code to connect with your squad.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(AthleticSpacing.sm))
                        AthleticTextField(
                            value = uiState.inviteCode,
                            onValueChange = onInviteCodeChange,
                            label = "Invitation Code",
                            placeholder = "e.g. SCB2026"
                        )
                    }
                }
            }

            uiState.errorMessage?.let { error ->
                Spacer(modifier = Modifier.height(AthleticSpacing.xs))
                Text(error, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(AthleticSpacing.sm)
        ) {
            if (uiState.step > 0) {
                AthleticOutlinedButton(
                    text = "Back",
                    onClick = onBack,
                    modifier = Modifier.weight(1f)
                )
            }
            AthleticPrimaryButton(
                text = if (uiState.step == uiState.totalSteps - 1) "Finish" else "Continue",
                onClick = onNext,
                modifier = Modifier.weight(1f)
            )
        }
    }
}
