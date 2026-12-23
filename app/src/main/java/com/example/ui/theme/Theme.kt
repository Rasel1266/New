package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val IslamicDarkColorScheme = darkColorScheme(
    primary = EmeraldBright,
    onPrimary = Color.Black,
    primaryContainer = EmeraldDark,
    onPrimaryContainer = EmeraldGlow,
    secondary = EmeraldLight,
    onSecondary = Color.Black,
    secondaryContainer = EmeraldDeepForest,
    onSecondaryContainer = TextSoftGreen,
    tertiary = IslamicGold,
    onTertiary = Color.Black,
    background = BlackBg,
    onBackground = TextWhite,
    surface = DarkSurface,
    onSurface = TextWhite,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = TextSoftGreen,
    outline = GlassBorder,
    error = StatusMissed,
    onError = Color.White
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = IslamicDarkColorScheme,
        typography = Typography,
        content = content
    )
}
