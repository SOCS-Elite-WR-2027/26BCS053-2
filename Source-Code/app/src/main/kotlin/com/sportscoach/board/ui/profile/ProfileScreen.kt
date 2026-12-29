package com.sportscoach.board.ui.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.sportscoach.board.domain.model.AuthUser
import com.sportscoach.board.ui.components.AthleticBadge
import com.sportscoach.board.ui.components.AthleticCard
import com.sportscoach.board.ui.components.AthleticOutlinedButton
import com.sportscoach.board.ui.components.BadgeTone
import com.sportscoach.board.ui.theme.AthleticSpacing

@Composable
fun ProfileScreen(
    user: AuthUser?,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(AthleticSpacing.md),
        verticalArrangement = Arrangement.spacedBy(AthleticSpacing.sm)
    ) {
        Text(
            text = "Profile & Settings",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        AthleticCard(modifier = Modifier.fillMaxWidth()) {
            AthleticBadge(label = user?.role?.label?.uppercase() ?: "GUEST", tone = BadgeTone.SUCCESS)
            Text(
                text = user?.fullName ?: "SportsCoach User",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = AthleticSpacing.xs)
            )
            Text(
                text = user?.email ?: "Not signed in",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (!user?.organizationName.isNullOrBlank()) {
                Text(
                    text = "${user?.organizationName} • ${user?.teamName}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = AthleticSpacing.xxs)
                )
            }
        }
        AthleticOutlinedButton(
            text = "Sign Out",
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
