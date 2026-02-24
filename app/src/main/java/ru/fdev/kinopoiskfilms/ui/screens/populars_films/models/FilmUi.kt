package ru.fdev.kinopoiskfilms.ui.screens.populars_films.models

data class FilmUi(
    val id: Long,
    val title: String?,
    val posterUrl: String?,
    val year: String?,
    val rating: Double?,
)