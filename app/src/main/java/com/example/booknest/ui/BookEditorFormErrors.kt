package com.example.booknest.ui

data class BookEditorFormErrors(
    val titleError: String? = null,
    val authorError: String? = null,
    val readPagesError: String? = null,
    val totalPagesError: String? = null
) {
    val hasErrors: Boolean = titleError != null
            || authorError != null
            || readPagesError != null
            || totalPagesError != null
}
