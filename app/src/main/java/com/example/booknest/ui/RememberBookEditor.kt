package com.example.booknest.ui
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable

@Composable
fun rememberBookEditorFormState(
    initialData: BookEditorData
): BookEditorFormState {

    val titleState = rememberTextFieldState(initialData.title)
    val authorState = rememberTextFieldState(initialData.author)
    val readPagesState = rememberTextFieldState(initialData.readPages?.toString() ?: "")
    val totalPagesState = rememberTextFieldState(initialData.totalPages?.toString() ?: "")
    val notesState = rememberTextFieldState(initialData.notes.orEmpty())

    val formatState = rememberSaveable {
        mutableStateOf(initialData.format)
    }
    val statusState = rememberSaveable {
        mutableStateOf(initialData.status)
    }
    val ratingState = rememberSaveable {
        mutableStateOf(initialData.rating)
    }
    val coverUrlState = rememberSaveable {
        mutableStateOf(initialData.coverUrl)
    }

    return remember {
        BookEditorFormState(
            title = titleState,
            author = authorState,
            readPages = readPagesState,
            totalPages = totalPagesState,
            notes = notesState,
            format = formatState,
            status = statusState,
            rating = ratingState,
            coverUrl = coverUrlState
        )
    }
}
