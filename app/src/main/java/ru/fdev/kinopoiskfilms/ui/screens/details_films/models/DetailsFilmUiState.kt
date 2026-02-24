package ru.fdev.kinopoiskfilms.ui.screens.details_films.models

sealed interface DetailsFilmUiState {
    data object Loading : DetailsFilmUiState
    data class Success(val film: FilmDetailsUi) : DetailsFilmUiState
    data class Error(val stringResId: Int?) : DetailsFilmUiState
}