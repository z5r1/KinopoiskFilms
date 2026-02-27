@file:OptIn(ExperimentalPagingApi::class)

package ru.fdev.kinopoiskfilms.data

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.fdev.kinopoiskfilms.data.api.FilmsApi
import ru.fdev.kinopoiskfilms.data.local.FilmPagingKeysDao
import ru.fdev.kinopoiskfilms.data.local.FilmsDao
import ru.fdev.kinopoiskfilms.domain.models.Film
import ru.fdev.kinopoiskfilms.domain.models.FilmDetails
import ru.fdev.kinopoiskfilms.domain.FilmsRepository

class FilmsRepositoryImpl(
    private val filmsApi: FilmsApi,
    private val filmsDao: FilmsDao,
    private val filmPagingKeysDao: FilmPagingKeysDao
) : FilmsRepository {
    override suspend fun getFilmDetails(id: Long): FilmDetails {
        return filmsApi.getFilmDetails(id = id).toFilmDetails()
    }

    override fun searchFilms(keyword: String): Flow<PagingData<Film>> {
        return Pager(
            config = PagingConfig(pageSize = DEFAULT_PAGE_PAGING_SIZE, enablePlaceholders = false),
            pagingSourceFactory = { filmsDao.searchFilmsByName(keyword) }
        ).flow.map { pagingData ->
            pagingData.map { entity ->
                entity.toFilm()
            }
        }
    }

    override fun getPopularFilms(): Flow<PagingData<Film>> {
        val pagingSourceFactory = { filmsDao.pagingSourceFilmsByRating() }
        return Pager(
            config = PagingConfig(pageSize = DEFAULT_PAGE_PAGING_SIZE, enablePlaceholders = false),
            remoteMediator = FilmsRemoteMediator(
                filmsApi = filmsApi,
                filmsDao = filmsDao,
                filmPagingKeysDao = filmPagingKeysDao
            ),
            pagingSourceFactory = pagingSourceFactory
        ).flow.map { pagingData ->
            pagingData.map { entity ->
                entity.toFilm()
            }
        }
    }

    companion object {
        private const val DEFAULT_PAGE_PAGING_SIZE = 20
    }
}