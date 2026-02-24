package ru.fdev.kinopoiskfilms.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [FilmDbEntity::class, FilmPagingKeyDbEntity::class],
    version = 1,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun filmsDao(): FilmsDao

    abstract fun filmPagingKeysDao(): FilmPagingKeysDao
}