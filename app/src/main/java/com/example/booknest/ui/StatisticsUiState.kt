package com.example.booknest.ui

sealed interface StatisticsUiState {

    data object Loading : StatisticsUiState
    data object Empty : StatisticsUiState
    data object Error : StatisticsUiState
    data class Success(
        val statistics: StatisticsUiModel
    ) : StatisticsUiState

}