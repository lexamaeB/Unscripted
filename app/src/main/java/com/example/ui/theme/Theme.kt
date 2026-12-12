package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val UnscriptedDarkColorScheme = darkColorScheme(
    primary = GlitchCyan,
    onPrimary = ObsidianNight,
    primaryContainer = GlitchCyanDim,
    onPrimaryContainer = GlitchCyan,
    secondary = NarrativeAmber,
    onSecondary = ObsidianNight,
    secondaryContainer = NarrativeAmberDim,
    onSecondaryContainer = NarrativeAmber,
    tertiary = TruthMint,
    onTertiary = ObsidianNight,
    tertiaryContainer = TruthMintDim,
    onTertiaryContainer = TruthMint,
    error = SignalCrimson,
    onError = BoneInk,
    errorContainer = SignalCrimsonDim,
    onErrorContainer = SignalCrimson,
    background = ObsidianNight,
    onBackground = BoneInk,
    surface = MidnightSlate,
    onSurface = BoneInk,
    surfaceVariant = ElevatedPanel,
    onSurfaceVariant = SilverMuted,
    outline = GlassStroke,
    outlineVariant = DimSlate
)

val UnscriptedShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp)
)

@Composable
fun UnscriptedTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = UnscriptedDarkColorScheme,
        typography = UnscriptedTypography,
        shapes = UnscriptedShapes,
        content = content
    )
}
