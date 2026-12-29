/**
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.metrolist.android.ui.theme

import android.app.UiModeManager
import android.content.Context
import android.graphics.Bitmap
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.colorResource
import androidx.core.graphics.drawable.toDrawable
import androidx.core.view.WindowCompat
import com.metrolist.android.extensions.findActivity
import com.metrolist.android.utils.isAndroidTv
import com.metrolist.shared.settings.Settings
import com.metrolist.shared.ui.LocalIsTv
import com.metrolist.shared.ui.components.FocusOutlineProvider
import com.metrolist.shared.ui.haptics.MetrolistHapticsProvider
import com.metrolist.shared.ui.theme.DefaultThemeColor
import com.metrolist.shared.ui.theme.LocalPlayerDarkThemeColorScheme
import com.metrolist.shared.ui.theme.MetrolistShapes
import com.metrolist.shared.ui.theme.ThemeColorExtractor
import com.metrolist.shared.ui.theme.animateColorScheme
import com.metrolist.shared.ui.theme.orIfIllegible
import com.metrolist.shared.ui.theme.pureBlack
import com.metrolist.shared.ui.theme.rememberDynamicColorScheme
import com.metrolist.shared.ui.theme.shouldUseSystemDynamicColors
import com.metrolist.shared.ui.theme.themeColorScheme
import timber.log.Timber

// Default look: near-black surfaces with a lime highlight; light mode uses dark green text/lines.
private val LimeDarkColorScheme =
    darkColorScheme(
        primary = Color(0xFFB5E048),
        onPrimary = Color(0xFF10160A),
        primaryContainer = Color(0xFF2E3D0E),
        onPrimaryContainer = Color(0xFFEAF7C3),
        inversePrimary = Color(0xFFB5E048),
        secondary = Color(0xFF8FB996),
        onSecondary = Color(0xFF0D1710),
        secondaryContainer = Color(0xFF223528),
        onSecondaryContainer = Color(0xFFDDF0DD),
        tertiary = Color(0xFFF5C344),
        onTertiary = Color(0xFF241703),
        tertiaryContainer = Color(0xFF3D2E05),
        onTertiaryContainer = Color(0xFFFFE9A8),
        background = Color(0xFF0A0F0D),
        onBackground = Color(0xFFF4F8F0),
        surface = Color(0xFF0E1512),
        onSurface = Color(0xFFF4F8F0),
        surfaceVariant = Color(0xFF1A2622),
        onSurfaceVariant = Color(0xFF9FB3A8),
        surfaceTint = Color(0xFFB5E048),
        inverseSurface = Color(0xFFF4F8F0),
        inverseOnSurface = Color(0xFF0A0F0D),
        error = Color(0xFFF87171),
        onError = Color(0xFF2A0B0B),
        errorContainer = Color(0xFF4A1512),
        onErrorContainer = Color(0xFFFFDAD4),
        outline = Color(0xFF24352C),
        outlineVariant = Color(0xFF1C2A23),
        scrim = Color(0xCC000000),
        surfaceBright = Color(0xFF223129),
        surfaceContainer = Color(0xFF131C1A),
        surfaceContainerHigh = Color(0xFF1A2622),
        surfaceContainerHighest = Color(0xFF223129),
        surfaceContainerLow = Color(0xFF121A17),
        surfaceContainerLowest = Color(0xFF0E1512),
        surfaceDim = Color(0xFF0A0F0D),
        primaryFixed = Color(0xFFDFF0A8),
        primaryFixedDim = Color(0xFFB5E048),
        onPrimaryFixed = Color(0xFF1E2E00),
        onPrimaryFixedVariant = Color(0xFF2E3D0E),
        secondaryFixed = Color(0xFFDDF0DD),
        secondaryFixedDim = Color(0xFF8FB996),
        onSecondaryFixed = Color(0xFF0D1710),
        onSecondaryFixedVariant = Color(0xFF223528),
        tertiaryFixed = Color(0xFFFFE9A8),
        tertiaryFixedDim = Color(0xFFF5C344),
        onTertiaryFixed = Color(0xFF241703),
        onTertiaryFixedVariant = Color(0xFF3D2E05),
    )

private val LimeLightColorScheme =
    lightColorScheme(
        primary = Color(0xFF4F7A00),
        onPrimary = Color.White,
        primaryContainer = Color(0xFFDCEFA4),
        onPrimaryContainer = Color(0xFF2B3D00),
        inversePrimary = Color(0xFFB5E048),
        secondary = Color(0xFF456B4B),
        onSecondary = Color.White,
        secondaryContainer = Color(0xFFD8EAD8),
        onSecondaryContainer = Color(0xFF17301D),
        tertiary = Color(0xFF8A6300),
        onTertiary = Color.White,
        tertiaryContainer = Color(0xFFFCE7A8),
        onTertiaryContainer = Color(0xFF332400),
        background = Color(0xFFEEF2EC),
        onBackground = Color(0xFF162016),
        surface = Color(0xFFF6F8F2),
        onSurface = Color(0xFF162016),
        surfaceVariant = Color(0xFFE2EBDD),
        onSurfaceVariant = Color(0xFF4E6250),
        surfaceTint = Color(0xFF4F7A00),
        inverseSurface = Color(0xFF1E2A1D),
        inverseOnSurface = Color(0xFFF2F7EE),
        error = Color(0xFFB3261E),
        onError = Color.White,
        errorContainer = Color(0xFFF9DEDC),
        onErrorContainer = Color(0xFF410E0B),
        outline = Color(0xFFA9BFA6),
        outlineVariant = Color(0xFFD5E0D2),
        scrim = Color(0x66000000),
        surfaceBright = Color(0xFFFBFCF7),
        surfaceContainer = Color(0xFFEAF0E4),
        surfaceContainerHigh = Color(0xFFE0EAD9),
        surfaceContainerHighest = Color(0xFFD3E2CB),
        surfaceContainerLow = Color(0xFFF2F6EE),
        surfaceContainerLowest = Color(0xFFFCFDF9),
        surfaceDim = Color(0xFFE3EADF),
        primaryFixed = Color(0xFFDFF0A8),
        primaryFixedDim = Color(0xFFB5E048),
        onPrimaryFixed = Color(0xFF1E2E00),
        onPrimaryFixedVariant = Color(0xFF3E5608),
        secondaryFixed = Color(0xFFDDF0DD),
        secondaryFixedDim = Color(0xFF8FB996),
        onSecondaryFixed = Color(0xFF0D1710),
        onSecondaryFixedVariant = Color(0xFF223528),
        tertiaryFixed = Color(0xFFFFE9A8),
        tertiaryFixedDim = Color(0xFFF5C344),
        onTertiaryFixed = Color(0xFF241703),
        onTertiaryFixedVariant = Color(0xFF3D2E05),
    )

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun MetrolistTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    pureBlack: Boolean = false,
    themeColor: Color = DefaultThemeColor,
    themeColorFromArtwork: Boolean = false,
    dynamicColor: Boolean = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    SystemBarIconContrast(darkTheme)
    val isTv = remember(context) { context.isAndroidTv() }

    val baseColorScheme = rememberAppColorScheme(darkTheme, themeColor, themeColorFromArtwork, dynamicColor)
    val playerDarkColorScheme =
        if (darkTheme) baseColorScheme else rememberAppColorScheme(true, themeColor, themeColorFromArtwork, dynamicColor)

    val colorScheme =
        remember(baseColorScheme, pureBlack, darkTheme) {
            if (darkTheme && pureBlack) {
                baseColorScheme.pureBlack()
            } else {
                baseColorScheme
            }
        }

    val motionScheme = remember { MotionScheme.expressive() }
    val animatedColorScheme = animateColorScheme(colorScheme, motionScheme)
    val background = colorScheme.surface.toArgb()
    DisposableEffect(context, background) {
        context.findActivity()?.window?.setBackgroundDrawable(background.toDrawable())
        onDispose { }
    }

    CompositionLocalProvider(LocalPlayerDarkThemeColorScheme provides playerDarkColorScheme) {
        MaterialExpressiveTheme(
            colorScheme = animatedColorScheme,
            typography = getAppTypography(),
            shapes = MetrolistShapes,
            motionScheme = motionScheme,
        ) {
            CompositionLocalProvider(LocalIsTv provides isTv) {
                MetrolistHapticsProvider {
                    FocusOutlineProvider(enabled = isTv, content = content)
                }
            }
        }
    }
}

@Composable
private fun rememberAppColorScheme(
    darkTheme: Boolean,
    themeColor: Color,
    themeColorFromArtwork: Boolean,
    dynamicColor: Boolean,
): ColorScheme {
    val context = LocalContext.current
    val contrast = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) rememberSystemContrast(context) else 0f
    if (themeColor == DefaultThemeColor && !themeColorFromArtwork && !dynamicColor) {
        return if (darkTheme) LimeDarkColorScheme else LimeLightColorScheme
    }
    if (!dynamicColor || Build.VERSION.SDK_INT < Build.VERSION_CODES.S) {
        return rememberDynamicColorScheme(themeColor, darkTheme, themeColorFromArtwork, contrast)
    }
    val paletteStyle = Settings.shared.themePaletteStyle
    val configuration = LocalConfiguration.current
    val wallpaperSeed = colorResource(android.R.color.system_accent1_500)
    return remember(context, configuration, darkTheme, contrast, paletteStyle, wallpaperSeed) {
        val generated = { themeColorScheme(wallpaperSeed, darkTheme, paletteStyle, contrast.toDouble()) }
        if (shouldUseSystemDynamicColors(paletteStyle, wallpaperSeed)) {
            systemDynamicColorScheme(context, darkTheme).orIfIllegible(darkTheme) {
                Timber.w("System dynamic colors are illegible on %s; generating from the wallpaper seed", Build.MANUFACTURER)
                generated()
            }
        } else {
            generated()
        }
    }
}

/** Kept out of [MetrolistTheme], because opening the player or an artist changes these values and would recompose the whole app. */
@Composable
private fun SystemBarIconContrast(darkTheme: Boolean) {
    val context = LocalContext.current
    val view = LocalView.current
    val lightStatusBars = SystemBarAppearance.playerLightStatusBars ?: (!darkTheme && SystemBarAppearance.imageOwners == 0)
    SideEffect {
        context.findActivity()?.window?.let { window ->
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = lightStatusBars
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
@Composable
private fun rememberSystemContrast(context: Context): Float {
    val modeManager = remember(context) { context.getSystemService(UiModeManager::class.java) }
    var contrast by remember(modeManager) { mutableFloatStateOf(modeManager.contrast) }
    DisposableEffect(modeManager) {
        val listener = UiModeManager.ContrastChangeListener { contrast = it }
        modeManager.addContrastChangeListener(context.mainExecutor, listener)
        contrast = modeManager.contrast
        onDispose { modeManager.removeContrastChangeListener(listener) }
    }
    return contrast
}

fun Bitmap.extractThemeColor(): Color = ThemeColorExtractor().extractSeedColor(this)

internal object SystemBarAppearance {
    var imageOwners by mutableIntStateOf(0)
    var playerLightStatusBars by mutableStateOf<Boolean?>(null)
}
