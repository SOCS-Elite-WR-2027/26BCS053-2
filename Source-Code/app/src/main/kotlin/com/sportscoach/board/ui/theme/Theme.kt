package com.sportscoach.board.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val EmeraldPrimary = Color(0xFF0F7A4D)
private val EmeraldContainer = Color(0xFFC8F0DA)
private val OnEmeraldContainer = Color(0xFF002112)
private val SlateSecondary = Color(0xFF3E5262)
private val SlateContainer = Color(0xFFD6E4F0)
private val AmberTertiary = Color(0xFFD97706)

private val LightColorScheme = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = Color.White,
    primaryContainer = EmeraldContainer,
    onPrimaryContainer = OnEmeraldContainer,
    secondary = SlateSecondary,
    onSecondary = Color.White,
    secondaryContainer = SlateContainer,
    onSecondaryContainer = Color(0xFF0E1D28),
    tertiary = AmberTertiary,
    onTertiary = Color.White,
    background = Color(0xFFF6F8F7),
    onBackground = Color(0xFF151C18),
    surface = Color.White,
    onSurface = Color(0xFF151C18),
    surfaceVariant = Color(0xFFE7ECE9),
    onSurfaceVariant = Color(0xFF424D47)
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF7ADBA6),
    onPrimary = Color(0xFF003821),
    primaryContainer = Color(0xFF005232),
    onPrimaryContainer = EmeraldContainer,
    secondary = Color(0xFFB4C8DA),
    onSecondary = Color(0xFF1E3240),
    secondaryContainer = Color(0xFF2B4152),
    onSecondaryContainer = SlateContainer,
    tertiary = Color(0xFFFBBF24),
    onTertiary = Color(0xFF3F2300),
    background = Color(0xFF0E1411),
    onBackground = Color(0xFFE2E8E4),
    surface = Color(0xFF161D19),
    onSurface = Color(0xFFE2E8E4),
    surfaceVariant = Color(0xFF25302A),
    onSurfaceVariant = Color(0xFFC1CCC5)
)

@Composable
fun SportsCoachBoardTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        content = content
    )
}
