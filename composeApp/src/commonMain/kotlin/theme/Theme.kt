package theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = DarkGreen400,
    onPrimary = Color.White,
    primaryContainer = DarkGreen100,
    onPrimaryContainer = Color.White,

    secondary = DarkGreen300,
    onSecondary = Color.White,
    secondaryContainer = LightGreen300,
    onSecondaryContainer = DarkGreen400,

    background = LightGreen200,
    onBackground = DarkGreen400,

    surface = LightGreen100,
    onSurface = DarkGreen400,
    surfaceVariant = LightGreen25,
    onSurfaceVariant = DarkGreen300,

    error = Color(0xFFB3261E),
    onError = Color.White,

    outline = DarkGreen300,
    inversePrimary = LightGreen200
)

private val DarkColorScheme = darkColorScheme(
    primary = LightGreen200,
    onPrimary = Color.Black,
    onPrimaryContainer = DarkGreen200,
    inversePrimary = LightGreen300,
    secondary = LightGreen300,
    onSecondary = DarkGreen100,
    surface = DarkGreen200,
    onSurface = LightGreen25,
    surfaceVariant = DarkGreen100,
    onSurfaceVariant = LightGreen200,
    background = DarkGreen300,
    onBackground = LightGreen50
)

object AtypicalTheme {
    val colorScheme: ColorScheme
        @Composable get() = LightColorScheme
}

@Composable
fun AtypicalTrackerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = AtypicalTheme.colorScheme,
        typography = Typography,
        content = content
    )
}
