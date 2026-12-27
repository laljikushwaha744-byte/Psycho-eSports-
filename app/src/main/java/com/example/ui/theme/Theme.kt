package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val PsychoDarkColorScheme = darkColorScheme(
    primary = PureWhite,
    onPrimary = ObsidianBlack,
    primaryContainer = CardElevated,
    onPrimaryContainer = PureWhite,
    secondary = SoftWhite,
    onSecondary = ObsidianBlack,
    secondaryContainer = CardDark,
    onSecondaryContainer = SoftWhite,
    tertiary = ZincMuted,
    onTertiary = ObsidianBlack,
    background = ObsidianBlack,
    onBackground = PureWhite,
    surface = SurfaceDark,
    onSurface = PureWhite,
    surfaceVariant = CardDark,
    onSurfaceVariant = ZincMuted,
    surfaceContainerLowest = ObsidianBlack,
    surfaceContainerLow = SurfaceDark,
    surfaceContainer = CardDark,
    surfaceContainerHigh = CardElevated,
    surfaceContainerHighest = Borderline,
    outline = Borderline,
    outlineVariant = ZincTrack,
    error = AlertRed,
    onError = PureWhite
)

private val PsychoShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

@Composable
fun PsychoEsportsTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = PsychoDarkColorScheme,
        typography = PsychoTypography,
        shapes = PsychoShapes,
        content = content
    )
}
