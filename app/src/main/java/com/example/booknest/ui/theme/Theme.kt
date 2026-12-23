package com.example.booknest.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = BookNestBackground,
    secondary = BookNestBackground,
    tertiary = BookNestBackground,
    surfaceContainer = BookNestSurfaceContainer
)

private val LightColorScheme = lightColorScheme(
    primary = BookNestPrimary,
    onPrimary = BookNestOnPrimary,
    primaryContainer = BookNestPrimaryContainer,
    onPrimaryContainer = BookNestPrimary,

    surfaceContainer = BookNestSurfaceContainer,
    onSurfaceVariant = BookNestTextSecondary,

    background = BookNestBackground,
    onBackground = BookNestTextPrimary,

    surface = BookNestBackground,
    onSurface = BookNestTextPrimary,

    secondaryContainer = BookNestSecondaryContainer,

    tertiary = BookNestRatingStar
    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun BookNestTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val statusColors = if (darkTheme) {
        DarkStatusColors
    } else {
        LightStatusColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography
    ) {
        CompositionLocalProvider(
            value = LocalBookNestStatusColors provides statusColors,
            content = content
        )
    }
}