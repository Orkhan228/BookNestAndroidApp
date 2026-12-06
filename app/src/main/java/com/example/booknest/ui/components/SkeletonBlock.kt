package com.example.booknest.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

@Composable
fun SkeletonBlock(
    progress: State<Float>,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(5.dp)
) {

    val baseColor = MaterialTheme.colorScheme
        .onSurface.copy(alpha = 0.12f)

    val highlightColor = MaterialTheme.colorScheme
        .onSurface.copy(alpha = 0.04f)

    val colors = remember(baseColor, highlightColor) {
        listOf(baseColor, highlightColor, baseColor)
    }

    Box(
        modifier = modifier
            .clip(shape)
            .drawBehind {
                val gradientWidth = size.width * 0.6f
                val startX = -gradientWidth + (size.width + gradientWidth) * progress.value

                val brush = Brush.linearGradient(
                    colors = colors,
                    start = Offset(startX, 0f),
                    end = Offset(startX + gradientWidth, 0f)
                )

                drawRect(brush = brush)
            }
    )

}