package ru.fdev.kinopoiskfilms.data

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import ru.fdev.kinopoiskfilms.data.api.FilmsApi
import ru.fdev.kinopoiskfilms.data.local.FilmDbEntity
import ru.fdev.kinopoiskfilms.data.local.FilmPagingKeyDbEntity
import ru.fdev.kinopoiskfilms.data.local.FilmPagingKeysDao
import ru.fdev.kinopoiskfilms.data.local.FilmsDao

@OptIn(ExperimentalPagingApi::class)
class FilmsRemoteMediator(
    private val filmsApi: FilmsApi,
    private val filmsDao: FilmsDao,
    private val filmPagingKeysDao: FilmPagingKeysDao,
) : RemoteMediator<Int, FilmDbEntity>() {

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, FilmDbEntity>
    ): MediatorResult {
        val page = getLoadPageIndex(loadType = loadType, state = state)
        return page?.let {
            try {
                if (loadType == LoadType.REFRESH) {
                    filmsDao.clearAll()
                    filmPagingKeysDao.clearAll()
                }

                val response = filmsApi.getFilms(page = page)
                val films = response.items.map { item ->
                    FilmDbEntity(
                        filmId = item.kinopoiskId,
                        title = item.nameRu ?: item.nameEn ?: item.nameOriginal,
                        posterUrl = item.posterUrl,
                        year = item.year,
                        rating = item.ratingKinopoisk
                    )
                }

                val pagingKeys = films.map { film ->
                    FilmPagingKeyDbEntity(
                        filmId = film.filmId,
                        prevPage = if (page > 1) page - 1 else null,
                        nextPage = if (page < response.totalPages) page + 1 else null
                    )
                }

                filmPagingKeysDao.insertAll(pagingKeys)
                filmsDao.insertAll(films)

                MediatorResult.Success(endOfPaginationReached = page >= response.totalPages)
            } catch (e: Exception) {
                MediatorResult.Error(e)
            }
        } ?: MediatorResult.Success(endOfPaginationReached = false)
    }

    private suspend fun getLoadPageIndex(
        loadType: LoadType,
        state: PagingState<Int, FilmDbEntity>
    ): Int? {
        return when (loadType) {
            LoadType.REFRESH -> 1
            LoadType.PREPEND -> null
            LoadType.APPEND -> {
                val lastItem = state.lastItemOrNull()
                lastItem?.let {
                    val item = filmPagingKeysDao.getFilmPagingKeys(it.filmId)
                    item?.nextPage
                }
            }
        }
    }
}