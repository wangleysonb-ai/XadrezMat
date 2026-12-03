package br.com.xadrezmat.core.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Palette = lightColorScheme(
    primary = Color(0xFF146B46),
    onPrimary = Color.White,
    secondary = Color(0xFF1E5AA8),
    tertiary = Color(0xFFD9A441),
    background = Color(0xFFF6F8F5),
    surface = Color.White
)

@Composable
fun XadrezMatTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Palette, content = content)
}
