package ru.fdev.kinopoiskfilms.data.local

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface FilmsDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(films: List<FilmDbEntity>)

    @Query("SELECT * FROM ${FilmDbEntity.FILMS_ITEMS_TABLE} ORDER BY rating DESC")
    fun pagingSourceFilmsByRating(): PagingSource<Int, FilmDbEntity>

    @Query("SELECT * FROM ${FilmDbEntity.FILMS_ITEMS_TABLE} WHERE LOWER(title) LIKE '%' || LOWER(:searchQuery) || '%'")
    fun searchFilmsByName(searchQuery: String): PagingSource<Int, FilmDbEntity>

    @Query("DELETE FROM ${FilmDbEntity.FILMS_ITEMS_TABLE}")
    suspend fun clearAll()
}