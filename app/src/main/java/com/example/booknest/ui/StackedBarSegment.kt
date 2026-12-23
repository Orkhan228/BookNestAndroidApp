package com.example.booknest.ui

import androidx.compose.ui.graphics.Color

data class StackedBarSegment(
    val value: Int,
    val color: Color
) {

    init {
        require(value >= 0) {
            "Segment value cannot be negative"
        }
    }

}