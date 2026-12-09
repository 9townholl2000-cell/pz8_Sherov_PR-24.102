package com.sherov.pz8.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = TealLight,
    secondary = SlateLight,
    tertiary = AmberLight,
    background = BackgroundLight,
    surface = SurfaceLight,
    surfaceVariant = SurfaceLight
)

private val DarkColors = darkColorScheme(
    primary = TealDark,
    secondary = SlateDark,
    tertiary = AmberDark,
    background = BackgroundDark,
    surface = SurfaceDark,
    surfaceVariant = SurfaceDark
)

/** Тема приложения: светлая или тёмная выбирается по настройке телефона. */
@Composable
fun Pz8Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography,
        content = content
    )
}
