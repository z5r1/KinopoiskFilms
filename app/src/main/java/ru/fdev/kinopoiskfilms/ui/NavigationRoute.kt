package ru.fdev.kinopoiskfilms.ui

import kotlinx.serialization.Serializable

sealed class  NavigationRoute {
    @Serializable
    data object PopularFilms : NavigationRoute()

    @Serializable
    data class DetailsFilm(val filmId: Long) : NavigationRoute()
}