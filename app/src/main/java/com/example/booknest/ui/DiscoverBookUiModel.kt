package com.example.booknest.ui

data class DiscoverBookUiModel(
    val remoteId: String,
    val title: String,
    val author: String,
    val coverUrl: String?,
    val firstPublishYear: Int?,
    val isInLibrary: Boolean
)