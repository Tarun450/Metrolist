/**
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.metrolist.music.ui.custom.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.metrolist.music.R

// Poppins (SIL OFL, google/fonts) bundled in res/font. One family everywhere;
// sizes/weights below stay close to the Material 3 scale.
val PoppinsFamily = FontFamily(
    Font(R.font.poppins_regular, FontWeight.Normal),
    Font(R.font.poppins_medium, FontWeight.Medium),
    Font(R.font.poppins_semibold, FontWeight.SemiBold),
    Font(R.font.poppins_bold, FontWeight.Bold),
)

private fun poppins(
    weight: FontWeight,
    size: Float,
    line: Float,
    spacing: TextUnit = 0.sp,
) = TextStyle(
    fontFamily = PoppinsFamily,
    fontWeight = weight,
    fontSize = size.sp,
    lineHeight = line.sp,
    letterSpacing = spacing,
)

val CustomTypography = Typography().copy(
    displayLarge = poppins(FontWeight.Bold, 32f, 40f, (-0.03).sp),
    displayMedium = poppins(FontWeight.Bold, 28f, 36f, (-0.02).sp),
    displaySmall = poppins(FontWeight.SemiBold, 24f, 32f),
    headlineLarge = poppins(FontWeight.Bold, 28f, 36f, (-0.02).sp),
    headlineMedium = poppins(FontWeight.Bold, 24f, 32f, (-0.02).sp),
    headlineSmall = poppins(FontWeight.SemiBold, 20f, 28f),
    titleLarge = poppins(FontWeight.SemiBold, 20f, 28f, (-0.01).sp),
    titleMedium = poppins(FontWeight.SemiBold, 16f, 22f),
    titleSmall = poppins(FontWeight.Medium, 14f, 20f),
    bodyLarge = poppins(FontWeight.SemiBold, 15f, 20f),
    bodyMedium = poppins(FontWeight.Normal, 13f, 18f),
    bodySmall = poppins(FontWeight.Normal, 11f, 14f, 0.04.sp),
    labelLarge = poppins(FontWeight.Medium, 14f, 20f, 0.01.sp),
    labelMedium = poppins(FontWeight.Medium, 12f, 16f, 0.02.sp),
    labelSmall = poppins(FontWeight.Normal, 11f, 16f, 0.04.sp),
    displayLargeEmphasized = poppins(FontWeight.Bold, 32f, 40f, (-0.03).sp),
    displayMediumEmphasized = poppins(FontWeight.Bold, 28f, 36f, (-0.02).sp),
    displaySmallEmphasized = poppins(FontWeight.Bold, 24f, 32f),
    headlineLargeEmphasized = poppins(FontWeight.Bold, 28f, 36f, (-0.02).sp),
    headlineMediumEmphasized = poppins(FontWeight.Bold, 24f, 32f, (-0.02).sp),
    headlineSmallEmphasized = poppins(FontWeight.Bold, 20f, 28f),
    titleLargeEmphasized = poppins(FontWeight.Bold, 20f, 28f, (-0.01).sp),
    titleMediumEmphasized = poppins(FontWeight.SemiBold, 16f, 22f),
    titleSmallEmphasized = poppins(FontWeight.Medium, 14f, 20f),
    bodyLargeEmphasized = poppins(FontWeight.Bold, 15f, 20f),
    bodyMediumEmphasized = poppins(FontWeight.Medium, 13f, 18f),
    bodySmallEmphasized = poppins(FontWeight.Medium, 11f, 14f, 0.04.sp),
    labelLargeEmphasized = poppins(FontWeight.SemiBold, 14f, 20f, 0.01.sp),
    labelMediumEmphasized = poppins(FontWeight.SemiBold, 12f, 16f, 0.02.sp),
    labelSmallEmphasized = poppins(FontWeight.Medium, 11f, 16f, 0.04.sp),
)
