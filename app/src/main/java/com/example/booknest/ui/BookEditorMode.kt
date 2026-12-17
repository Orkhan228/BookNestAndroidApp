package com.example.booknest.ui

sealed interface BookEditorMode {

    data object Create : BookEditorMode

    data class Import(
        val remoteId: String,
        val bookInitialData: BookEditorData
    ) : BookEditorMode

    data class Edit(
        val localId: Long,
        val bookInitialData: BookEditorData
    ) : BookEditorMode

}

fun BookEditorMode.toInitialData(): BookEditorData =
    when (this) {
        is BookEditorMode.Create -> BookEditorData(
            status = ReadingStatus.WantToRead
        )

        is BookEditorMode.Import -> bookInitialData.copy(
            status = ReadingStatus.WantToRead
        )

        is BookEditorMode.Edit -> bookInitialData
    }

