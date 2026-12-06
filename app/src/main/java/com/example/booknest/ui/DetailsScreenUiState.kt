package com.example.booknest.ui

interface DetailsScreenUiState {
    data object Loading : DetailsScreenUiState

    data class Success(val bookDetails: BookDetailsUiModel) : DetailsScreenUiState

    data object Error : DetailsScreenUiState

    data object NotFound : DetailsScreenUiState
}