package ru.fdev.kinopoiskfilms.domain

import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow
import ru.fdev.kinopoiskfilms.domain.models.Film
import ru.fdev.kinopoiskfilms.domain.models.FilmDetails

interface FilmsRepository {
    suspend fun getFilmDetails(id: Long): FilmDetails

    fun searchFilms(keyword: String): Flow<PagingData<Film>>

    fun getPopularFilms(): Flow<PagingData<Film>>
}