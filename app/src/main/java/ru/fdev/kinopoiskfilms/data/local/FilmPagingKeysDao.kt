package ru.fdev.kinopoiskfilms.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface FilmPagingKeysDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(remoteKeys: List<FilmPagingKeyDbEntity>)

    @Query("SELECT * FROM ${FilmPagingKeyDbEntity.FILMS_PAGING_KEYS_TABLE} WHERE filmId = :filmId")
    suspend fun getFilmPagingKeys(filmId: Long): FilmPagingKeyDbEntity?

    @Query("DELETE FROM ${FilmPagingKeyDbEntity.FILMS_PAGING_KEYS_TABLE}")
    suspend fun clearAll()
}