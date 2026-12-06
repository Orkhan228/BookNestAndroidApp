package com.example.booknest.ui

interface BookDetailsUiModel {

    val bookInfo: BookInfoUiModel

    data class NotInLibrary(
        override val bookInfo: BookInfoUiModel,
        val remoteId: String
    ) : BookDetailsUiModel

    data class InLibrary(
        override val bookInfo: BookInfoUiModel,
        val localId: Long,
        val remoteId: String?,
        val readingInfo: BookReadingInfoUiModel
    ) : BookDetailsUiModel
}