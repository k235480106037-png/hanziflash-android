package com.k235480106037.hanziflash.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val CinnabarRed = Color(0xFFB91C1C)
val CinnabarDark = Color(0xFF991B1B)
val CinnabarSoft = Color(0xFFFEE2E2)
val CreamBackground = Color(0xFFFFFBF5)
val CardWhite = Color(0xFFFFFFFF)
val SoftBorder = Color(0xFFE7E0D8)
val TextPrimary = Color(0xFF1F1A17)
val TextMuted = Color(0xFF6B625C)
val LearnedGreen = Color(0xFF15803D)
val LearnedGreenSoft = Color(0xFFDCFCE7)
val ReviewAmber = Color(0xFFB45309)
val ReviewAmberSoft = Color(0xFFFEF3C7)
val ErrorRed = Color(0xFFDC2626)
val ErrorRedSoft = Color(0xFFFEE2E2)

private val HanziFlashColorScheme = lightColorScheme(
    primary = CinnabarRed,
    onPrimary = CardWhite,
    primaryContainer = CinnabarSoft,
    onPrimaryContainer = CinnabarDark,
    secondary = ReviewAmber,
    onSecondary = CardWhite,
    secondaryContainer = ReviewAmberSoft,
    onSecondaryContainer = TextPrimary,
    background = CreamBackground,
    onBackground = TextPrimary,
    surface = CardWhite,
    onSurface = TextPrimary,
    surfaceVariant = Color(0xFFF5EFE6),
    onSurfaceVariant = TextMuted,
    outline = SoftBorder,
    error = ErrorRed,
    onError = CardWhite
)

private val HanziFlashShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp)
)

private val HanziFlashTypography = Typography(
    headlineMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        color = TextPrimary
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        color = TextPrimary
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        color = TextPrimary
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        color = TextPrimary
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        color = TextMuted
    )
)

@Composable
fun HanziFlashTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = HanziFlashColorScheme,
        shapes = HanziFlashShapes,
        typography = HanziFlashTypography,
        content = content
    )
}