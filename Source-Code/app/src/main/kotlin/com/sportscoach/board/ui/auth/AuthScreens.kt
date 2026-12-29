package com.sportscoach.board.ui.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.sportscoach.board.domain.model.UserRole
import com.sportscoach.board.ui.components.AthleticBadge
import com.sportscoach.board.ui.components.AthleticCard
import com.sportscoach.board.ui.components.AthleticLoadingIndicator
import com.sportscoach.board.ui.components.AthleticPrimaryButton
import com.sportscoach.board.ui.components.AthleticTextField
import com.sportscoach.board.ui.components.BadgeTone
import com.sportscoach.board.ui.theme.AthleticSpacing

@Composable
fun AuthScreen(
    uiState: AuthUiState,
    onSwitchMode: (AuthMode) -> Unit,
    onFullNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSelectRole: (UserRole) -> Unit,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AthleticSpacing.lg),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AthleticBadge(label = "SPORTSCOACH BOARD", tone = BadgeTone.SUCCESS)
        Spacer(modifier = Modifier.height(AthleticSpacing.sm))
        Text(
            text = when (uiState.mode) {
                AuthMode.LOGIN -> "Welcome Back, Coach"
                AuthMode.REGISTER -> "Create Your Account"
                AuthMode.FORGOT_PASSWORD -> "Reset Password"
            },
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = when (uiState.mode) {
                AuthMode.LOGIN -> "Sign in to manage teams, drills, and tactics"
                AuthMode.REGISTER -> "Choose your role to get started"
                AuthMode.FORGOT_PASSWORD -> "We'll send a reset link to your email"
            },
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(AthleticSpacing.lg))

        AthleticCard(modifier = Modifier.fillMaxWidth()) {
            if (uiState.mode == AuthMode.REGISTER) {
                AthleticTextField(
                    value = uiState.fullName,
                    onValueChange = onFullNameChange,
                    label = "Full Name",
                    leadingIcon = Icons.Default.Person
                )
                Spacer(modifier = Modifier.height(AthleticSpacing.sm))
                Text("Select Role", style = MaterialTheme.typography.labelLarge)
                Spacer(modifier = Modifier.height(AthleticSpacing.xs))
                Row(horizontalArrangement = Arrangement.spacedBy(AthleticSpacing.xs)) {
                    UserRole.entries.forEach { role ->
                        FilterChip(
                            selected = uiState.selectedRole == role,
                            onClick = { onSelectRole(role) },
                            label = { Text(role.label) }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(AthleticSpacing.sm))
            }

            AthleticTextField(
                value = uiState.email,
                onValueChange = onEmailChange,
                label = "Email",
                placeholder = "coach@sportscoach.app",
                leadingIcon = Icons.Default.Email
            )

            if (uiState.mode != AuthMode.FORGOT_PASSWORD) {
                Spacer(modifier = Modifier.height(AthleticSpacing.sm))
                AthleticTextField(
                    value = uiState.password,
                    onValueChange = onPasswordChange,
                    label = "Password",
                    placeholder = "Minimum 6 characters",
                    leadingIcon = Icons.Default.Lock
                )
            }

            uiState.errorMessage?.let { error ->
                Spacer(modifier = Modifier.height(AthleticSpacing.xs))
                Text(error, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }

            uiState.infoMessage?.let { info ->
                Spacer(modifier = Modifier.height(AthleticSpacing.xs))
                Text(info, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodySmall)
            }

            Spacer(modifier = Modifier.height(AthleticSpacing.md))

            if (uiState.isLoading) {
                AthleticLoadingIndicator(
                    label = "Authenticating...",
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            } else {
                AthleticPrimaryButton(
                    text = when (uiState.mode) {
                        AuthMode.LOGIN -> "Sign In"
                        AuthMode.REGISTER -> "Create Account"
                        AuthMode.FORGOT_PASSWORD -> "Send Reset Link"
                    },
                    onClick = onSubmit,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(AthleticSpacing.xs))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                when (uiState.mode) {
                    AuthMode.LOGIN -> {
                        TextButton(onClick = { onSwitchMode(AuthMode.FORGOT_PASSWORD) }) {
                            Text("Forgot password?")
                        }
                        TextButton(onClick = { onSwitchMode(AuthMode.REGISTER) }) {
                            Text("Create account")
                        }
                    }
                    AuthMode.REGISTER, AuthMode.FORGOT_PASSWORD -> {
                        TextButton(onClick = { onSwitchMode(AuthMode.LOGIN) }) {
                            Text("Back to Sign In")
                        }
                    }
                }
            }
        }
    }
}
