package com.example.crikrida.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val TechColorScheme = darkColorScheme(
    primary = Cyan,
    onPrimary = Ink,
    primaryContainer = Color(0xFF0E3A4A),
    onPrimaryContainer = Color(0xFFBDF3FF),
    secondary = Violet,
    onSecondary = Color.White,
    tertiary = Magenta,
    onTertiary = Color.White,
    background = Navy,
    onBackground = TextPrimary,
    surface = Panel,
    onSurface = TextPrimary,
    surfaceVariant = PanelHigh,
    onSurfaceVariant = TextMuted,
    outline = Outline,
    error = Rose,
    onError = Ink
)

@Composable
fun CriKriDaTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = TechColorScheme,
        typography = Typography,
        content = content
    )
}
