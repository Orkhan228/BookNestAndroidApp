package com.example.booknest.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Shape
import com.example.booknest.ui.StackedBarSegment

@Composable
fun BookNestStackedBar(
    segments: List<StackedBarSegment>,
    modifier: Modifier = Modifier,
    shape: Shape = CircleShape
) {

    Canvas(
        modifier = modifier.clip(shape)
    ) {

        var xOffset = 0F

        val barWidth = size.width
        val segmentsValCount = segments.sumOf { it.value }

        if (segmentsValCount == 0) return@Canvas

        segments.forEach { segment ->

            //Return@forEach завершает только текущий вызов лямбды, а не весь цикл. По смыслу это аналог continue в обычном цикле for.
            if (segment.value == 0) return@forEach

            val segmentWidth = (segment.value / segmentsValCount.toFloat()) * barWidth

            drawRect(
                color = segment.color,
                topLeft = Offset(x = xOffset, y = 0F),
                size = Size(width = segmentWidth, size.height)
            )

            xOffset += segmentWidth

        }

    }

}