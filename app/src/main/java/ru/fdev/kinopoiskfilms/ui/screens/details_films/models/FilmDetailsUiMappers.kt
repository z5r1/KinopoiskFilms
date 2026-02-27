package ru.fdev.kinopoiskfilms.ui.screens.details_films.models

import ru.fdev.kinopoiskfilms.domain.models.FilmDetails


fun FilmDetails.toFilmDetailsUi(): FilmDetailsUi {
    return FilmDetailsUi(
        id = id,
        title = title,
        posterUrl = posterUrl,
        webUrl = webUrl,
        year = year,
        rating = rating,
        description = description,
        genres = genres,
        countries = countries
    )
}