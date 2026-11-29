package com.example.booknest.ui

data class LibraryBookUiModel(
    val localId: Long,
    val remoteId: String?,
    val title: String,
    val author: String,
    val coverUrl: String?,
    val format: BookFormat,
    val readingStatus: ReadingStatus,
    val progressPercent: Int,
    val addedAt: Long
)