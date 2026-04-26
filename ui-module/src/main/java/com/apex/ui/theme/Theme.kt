package com.apex.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = ApexAccent,
    secondary = ApexTextSecondary,
    tertiary = ApexAccent,
    background = ApexBlack,
    surface = ApexDarkGray,
    onPrimary = ApexBlack,
    onSecondary = ApexTextPrimary,
    onTertiary = ApexBlack,
    onBackground = ApexTextPrimary,
    onSurface = ApexTextPrimary,
    surfaceVariant = ApexSurface,
    onSurfaceVariant = ApexTextPrimary,
    error = ApexError,
    onError = Color.White
)

@Composable
fun ApexTheme(
    darkTheme: Boolean = true, // Always dark by default (Dark Loft style)
    content: @Composable () -> Unit
) {
    val colorScheme = DarkColorScheme
    val view = LocalView.current
    
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = ApexBlack.toArgb()
            window.navigationBarColor = ApexBlack.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
            WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
