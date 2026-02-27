package ru.fdev.kinopoiskfilms.data

import ru.fdev.kinopoiskfilms.data.api.models.FilmDetailResponse
import ru.fdev.kinopoiskfilms.data.api.models.FilmsSearchResponse
import ru.fdev.kinopoiskfilms.data.local.FilmDbEntity
import ru.fdev.kinopoiskfilms.domain.models.Film
import ru.fdev.kinopoiskfilms.domain.models.FilmDetails

fun FilmDetailResponse.toFilmDetails() =
    FilmDetails(
        id = kinopoiskId,
        title = nameRu ?: nameEn ?: nameOriginal,
        posterUrl = posterUrl,
        webUrl = webUrl,
        year = year,
        rating = ratingKinopoisk,
        description = description,
        genres = genres?.map { it.genre },
        countries = countries?.map { it.country }
    )

fun FilmsSearchResponse.SearchFilmRemote.toFilm() =
    Film(
        id = filmId,
        title = nameRu ?: nameEn,
        posterUrl = posterUrl,
        year = year,
        rating = rating?.toDoubleOrNull(),
    )

fun FilmDbEntity.toFilm() = Film(
    id = filmId,
    title = title,
    posterUrl = posterUrl,
    year = year,
    rating = rating,
)