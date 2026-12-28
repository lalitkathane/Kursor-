package dev.arnv.bluke.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Blue70,
    onPrimary = Blue10,
    primaryContainer = Blue30,
    onPrimaryContainer = Blue90,
    secondary = Neutral80,
    onSecondary = Neutral20,
    secondaryContainer = Neutral25,
    onSecondaryContainer = Neutral90,
    tertiary = Blue80,
    onTertiary = Blue10,
    tertiaryContainer = Blue20,
    onTertiaryContainer = Blue90,
    error = ErrorLight,
    onError = Color(0xFF690005),
    errorContainer = ErrorContainerDark,
    onErrorContainer = OnErrorContainerDark,
    background = Neutral10,
    onBackground = Neutral90,
    surface = Neutral10,
    onSurface = Neutral90,
    surfaceVariant = Neutral20,
    onSurfaceVariant = Neutral80,
    outline = Color(0xFF8A929E),
    outlineVariant = Color(0xFF3A424E)
)

private val LightColorScheme = lightColorScheme(
    primary = Blue30,
    onPrimary = Color.White,
    primaryContainer = Blue90,
    onPrimaryContainer = Blue10,
    secondary = Color(0xFF545E6B),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD8E2F0),
    onSecondaryContainer = Color(0xFF111C28),
    tertiary = Blue40,
    onTertiary = Color.White,
    background = Color(0xFFF7F9FC),
    onBackground = Color(0xFF11151B),
    surface = Color(0xFFF7F9FC),
    onSurface = Color(0xFF11151B),
    surfaceVariant = Color(0xFFE2E8F0),
    onSurfaceVariant = Color(0xFF4A5361),
    outline = Color(0xFF737C89)
)

/** Lighten a saturated accent so it is readable as `primary` on dark surfaces. */
private fun lightenForDark(base: Color): Color =
    lerp(base, Color.White, 0.55f)

/** Darken a saturated accent so it is readable as `primary` on light surfaces. */
private fun darkenForLight(base: Color): Color =
    lerp(base, Color.Black, 0.15f)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val prefs = context.getSharedPreferences("app_prefs", android.content.Context.MODE_PRIVATE)

    val dynamicDefault = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
    var dynamicColor by remember { mutableStateOf(prefs.getBoolean("dynamic_color", dynamicDefault)) }
    var accentColorIndex by remember { mutableIntStateOf(prefs.getInt("accent_color_index", 0)) }
    var themeMode by remember { mutableIntStateOf(prefs.getInt("theme_mode", 0)) }
    var highContrastMode by remember { mutableStateOf(prefs.getBoolean("high_contrast_mode", false)) }
    var paletteStyle by remember { mutableStateOf(prefs.getString("palette_style", "Tonal Spot") ?: "Tonal Spot") }

    DisposableEffect(context) {
        val listener = android.content.SharedPreferences.OnSharedPreferenceChangeListener { p, key ->
            when (key) {
                "dynamic_color" -> dynamicColor = p.getBoolean("dynamic_color", dynamicDefault)
                "accent_color_index" -> accentColorIndex = p.getInt("accent_color_index", 0)
                "theme_mode" -> themeMode = p.getInt("theme_mode", 0)
                "high_contrast_mode" -> highContrastMode = p.getBoolean("high_contrast_mode", false)
                "palette_style" -> paletteStyle = p.getString("palette_style", "Tonal Spot") ?: "Tonal Spot"
            }
        }
        prefs.registerOnSharedPreferenceChangeListener(listener)
        onDispose { prefs.unregisterOnSharedPreferenceChangeListener(listener) }
    }

    val isMonochrome = paletteStyle == "Monochrome"
    val isVibrant = paletteStyle == "Vibrant"
    val rawAccent = if (isMonochrome) Color(0xFF6E6E6E)
                    else AccentColors.getOrElse(accentColorIndex) { AccentColors.first() }

    val useDarkTheme = when (themeMode) { 1 -> false; 2 -> true; else -> darkTheme }

    val scheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val base = if (useDarkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
            if (useDarkTheme && highContrastMode)
                base.copy(background = Color.Black, surface = Color.Black, surfaceVariant = Color(0xFF1C1C1E))
            else base
        }
        useDarkTheme -> {
            val p = lightenForDark(rawAccent)
            DarkColorScheme.copy(
                primary = p,
                onPrimary = Blue10,
                primaryContainer = rawAccent,                    // real color, not alpha
                onPrimaryContainer = Color.White,
                secondary = if (isVibrant) Blue80 else if (isMonochrome) Color.LightGray else DarkColorScheme.secondary,
                background = if (highContrastMode) Color.Black else DarkColorScheme.background,
                surface = if (highContrastMode) Color.Black else DarkColorScheme.surface,
                surfaceVariant = if (highContrastMode) Color(0xFF1C1C1E) else DarkColorScheme.surfaceVariant
            )
        }
        else -> {
            val p = darkenForLight(rawAccent)
            LightColorScheme.copy(
                primary = p,
                onPrimary = Color.White,
                primaryContainer = lerp(rawAccent, Color.White, 0.78f),
                onPrimaryContainer = Color(0xFF001B3D),
                secondary = if (isVibrant) Blue40 else if (isMonochrome) Color.DarkGray else LightColorScheme.secondary
            )
        }
    }

    MaterialTheme(colorScheme = scheme, typography = Typography, content = content)
}