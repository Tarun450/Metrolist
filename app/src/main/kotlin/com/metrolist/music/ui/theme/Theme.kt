/**
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.metrolist.music.ui.theme

import android.graphics.Bitmap
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.SaverScope
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.palette.graphics.Palette
import com.materialkolor.PaletteStyle
import com.materialkolor.dynamiccolor.ColorSpec
import com.materialkolor.rememberDynamicColorScheme
import com.materialkolor.score.Score
import com.metrolist.music.ui.custom.theme.CustomColorBackground
import com.metrolist.music.ui.custom.theme.CustomColorDivider
import com.metrolist.music.ui.custom.theme.CustomColorError
import com.metrolist.music.ui.custom.theme.CustomColorPrimary
import com.metrolist.music.ui.custom.theme.CustomColorSecondary
import com.metrolist.music.ui.custom.theme.CustomColorSurface
import com.metrolist.music.ui.custom.theme.CustomColorSurfaceHigh
import com.metrolist.music.ui.custom.theme.CustomColorSurfaceHighest
import com.metrolist.music.ui.custom.theme.CustomColorSurfaceLowest
import com.metrolist.music.ui.custom.theme.CustomColorTertiary
import com.metrolist.music.ui.custom.theme.CustomColorTextPrimary
import com.metrolist.music.ui.custom.theme.CustomColorTextSecondary
import com.metrolist.music.ui.custom.theme.CustomShapes
import com.metrolist.music.ui.custom.theme.CustomTypography
import com.metrolist.music.ui.custom.theme.rememberAppMotionScheme

/** New default highlight (trial 3: black + lime). Picking any other seed in settings still overrides this. */
val DefaultThemeColor = CustomColorPrimary

private val LimeDarkColorScheme = ColorScheme(
    primary = CustomColorPrimary,
    onPrimary = Color(0xFF10160A),
    primaryContainer = Color(0xFF2E3D0E),
    onPrimaryContainer = Color(0xFFEAF7C3),
    inversePrimary = CustomColorPrimary,
    secondary = CustomColorSecondary,
    onSecondary = Color(0xFF0D1710),
    secondaryContainer = Color(0xFF223528),
    onSecondaryContainer = Color(0xFFDDF0DD),
    tertiary = CustomColorTertiary,
    onTertiary = Color(0xFF241703),
    tertiaryContainer = Color(0xFF3D2E05),
    onTertiaryContainer = Color(0xFFFFE9A8),
    background = CustomColorBackground,
    onBackground = CustomColorTextPrimary,
    surface = CustomColorSurfaceLowest,
    onSurface = CustomColorTextPrimary,
    surfaceVariant = CustomColorSurfaceHigh,
    onSurfaceVariant = CustomColorTextSecondary,
    surfaceTint = CustomColorPrimary,
    inverseSurface = CustomColorTextPrimary,
    inverseOnSurface = CustomColorBackground,
    error = CustomColorError,
    onError = Color(0xFF2A0B0B),
    errorContainer = Color(0xFF4A1512),
    onErrorContainer = Color(0xFFFFDAD4),
    outline = CustomColorDivider,
    outlineVariant = Color(0xFF1C2A23),
    scrim = Color(0xCC000000),
    surfaceBright = CustomColorSurfaceHighest,
    surfaceContainer = CustomColorSurface,
    surfaceContainerHigh = CustomColorSurfaceHigh,
    surfaceContainerHighest = CustomColorSurfaceHighest,
    surfaceContainerLow = Color(0xFF121A17),
    surfaceContainerLowest = CustomColorSurfaceLowest,
    surfaceDim = CustomColorBackground,
    primaryFixed = Color(0xFFDFF0A8),
    primaryFixedDim = CustomColorPrimary,
    onPrimaryFixed = Color(0xFF1E2E00),
    onPrimaryFixedVariant = Color(0xFF2E3D0E),
    secondaryFixed = Color(0xFFDDF0DD),
    secondaryFixedDim = CustomColorSecondary,
    onSecondaryFixed = Color(0xFF0D1710),
    onSecondaryFixedVariant = Color(0xFF223528),
    tertiaryFixed = Color(0xFFFFE9A8),
    tertiaryFixedDim = CustomColorTertiary,
    onTertiaryFixed = Color(0xFF241703),
    onTertiaryFixedVariant = Color(0xFF3D2E05),
)

// Bright lime is unreadable as text on white, so light mode uses a darker
// lime-green for primary; lime containers and filled custom buttons stay bright.
private val LimeLightColorScheme = ColorScheme(
    primary = Color(0xFF4F7A00),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDCEFA4),
    onPrimaryContainer = Color(0xFF2B3D00),
    inversePrimary = CustomColorPrimary,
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
    content: @Composable () -> Unit,
) {
    val baseColorScheme = if (themeColor == DefaultThemeColor) {
        if (darkTheme) LimeDarkColorScheme else LimeLightColorScheme
    } else {
        rememberDynamicColorScheme(
            seedColor = themeColor,
            isDark = darkTheme,
            specVersion = ColorSpec.SpecVersion.SPEC_2025,
            style = PaletteStyle.TonalSpot
        )
    }

    val colorScheme = remember(baseColorScheme, pureBlack, darkTheme) {
        if (darkTheme && pureBlack) {
            baseColorScheme.pureBlack(true)
        } else {
            baseColorScheme
        }
    }

    MaterialExpressiveTheme(
        colorScheme = colorScheme,
        typography = CustomTypography,
        shapes = CustomShapes,
        motionScheme = rememberAppMotionScheme(),
        content = content,
    )
}

fun Bitmap.extractThemeColor(): Color = Color(
    Palette.from(this)
        .maximumColorCount(8)
        .generate()
        .rankedColors(1, DefaultThemeColor.toArgb())
        .first()
)

internal fun Palette.rankedColors(
    desiredColorCount: Int,
    fallbackColor: Int,
): List<Int> = Score.score(
    swatches.associate { it.rgb to it.population },
    desiredColorCount,
    fallbackColor,
    true,
)

fun ColorScheme.pureBlack(apply: Boolean) =
    if (apply) copy(
        background = Color.Black,
        surface = Color.Black,
        surfaceDim = Color.Black,
        surfaceContainerLowest = Color.Black,
        surfaceContainerLow = Color.Black,
    ) else this

val ColorSaver = object : Saver<Color, Int> {
    override fun restore(value: Int): Color = Color(value)
    override fun SaverScope.save(value: Color): Int = value.toArgb()
}
