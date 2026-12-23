package com.example.booknest.ui

import androidx.compose.ui.graphics.Color

data class StatisticsStatusItem(
    val title: String,
    val count: Int,
    val color: Color
) {

    init {
        require(count >= 0) { "Count cannot be negative" }
    }
}