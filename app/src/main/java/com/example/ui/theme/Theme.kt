package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val FuturisticDarkBlueScheme = darkColorScheme(
    primary = ElectricCyan,
    onPrimary = DeepSpaceNavy,
    primaryContainer = CyberPanelElevated,
    onPrimaryContainer = ElectricCyan,
    secondary = PlasmaBlue,
    onSecondary = TextPrimary,
    secondaryContainer = CyberPanel,
    onSecondaryContainer = CyanGlowSoft,
    tertiary = NeonViolet,
    onTertiary = TextPrimary,
    tertiaryContainer = ColorTokens.VioletContainer,
    onTertiaryContainer = TextPrimary,
    background = DeepSpaceNavy,
    onBackground = TextPrimary,
    surface = CosmicSurface,
    onSurface = TextPrimary,
    surfaceVariant = CyberPanel,
    onSurfaceVariant = TextSecondary,
    outline = CyberBorder,
    outlineVariant = CyberPanelElevated,
    error = CoralAlert,
    onError = TextPrimary
)

private object ColorTokens {
    val VioletContainer = androidx.compose.ui.graphics.Color(0xFF1F164A)
}

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun JeeCommandTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = FuturisticDarkBlueScheme,
        typography = Typography,
        shapes = AppShapes,
        content = content
    )
}
