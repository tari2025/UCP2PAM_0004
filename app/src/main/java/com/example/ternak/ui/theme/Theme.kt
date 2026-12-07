
package com.example.ternak.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val TernakColorScheme = lightColorScheme(

    primary = Color(0xFF287A35),
    onPrimary = Color.White,

    primaryContainer = Color(0xFFE8F5E9),
    onPrimaryContainer = Color(0xFF145522),

    secondary = Color(0xFF536B57),
    onSecondary = Color.White,

    secondaryContainer = Color(0xFFDCEFE0),
    onSecondaryContainer = Color(0xFF145522),

    tertiary = Color(0xFF386667),

    background = Color(0xFFF7F9F6),
    onBackground = Color(0xFF19231C),

    surface = Color.White,
    onSurface = Color(0xFF19231C),

    surfaceVariant = Color(0xFFE8ECE7),
    onSurfaceVariant = Color(0xFF536B57),

    outline = Color(0xFFD0D7D0),

    error = Color(0xFFC62828),
    onError = Color.White
)

@Composable
fun TernakTheme(
    darkTheme: Boolean = false,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = TernakColorScheme,
        typography = Typography,
        content = content
    )
}
