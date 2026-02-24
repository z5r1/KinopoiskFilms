package ru.fdev.kinopoiskfilms.di

import ru.fdev.kinopoiskfilms.data.FilmsRepositoryImpl
import ru.fdev.kinopoiskfilms.data.api.FilmsApi
import ru.fdev.kinopoiskfilms.data.local.FilmPagingKeysDao
import ru.fdev.kinopoiskfilms.data.local.FilmsDao
import ru.fdev.kinopoiskfilms.domain.FilmsRepository

class RepositoryProvider(
    filmsApi: FilmsApi,
    filmsDao: FilmsDao,
    filmPagingKeysDao: FilmPagingKeysDao
) {
    val filmsRepository: FilmsRepository by lazy {
        FilmsRepositoryImpl(filmsApi, filmsDao, filmPagingKeysDao)
    }
}