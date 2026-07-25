package com.yogiario.ngekorapps.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

enum class ThemeMode {
    AUTO, DARK, LIGHT
}

private val DarkColorScheme = darkColorScheme(
    primary = DeepNavy,
    secondary = RoyalBlue,
    tertiary = SoftCyan,
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.Black
)

private val LightColorScheme = lightColorScheme(
    primary = RoyalBlue,
    secondary = SoftCyan,
    tertiary = MistyMint,
    background = Color(0xFFF8F9FA),
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onTertiary = Color.Black
)

@Composable
fun NgekorAppsTheme(
    themeMode: ThemeMode = ThemeMode.AUTO,
    dynamicColor: Boolean = false, // Nonaktifkan dynamic color bawaan Android 12 agar palet kita yang muncul
    content: @Composable () -> Unit
) {
    val isSystemDark = isSystemInDarkTheme()
    
    // Auto Mode: Pick a random color from palette as primary
    val randomPrimaryColor = remember { NgekorColors.random() }
    
    val colorScheme = when (themeMode) {
        ThemeMode.DARK -> DarkColorScheme
        ThemeMode.LIGHT -> LightColorScheme
        ThemeMode.AUTO -> {
            if (isSystemDark) {
                DarkColorScheme.copy(primary = randomPrimaryColor)
            } else {
                LightColorScheme.copy(primary = randomPrimaryColor)
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}