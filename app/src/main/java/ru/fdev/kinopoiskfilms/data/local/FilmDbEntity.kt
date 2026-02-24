package ru.fdev.kinopoiskfilms.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import ru.fdev.kinopoiskfilms.data.api.models.CountryRemote
import ru.fdev.kinopoiskfilms.data.api.models.GenreRemote

@Entity(tableName = FilmDbEntity.FILMS_ITEMS_TABLE)
data class FilmDbEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val filmId: Long,
    val title: String?,
    val posterUrl: String?,
    val year: String?,
    val rating: Double?,
) {
    companion object {
        const val FILMS_ITEMS_TABLE = "films_items_table"
    }
}
