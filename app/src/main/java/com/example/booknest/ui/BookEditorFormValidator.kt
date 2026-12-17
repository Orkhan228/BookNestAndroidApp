package com.example.booknest.ui

fun BookEditorFormState.validate(): BookEditorFormErrors =
    validateBookEditorForm(
        title = title.text.toString(),
        author = author.text.toString(),
        readPages = readPages.text.toString(),
        totalPages = totalPages.text.toString()
    )


fun validateBookEditorForm(
    title: String,
    author: String,
    readPages: String,
    totalPages: String
): BookEditorFormErrors {

    val readPagesNumber = readPages.toIntOrNull()
    val totalPagesNumber = totalPages.toIntOrNull()

    val titleError: String? = if (title.isBlank()) {
        "Title cannot be empty"
    } else {
        null
    }

    val authorError: String? = if (author.isBlank()) {
        "Author is required"
    } else {
        null
    }

    var readPagesError: String? = when {
        readPages.isEmpty() -> null
        readPagesNumber == null -> "Enter a valid number"
        readPagesNumber < 0 -> "Cannot be negative"
        else -> null
    }

    val totalPagesError: String? = when {
        totalPages.isEmpty() -> null
        totalPagesNumber == null -> "Enter a valid number"
        totalPagesNumber <= 0 -> "Must be greater than zero"
        else -> null
    }

    if (
        readPagesNumber != null &&
        totalPagesNumber != null &&
        readPagesError == null &&
        totalPagesError == null
    ) {
        if (readPagesNumber > totalPagesNumber) {
            readPagesError = "Cannot exceed total pages"
        }
    }


    return BookEditorFormErrors(
        titleError = titleError,
        authorError = authorError,
        readPagesError = readPagesError,
        totalPagesError = totalPagesError
    )
}