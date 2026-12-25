package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val AcademyLightColorScheme = lightColorScheme(
    primary = AcademyBlue,
    onPrimary = Color.White,
    primaryContainer = AcademyBlueContainer,
    onPrimaryContainer = AcademyOnBlueContainer,
    secondary = AcademyPurple,
    onSecondary = Color.White,
    secondaryContainer = AcademyPurpleContainer,
    onSecondaryContainer = AcademyOnPurpleContainer,
    tertiary = AcademyTurquoise,
    onTertiary = Color.White,
    tertiaryContainer = AcademyTurquoiseContainer,
    onTertiaryContainer = AcademyOnTurquoiseContainer,
    background = AcademyBackground,
    onBackground = AcademyTextPrimary,
    surface = AcademySurface,
    onSurface = AcademyTextPrimary,
    surfaceVariant = AcademySurfaceVariant,
    onSurfaceVariant = AcademyTextSecondary,
    outline = AcademyOutline,
    error = ErrorCoral,
    onError = Color.White,
    errorContainer = ErrorCoralContainer,
    onErrorContainer = Color(0xFF7F1D1D)
)

val AcademyShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun SamProAcademyTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AcademyLightColorScheme,
        typography = AcademyTypography,
        shapes = AcademyShapes,
        content = content
    )
}
