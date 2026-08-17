package com.example.hackmatch.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val HackMatchColorScheme = lightColorScheme(
    primary = HMPurple,
    onPrimary = Color.White,
    primaryContainer = HMPurpleLight,
    onPrimaryContainer = HMPurpleDark,
    secondary = HMCyan,
    onSecondary = Color.White,
    secondaryContainer = HMCyanLight,
    onSecondaryContainer = HMCyanDark,
    tertiary = HMPink,
    onTertiary = Color.White,
    background = HMBackground,
    onBackground = HMOnSurface,
    surface = HMSurface,
    onSurface = HMOnSurface,
    surfaceVariant = HMSurfaceLight,
    onSurfaceVariant = HMOnSurfaceVariant,
    outline = HMOutline,
    error = HMRed,
    onError = Color.White,
)

@Composable
fun HackMatchTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = HackMatchColorScheme,
        typography = Typography,
        content = content
    )
}
