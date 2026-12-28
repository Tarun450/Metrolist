package com.metrolist.music.ui.custom.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.metrolist.music.R
import com.metrolist.music.ui.custom.theme.CustomColorBackground
import com.metrolist.music.ui.custom.theme.CustomColorPrimary
import com.metrolist.music.ui.custom.theme.CustomColorPrimaryPressed
import com.metrolist.music.ui.custom.theme.springClick

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun CustomPlayButton(
    isPlaying: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 56.dp,
    enabled: Boolean = true,
) {
    val containerColor = if (enabled) CustomColorPrimary else CustomColorPrimaryPressed
    val contentDescription = stringResource(if (isPlaying) R.string.pause else R.string.play)
    val spec = MaterialTheme.motionScheme.fastSpatialSpec<Float>()
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(size)
            .springClick(shape = CircleShape, enabled = enabled, onClick = onClick)
            .background(containerColor, CircleShape),
    ) {
        AnimatedContent(
            targetState = isPlaying,
            transitionSpec = {
                (fadeIn(spec) + scaleIn(spec)) togetherWith (fadeOut(spec) + scaleOut(spec))
            },
            label = "playPauseIcon",
        ) { playing ->
            Icon(
                painter = painterResource(if (playing) R.drawable.pause else R.drawable.play),
                contentDescription = contentDescription,
                tint = CustomColorBackground,
                modifier = Modifier.size((size.value * 0.44f).dp),
            )
        }
    }
}
