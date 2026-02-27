package ru.fdev.kinopoiskfilms.data.api.models

data class FilmDetailResponse(
    val kinopoiskId: Long,
    val nameRu: String?,
    val nameEn: String?,
    val nameOriginal: String?,
    val posterUrl: String?,
    val webUrl: String?,
    val description: String?,
    val year: Int?,
    val ratingKinopoisk: Double?,
    val genres: List<GenreRemote>?,
    val countries: List<CountryRemote>?
)