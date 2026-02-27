package ru.fdev.kinopoiskfilms.domain.models

data class FilmDetails(
    val id: Long,
    val title: String?,
    val posterUrl: String?,
    val webUrl: String?,
    val year: Int?,
    val rating: Double?,
    val description: String?,
    val genres: List<String>?,
    val countries: List<String>?
)