package com.example.booknest.ui

data class StatisticsUiModel(
    val finishedCount: Int,
    val readingCount: Int,
    val wantToReadCount: Int,
    val averageReadingProgress: Float?
) {
    val totalBooks: Int
        get() = finishedCount + readingCount + wantToReadCount

}