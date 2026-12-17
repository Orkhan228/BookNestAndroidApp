package com.example.booknest.ui

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.MutableState

class BookEditorFormState(
    val title: TextFieldState,
    val author: TextFieldState,
    val readPages: TextFieldState,
    val totalPages: TextFieldState,
    val notes: TextFieldState,
    val format: MutableState<BookFormat?>,
    val status: MutableState<ReadingStatus?>,
    val rating: MutableState<Int?>,
    val coverUrl: MutableState<String?>
)

fun BookEditorFormState.toBookEditorData(): BookEditorData {

    val title = this.title.text.trim().toString()
    val author = this.author.text.trim().toString()
    val coverUrl = this.coverUrl.value
    val format = this.format.value
    val status = this.status.value
    val readPages = this.readPages.text.toString().toIntOrNull()
    val totalPages = this.totalPages.text.toString().toIntOrNull()
    val rating = this.rating.value
    val notes = this.notes.text.toString().takeIf {
        it.isNotBlank()
    }

    return BookEditorData(
        title = title,
        author = author,
        coverUrl = coverUrl,
        format = format,
        status = status,
        readPages = readPages,
        totalPages = totalPages,
        rating = rating,
        notes = notes
    )
}
