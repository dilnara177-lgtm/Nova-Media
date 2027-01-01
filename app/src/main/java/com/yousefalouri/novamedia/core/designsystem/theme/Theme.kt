package com.yousefalouri.novamedia.core.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

enum class ThemeMode { DARK, LIGHT }

private val DarkScheme = darkColorScheme(
    primary = Color(0xFF8F99FF),
    onPrimary = Color(0xFF090B14),
    primaryContainer = Color(0xFF343A78),
    background = Color(0xFF090B14),
    surface = Color(0xFF111525),
    surfaceVariant = Color(0xFF1A2034),
    onSurface = Color(0xFFF2F4FF),
    onSurfaceVariant = Color(0xFFAEB5CF),
    outline = Color(0xFF343B55)
)

private val LightScheme = lightColorScheme(
    primary = Color(0xFF505DC7),
    background = Color(0xFFF7F8FF),
    surface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFFECEEFF),
    onSurface = Color(0xFF161928),
    onSurfaceVariant = Color(0xFF626780)
)

@Composable
fun NovaMediaTheme(themeMode: ThemeMode = ThemeMode.DARK, content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (themeMode == ThemeMode.DARK) DarkScheme else LightScheme,
        typography = Typography(),
        content = content
    )
}
