package com.aman.shizukutest

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun ScreenshotTheme(content: @Composable () -> Unit) {
    val dark = darkColorScheme(
        primary = Color(0xFFB8D0F5),
        onPrimary = Color(0xFF142A46),
        primaryContainer = Color(0xFF263A54),
        onPrimaryContainer = Color(0xFFE0EBFC),
        secondary = Color(0xFFB9C7D9),
        onSecondary = Color(0xFF1B2735),
        secondaryContainer = Color(0xFF253345),
        onSecondaryContainer = Color(0xFFDCE7F6),
        tertiary = Color(0xFF9ED7BC),
        onTertiary = Color(0xFF123526),
        tertiaryContainer = Color(0xFF204B38),
        onTertiaryContainer = Color(0xFFC5F0D8),
        background = Color(0xFF0B0F14),
        onBackground = Color(0xFFE6EBF2),
        surface = Color(0xFF141B24),
        onSurface = Color(0xFFE6EBF2),
        surfaceVariant = Color(0xFF202A36),
        onSurfaceVariant = Color(0xFFB7C2D1),
        outline = Color(0xFF465365),
        error = Color(0xFFFFB4AB),
        errorContainer = Color(0xFF5B2528),
        onErrorContainer = Color(0xFFFFDAD6)
    )
    MaterialTheme(colorScheme = dark, content = content)
}
