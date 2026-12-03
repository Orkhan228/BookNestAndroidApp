package com.example.booknest.ui

import androidx.annotation.DrawableRes

data class ButtonUiModel(
    val text: String,
    @param:DrawableRes val iconRes: Int? = null,
    val clickHandler: () -> Unit,
)