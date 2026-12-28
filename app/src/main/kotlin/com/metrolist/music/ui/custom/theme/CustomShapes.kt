/**
 * MetroList Custom UI — Stage 2B
 * Custom shape tokens for the Modern Obsidian & Emerald design system.
 *
 * Reference: STAGE_2A_STITCH_DESIGN_SPEC.md §7.
 *
 * Shapes are provided both as individual constants (for direct use in Modifier.clip())
 * and as a Material 3 Shapes object (for MaterialTheme integration inside CustomTheme).
 */

package com.metrolist.music.ui.custom.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

// ---------------------------------------------------------------------------
// Individual shape constants
// ---------------------------------------------------------------------------

/** 0dp — full-width divider lines, bottom sheet backdrop edges. */
val CustomShapeNone = RoundedCornerShape(0.dp)

/** 12dp — album thumbnails in 48x48dp list rows. */
val CustomShapeSmall = RoundedCornerShape(12.dp)

/** 16dp — album cards in carousels, large player artwork. */
val CustomShapeMedium = RoundedCornerShape(16.dp)

/** 20dp — quick-access grid cards, dialogs, mini-player surface. */
val CustomShapeLarge = RoundedCornerShape(20.dp)

/** 24dp — top corners of draggable player sheet and queue drawer. */
val CustomShapeSheet = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)

/** Pill shape — filter chips, search bar, play/pause buttons, follow button. */
val CustomShapePill = RoundedCornerShape(percent = 50)

/** Full circle — artist avatars, circular play FAB. */
val CustomShapeCircle = CircleShape

// ---------------------------------------------------------------------------
// Material 3 Shapes integration for use inside CustomTheme
// ---------------------------------------------------------------------------

/**
 * Maps custom shape tokens to the Material 3 Shapes scale so that
 * Material 3 components (buttons, cards, dialogs) adopt our radius system
 * when rendered inside CustomTheme.
 */
val CustomShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = CustomShapeSmall,        // 12dp — thumbnails
    medium = CustomShapeMedium,      // 16dp — cards
    large = CustomShapeLarge,        // 20dp — dialogs, mini-player
    extraLarge = CustomShapePill,    // pill — chips, FABs
)
