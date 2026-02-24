package ru.fdev.kinopoiskfilms.domain.models

data class Film(
    val id: Long,
    val title: String?,
    val posterUrl: String?,
    val year: String?,
    val rating: Double?,
)