package com.example.booknest.ui

data class BookInfoUiModel(
    val title: String,
    val author: String,
    val coverUrl: String? = null,
    val description: String? = null,
    val firstPublishYear: Int? = null,
    val totalPages: Int? = null
)