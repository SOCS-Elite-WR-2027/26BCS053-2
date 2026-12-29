package com.sportscoach.board.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

@Immutable
data class AthleticExtendedColors(
    val cardGradientStart: Color,
    val cardGradientEnd: Color,
    val accentGradientStart: Color,
    val accentGradientEnd: Color,
    val success: Color,
    val warning: Color,
    val info: Color,
    val borderSubtle: Color
) {
    val cardGradient: Brush
        get() = Brush.linearGradient(listOf(cardGradientStart, cardGradientEnd))

    val accentGradient: Brush
        get() = Brush.horizontalGradient(listOf(accentGradientStart, accentGradientEnd))
}

private val DarkExtendedColors = AthleticExtendedColors(
    cardGradientStart = Navy800,
    cardGradientEnd = Navy900,
    accentGradientStart = ElectricGreen,
    accentGradientEnd = ElectricGreenDark,
    success = StatusSuccess,
    warning = StatusWarning,
    info = StatusInfo,
    borderSubtle = Navy600.copy(alpha = 0.55f)
)

private val LightExtendedColors = AthleticExtendedColors(
    cardGradientStart = Color(0xFFFFFFFF),
    cardGradientEnd = Color(0xFFEDF3FA),
    accentGradientStart = ElectricGreenDark,
    accentGradientEnd = ElectricGreenDeep,
    success = ElectricGreenDark,
    warning = Color(0xFFD97706),
    info = Color(0xFF0284C7),
    borderSubtle = Color(0xFFD0DAE8)
)

val LocalAthleticColors = staticCompositionLocalOf { DarkExtendedColors }

private val DarkColorScheme = darkColorScheme(
    primary = ElectricGreen,
    onPrimary = Navy950,
    primaryContainer = ElectricGreenSoft,
    onPrimaryContainer = ElectricGreen,
    secondary = Navy700,
    onSecondary = IceWhite,
    secondaryContainer = Navy800,
    onSecondaryContainer = IceWhite,
    tertiary = StatusInfo,
    onTertiary = Navy950,
    background = Navy900,
    onBackground = IceWhite,
    surface = Navy850,
    onSurface = IceWhite,
    surfaceVariant = Navy800,
    onSurfaceVariant = SlateText,
    outline = Navy600,
    error = StatusError,
    onError = Navy950
)

private val LightColorScheme = lightColorScheme(
    primary = ElectricGreenDeep,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD2F9E4),
    onPrimaryContainer = Color(0xFF002110),
    secondary = Navy800,
    onSecondary = Color.White,
    secondaryContainer = LightSurfaceVariant,
    onSecondaryContainer = LightOnSurface,
    tertiary = Color(0xFF0284C7),
    onTertiary = Color.White,
    background = LightBackground,
    onBackground = LightOnSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    outline = Color(0xFFC0CCDD),
    error = Color(0xFFD32F2F),
    onError = Color.White
)

object AthleticTheme {
    val extendedColors: AthleticExtendedColors
        @Composable get() = LocalAthleticColors.current
}

@Composable
fun SportsCoachBoardTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    CompositionLocalProvider(LocalAthleticColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AthleticTypography,
            shapes = AthleticShapes,
            content = content
        )
    }
}
