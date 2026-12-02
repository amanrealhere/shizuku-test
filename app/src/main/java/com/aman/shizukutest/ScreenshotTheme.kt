package com.aman.shizukutest

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun ScreenshotTheme(content: @Composable () -> Unit) {
    val dark = darkColorScheme(
        primary = Color(0xFFC7D2E0),
        onPrimary = Color(0xFF252B33),
        primaryContainer = Color(0xFF414A55),
        onPrimaryContainer = Color(0xFFE8EDF3),
        secondary = Color(0xFFC8C8C8),
        onSecondary = Color(0xFF292929),
        secondaryContainer = Color(0xFF3A3A3A),
        onSecondaryContainer = Color(0xFFE6E6E6),
        tertiary = Color(0xFFB8C9BC),
        onTertiary = Color(0xFF253128),
        tertiaryContainer = Color(0xFF39463D),
        onTertiaryContainer = Color(0xFFE0E9E2),
        background = Color(0xFF1B1B1B),
        onBackground = Color(0xFFF0F0F0),
        surface = Color(0xFF252525),
        onSurface = Color(0xFFECECEC),
        surfaceVariant = Color(0xFF333333),
        onSurfaceVariant = Color(0xFFBDBDBD),
        outline = Color(0xFF555555),
        error = Color(0xFFFFB4AB),
        errorContainer = Color(0xFF542D2A),
        onErrorContainer = Color(0xFFFFDAD6)
    )
    MaterialTheme(colorScheme = dark, content = content)
}
