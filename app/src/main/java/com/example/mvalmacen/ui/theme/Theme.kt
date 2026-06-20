package com.example.mvalmacen.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val HighVisibilityColorScheme = lightColorScheme(
    primary = OrangePrimary,
    onPrimary = Color.White,
    primaryContainer = OrangePrimary,
    onPrimaryContainer = Color.White,
    secondary = OrangeSecondary,
    onSecondary = Color.Black,
    tertiary = OrangeTertiary,
    onTertiary = Color.White,
    background = WhiteBackground,
    onBackground = BlackText,
    surface = WhiteBackground,
    onSurface = BlackText
)

@Composable
fun MVAlmacenTheme(
    darkTheme: Boolean = false, // Forzado a modo claro para visibilidad al sol
    dynamicColor: Boolean = false, // Desactivado para mantener consistencia de marca naranja
    content: @Composable () -> Unit
) {
    // Forzamos el esquema de alta visibilidad para almacén
    val colorScheme = HighVisibilityColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}