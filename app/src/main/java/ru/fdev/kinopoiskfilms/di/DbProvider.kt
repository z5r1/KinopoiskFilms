package ru.fdev.kinopoiskfilms.di

import android.content.Context
import androidx.room.Room
import ru.fdev.kinopoiskfilms.data.local.AppDatabase

class DbProvider(applicationContext: Context) {
    companion object {
        private const val NAME_DB = "app_database"
    }

    private val appDatabase = Room.databaseBuilder(
        applicationContext,
        AppDatabase::class.java,
        NAME_DB
    ).build()

    val filmsDao by lazy { appDatabase.filmsDao() }

    val filmPagingKeysDao by lazy { appDatabase.filmPagingKeysDao() }
}