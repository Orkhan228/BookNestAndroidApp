package com.example.booknest.ui

data class BookEditorData(
    val title: String = "",
    val author: String = "",
    val coverUrl: String? = null,
    val format: BookFormat? = null,
    val status: ReadingStatus? = null,
    val readPages: Int? = null,
    val totalPages: Int? = null,
    val rating: Int? = null,
    val notes: String? = null
)

