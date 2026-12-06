package com.example.booknest.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.semantics

@Composable
fun BookNestLinearProgressIndicator(
    progress: () -> Float,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.primary,
    trackColor: Color = MaterialTheme.colorScheme.secondaryContainer,
) {

    Canvas(
        modifier = modifier.semantics {
            progressBarRangeInfo = ProgressBarRangeInfo(
                current = progress().coerceIn(0f, 1f),
                range = 0f..1f
            )
        }
    ) {
        val safeProgress = progress().coerceIn(0f, 1f)

        val cornerRadius = CornerRadius(
            x = size.height / 2,
            y = size.height / 2
        )

        drawRoundRect(
            color = trackColor,
            cornerRadius = cornerRadius
        )

        if (safeProgress > 0) {
            drawRoundRect(
                color = color,
                cornerRadius = cornerRadius,
                size = size.copy(width = size.width * safeProgress)
            )
        }
    }

}