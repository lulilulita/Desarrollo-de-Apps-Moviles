package com.example.desarrolloappmoviles.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val CuidAppColors = lightColorScheme(
    primary = Color(0xFF6F56A5),          // Morado actual
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFEAE3F5),
    onPrimaryContainer = Color(0xFF302244),

    secondary = Color(0xFF71856A),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE8EFE4),
    onSecondaryContainer = Color(0xFF273323),

    tertiary = Color(0xFFB28F4E),
    onTertiary = Color(0xFF2E2616),
    tertiaryContainer = Color(0xFFF2E9D5),
    onTertiaryContainer = Color(0xFF332A18),

    background = Color(0xFFF8F6FA),       // Fondo lavanda muy claro
    onBackground = Color(0xFF28242D),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF28242D),
    surfaceVariant = Color(0xFFF0ECF4),
    onSurfaceVariant = Color(0xFF5D5864),
    error = Color(0xFFB3261E)
)

@Composable
fun CuidAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CuidAppColors,
        content = content
    )
}