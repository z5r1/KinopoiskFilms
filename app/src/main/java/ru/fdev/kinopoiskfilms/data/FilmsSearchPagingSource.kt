package ru.fdev.kinopoiskfilms.data

import androidx.paging.PagingSource
import androidx.paging.PagingState
import ru.fdev.kinopoiskfilms.data.api.FilmsApi
import ru.fdev.kinopoiskfilms.domain.models.Film

class FilmsSearchPagingSource(
    private val api: FilmsApi,
    private val keyword: String
) : PagingSource<Int, Film>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Film> {
        return try {
            val page = params.key ?: 1
            val response = api.searchFilmsByName(keyword = keyword, page = page)
            val films = response.films.map { it.toFilm() }
            LoadResult.Page(
                data = films,
                prevKey = if (page > 1) page - 1 else null,
                nextKey = if (page < response.totalPages) page + 1 else null
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Film>): Int? =
        state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
}