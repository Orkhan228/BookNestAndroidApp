package com.example.booknest.ui.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class BookNestStatusColors(
    val finished: Color,
    val reading: Color,
    val wantToRead: Color
)

internal val LightStatusColors = BookNestStatusColors(
    finished = Color(0xFF52633C),
    reading = Color(0xFF956641),
    wantToRead = Color(0xFFD9DACE)
)

internal val DarkStatusColors = BookNestStatusColors(
    finished = Color(0xFFB8CD98),
    reading = Color(0xFFE6B48C),
    wantToRead = Color(0xFF444D3C)
)

internal val LocalBookNestStatusColors =
    staticCompositionLocalOf<BookNestStatusColors> { error("BookNestStatusColors not provided") }