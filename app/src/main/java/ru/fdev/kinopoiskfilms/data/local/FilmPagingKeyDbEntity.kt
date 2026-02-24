package ru.fdev.kinopoiskfilms.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import ru.fdev.kinopoiskfilms.data.local.FilmPagingKeyDbEntity.Companion.FILMS_PAGING_KEYS_TABLE

@Entity(tableName = FILMS_PAGING_KEYS_TABLE)
data class FilmPagingKeyDbEntity(
    @PrimaryKey
    @ColumnInfo(name = ID_NAME)
    val filmId: Long,
    val prevPage: Int?,
    val nextPage: Int?
) {
    companion object {
        const val FILMS_PAGING_KEYS_TABLE = "films_paging_keys_table"
        const val ID_NAME = "filmId"
    }
}