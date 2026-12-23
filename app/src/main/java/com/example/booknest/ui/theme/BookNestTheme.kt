package com.example.booknest.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable

object BookNestTheme {

    val statusColors: BookNestStatusColors
        @Composable
        @ReadOnlyComposable
        get() = LocalBookNestStatusColors.current
}