package com.techquantum.masjidkhata.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryGreen,
    secondary = AccentGold,
    background = BgCream,
    surface = BgWhite,
    onPrimary = BgWhite,
    onSecondary = BgWhite,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    error = DangerRed
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryGreen,
    secondary = AccentGold,
    background = BgCream,
    surface = BgWhite,
    onPrimary = BgWhite,
    onSecondary = BgWhite,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    error = DangerRed,
    errorContainer = DangerLight,
    surfaceVariant = SurfaceGray,
    onSurfaceVariant = TextSecondary,
    outline = TextHint,
)

@Composable
fun MasjidKhataTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Enforce our custom colors for design system consistency
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}