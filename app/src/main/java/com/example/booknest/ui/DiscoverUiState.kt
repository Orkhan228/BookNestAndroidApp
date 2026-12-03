package com.example.booknest.ui

sealed interface DiscoverUiState {
    data object InitialEmpty : DiscoverUiState
    data object Loading : DiscoverUiState
    data object ResultEmpty : DiscoverUiState
    data object Error : DiscoverUiState
    data class Results(val books: List<DiscoverBookUiModel>) : DiscoverUiState
}