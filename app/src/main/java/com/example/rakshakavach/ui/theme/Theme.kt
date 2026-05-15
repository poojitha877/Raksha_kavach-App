package com.example.rakshakavach.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = SafetyYellow,
    onPrimary = HazardBlack,
    primaryContainer = SafetyAmber,
    onPrimaryContainer = HazardBlack,
    secondary = HazardBlack,
    onSecondary = SafetyYellow,
    tertiary = RiskGreen,
    background = Concrete,
    onBackground = HazardBlack,
    surface = CardWhite,
    onSurface = HazardBlack,
    surfaceVariant = ColorTokens.SurfaceVariant,
    onSurfaceVariant = SteelGray,
    error = RiskRed
)

private val DarkColorScheme = darkColorScheme(
    primary = SafetyYellow,
    onPrimary = HazardBlack,
    primaryContainer = SafetyAmber,
    onPrimaryContainer = HazardBlack,
    secondary = SafetyYellow,
    onSecondary = HazardBlack,
    tertiary = RiskGreen,
    background = HazardBlack,
    onBackground = Concrete,
    surface = NightSurface,
    onSurface = Concrete,
    surfaceVariant = CoalGray,
    onSurfaceVariant = Concrete,
    error = RiskRed
)

private object ColorTokens {
    val SurfaceVariant = Color(0xFFE4E4DE)
}

@Suppress("DEPRECATION")
@Composable
fun RakshaKavachTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            window.navigationBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
