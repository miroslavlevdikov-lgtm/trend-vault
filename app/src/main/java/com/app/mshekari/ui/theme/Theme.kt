package com.app.mshekari.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val ColorScheme =
        lightColorScheme(
                primary = PrimaryGreen,
                secondary = LightGreen,
                background = DarkBackground,
                surface = DarkSurface,
                onPrimary = Color.White,
                onSecondary = Color.Black,
                onBackground = TextPrimary,
                onSurface = TextPrimary,
                error = ErrorRed
        )

@Composable
fun MSHEKARITheme(
        darkTheme: Boolean = false,
        dynamicColor: Boolean = false,
        content: @Composable () -> Unit
) {
    val colorScheme = ColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
        }
    }

    MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
