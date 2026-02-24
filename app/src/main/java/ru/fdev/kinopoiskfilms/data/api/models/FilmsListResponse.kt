package ru.fdev.kinopoiskfilms.data.api.models

data class FilmsListResponse(
    val items: List<FilmRemote>,
    val total: Int,
    val totalPages: Int
) {
    data class FilmRemote(
        val kinopoiskId: Long,
        val nameRu: String?,
        val nameEn: String?,
        val nameOriginal: String?,
        val posterUrl: String?,
        val year: String?,
        val ratingKinopoisk: Double?,
    )
}