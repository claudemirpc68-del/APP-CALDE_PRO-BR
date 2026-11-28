package com.caldepro.br.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = IndustrialOrange,
    onPrimary = Color.Black,
    secondary = WeldCyan,
    onSecondary = Color.Black,
    tertiary = IndustrialAmber,
    background = IndustrialBackground,
    surface = IndustrialSurface,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    surfaceVariant = IndustrialCard,
    onSurfaceVariant = TextSecondary,
    outline = IndustrialCardBorder
)

@Composable
fun CaldeProBRTheme(
    darkTheme: Boolean = true, // Padrão Industrial escuro com alto contraste
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}
