package ru.fdev.kinopoiskfilms.data.api.models

data class FilmsSearchResponse(
    val films: List<SearchFilmRemote>,
    val total: Int,
    val totalPages: Int
) {
    data class SearchFilmRemote(
        val filmId: Long,
        val nameRu: String?,
        val nameEn: String?,
        val posterUrl: String?,
        val year: String?,
        val rating: String?
    )
}