package com.example.mentalhealthapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Teal700,
    onPrimary = Color.White,
    secondary = Color(0xFF80659E),
    onSecondary = Color.White,
    background = WarmCanvas,
    surface = Color.White,
    onBackground = Ink,
    onSurface = Ink,
    surfaceVariant = Color(0xFFEAF0ED),
    onSurfaceVariant = MutedInk,
    error = Color(0xFFB54747)
)

private val DarkColors = darkColorScheme(
    primary = Teal200,
    onPrimary = Color(0xFF123D3A),
    secondary = Color(0xFFD1B7F1),
    background = Color(0xFF111C1D),
    surface = Color(0xFF1A292A),
    onBackground = Color(0xFFE7F0EC),
    onSurface = Color(0xFFE7F0EC),
    surfaceVariant = Color(0xFF293B3C),
    onSurfaceVariant = Color(0xFFB7C8C3)
)

@Composable
fun MentalHealthAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography,
        content = content
    )
}
