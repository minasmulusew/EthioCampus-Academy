package com.ethiocampus.academy.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val DarkNavyBg = Color(0xFF0F172A)
val CardSurface = Color(0xFF1E293B)
val GoldAccent = Color(0xFFD4AF37)
val TealAccent = Color(0xFF14B8A6)
val TextPrimary = Color(0xFFF8FAFC)
val TextSecondary = Color(0xFF94A3B8)

private val DarkColors = darkColorScheme(
    primary = GoldAccent,
    secondary = TealAccent,
    background = DarkNavyBg,
    surface = CardSurface,
    onPrimary = Color.Black,
    onBackground = TextPrimary,
    onSurface = TextPrimary
)

@Composable
fun EthioCampusTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColors,
        content = content
    )
}
