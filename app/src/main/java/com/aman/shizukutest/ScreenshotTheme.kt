package com.aman.shizukutest

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun ScreenshotTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val light = lightColorScheme(
        primary = Color(0xFF315B91),
        onPrimary = Color.White,
        primaryContainer = Color(0xFFD8E7FF),
        onPrimaryContainer = Color(0xFF102F56),
        secondary = Color(0xFF526477),
        onSecondary = Color.White,
        secondaryContainer = Color(0xFFDCE5F1),
        onSecondaryContainer = Color(0xFF1B2B3C),
        background = Color(0xFFF4F6FA),
        onBackground = Color(0xFF171C24),
        surface = Color(0xFFFFFFFF),
        onSurface = Color(0xFF171C24),
        surfaceVariant = Color(0xFFE8EDF4),
        onSurfaceVariant = Color(0xFF465365),
        outline = Color(0xFF77869A),
        error = Color(0xFFBA1A1A)
    )
    val dark = darkColorScheme(
        primary = Color(0xFFB3CCF5),
        onPrimary = Color(0xFF17365D),
        primaryContainer = Color(0xFF294B75),
        onPrimaryContainer = Color(0xFFD9E7FF),
        secondary = Color(0xFFBEC9D9),
        onSecondary = Color(0xFF293544),
        secondaryContainer = Color(0xFF3A4859),
        onSecondaryContainer = Color(0xFFDCE5F1),
        background = Color(0xFF111821),
        onBackground = Color(0xFFE5EAF2),
        surface = Color(0xFF18222D),
        onSurface = Color(0xFFE5EAF2),
        surfaceVariant = Color(0xFF293645),
        onSurfaceVariant = Color(0xFFC1CAD7),
        outline = Color(0xFF637286),
        error = Color(0xFFFFB4AB)
    )
    MaterialTheme(
        colorScheme = if (darkTheme) dark else light,
        content = content
    )
}
