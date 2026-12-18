package com.example.mononoir

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val MonoScheme = darkColorScheme(
    primary = Color.White, onPrimary = Color.Black,
    background = Color.Black, onBackground = Color.White,
    surface = Color(0xFF000000), onSurface = Color.White,
    surfaceVariant = Color(0xFF171717), onSurfaceVariant = Color(0xFFE4E4E4),
    outline = Color(0xFF777777)
)

@Composable
fun MonoNoirTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = MonoScheme, content = content)
}
