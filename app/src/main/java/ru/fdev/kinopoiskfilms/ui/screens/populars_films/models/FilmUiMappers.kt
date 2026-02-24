package ru.fdev.kinopoiskfilms.ui.screens.populars_films.models

import ru.fdev.kinopoiskfilms.domain.models.Film

fun Film.toFilmUi(): FilmUi {
    return FilmUi(
        id = id,
        title = title,
        posterUrl = posterUrl,
        year = year,
        rating = rating,
    )
}