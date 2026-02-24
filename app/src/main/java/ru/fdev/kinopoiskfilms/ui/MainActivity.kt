package ru.fdev.kinopoiskfilms.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import ru.fdev.kinopoiskfilms.di.ApiProvider
import ru.fdev.kinopoiskfilms.di.DbProvider
import ru.fdev.kinopoiskfilms.di.RepositoryProvider
import ru.fdev.kinopoiskfilms.ui.theme.KinopoiskFilmsTheme

class MainActivity : ComponentActivity() {
    private val repositoryProvider: RepositoryProvider by lazy {
        RepositoryProvider(
            ApiProvider(applicationContext).filmsApi,
            DbProvider(applicationContext).filmsDao,
            DbProvider(applicationContext).filmPagingKeysDao
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            KinopoiskFilmsTheme {
                RootView(filmsRepository = repositoryProvider.filmsRepository)
            }
        }
    }
}