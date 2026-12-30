package com.moneymanager.app.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColors = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = Color.White,
    primaryContainer = EmeraldSoftBg,
    onPrimaryContainer = Color(0xFF065F46),
    secondary = NavyPrimary,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE6EDF5),
    onSecondaryContainer = NavyPrimary,
    background = SlateBackground,
    onBackground = NavyPrimary,
    surface = Color.White,
    onSurface = NavyPrimary,
    surfaceVariant = Color(0xFFF1F5F9),
    onSurfaceVariant = SlateMuted,
    outline = SlateBorder,
    error = ExpenseRed,
    onError = Color.White,
    errorContainer = ExpenseRedSoft,
    onErrorContainer = Color(0xFF991B1B)
)

private val DarkColors = darkColorScheme(
    primary = EmeraldLight,
    onPrimary = NavyDarkCanvas,
    primaryContainer = EmeraldDarkBg,
    onPrimaryContainer = Color(0xFFA7F3D0),
    secondary = NavySecondary,
    onSecondary = Color.White,
    secondaryContainer = NavyDarkSurfaceAlt,
    onSecondaryContainer = Color(0xFFE2E8F0),
    background = NavyDarkCanvas,
    onBackground = Color(0xFFF1F5F9),
    surface = NavyDarkSurface,
    onSurface = Color(0xFFF1F5F9),
    surfaceVariant = NavyDarkSurfaceAlt,
    onSurfaceVariant = SlateDarkMuted,
    outline = SlateDarkBorder,
    error = Color(0xFFF87171),
    onError = NavyDarkCanvas,
    errorContainer = ExpenseRedDarkSoft,
    onErrorContainer = Color(0xFFFECACA)
)

@Composable
fun MoneyManagerTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            window.statusBarColor = Color.Transparent.toArgb()
            window.navigationBarColor = colorScheme.surface.toArgb()
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}
