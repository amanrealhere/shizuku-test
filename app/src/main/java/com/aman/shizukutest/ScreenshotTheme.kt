package com.aman.shizukutest

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ScreenshotColors = darkColorScheme(
    primary = Color(0xFFDADCE0), onPrimary = Color(0xFF202124),
    primaryContainer = Color(0xFF3C4043), onPrimaryContainer = Color(0xFFE8EAED),
    secondary = Color(0xFFC4C7C5), onSecondary = Color(0xFF202124),
    secondaryContainer = Color(0xFF3C4043), onSecondaryContainer = Color(0xFFE8EAED),
    tertiary = Color(0xFFBDC1C6), onTertiary = Color(0xFF202124),
    tertiaryContainer = Color(0xFF3C4043), onTertiaryContainer = Color(0xFFE8EAED),
    background = Color(0xFF202124), onBackground = Color(0xFFE8EAED),
    surface = Color(0xFF292A2D), onSurface = Color(0xFFE8EAED),
    surfaceVariant = Color(0xFF35363A), onSurfaceVariant = Color(0xFFBDC1C6),
    outline = Color(0xFF5F6368), error = Color(0xFFF28B82),
    errorContainer = Color(0xFF5F2C2A), onErrorContainer = Color(0xFFFCE8E6)
)

private val ScreenshotTypography = Typography(
    titleLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Medium, fontSize = 20.sp, lineHeight = 26.sp),
    titleMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Medium, fontSize = 16.sp, lineHeight = 22.sp),
    titleSmall = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Medium, fontSize = 14.sp, lineHeight = 20.sp),
    bodyLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Normal, fontSize = 16.sp, lineHeight = 24.sp),
    bodyMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Normal, fontSize = 14.sp, lineHeight = 20.sp),
    bodySmall = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Normal, fontSize = 13.sp, lineHeight = 18.sp),
    labelLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Medium, fontSize = 14.sp, lineHeight = 20.sp),
    labelMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Medium, fontSize = 12.sp, lineHeight = 16.sp),
    labelSmall = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Normal, fontSize = 12.sp, lineHeight = 16.sp)
)

private val ScreenshotShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp), small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(10.dp), large = RoundedCornerShape(12.dp),
    extraLarge = RoundedCornerShape(16.dp)
)

@Composable
fun ScreenshotTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = ScreenshotColors, typography = ScreenshotTypography, shapes = ScreenshotShapes, content = content)
}
