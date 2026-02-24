package ru.fdev.kinopoiskfilms.ui.screens.details_films

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import ru.fdev.kinopoiskfilms.domain.FilmsRepository
import ru.fdev.kinopoiskfilms.ui.screens.details_films.models.DetailsFilmUiState
import ru.fdev.kinopoiskfilms.ui.screens.details_films.models.toFilmDetailsUi
import ru.fdev.kinopoiskfilms.ui.screens.components.models.HttpErrorCodeType

class DetailsFilmViewModel(
    private val filmsRepository: FilmsRepository,
    private val filmId: Long
) : ViewModel() {
    private val _uiState = MutableStateFlow<DetailsFilmUiState>(DetailsFilmUiState.Loading)
    val uiState: StateFlow<DetailsFilmUiState> = _uiState

    init {
        loadFilmDetails()
    }

    private fun loadFilmDetails() {
        viewModelScope.launch {
            try {
                _uiState.value = DetailsFilmUiState.Success(
                    filmsRepository.getFilmDetails(filmId).toFilmDetailsUi()
                )
            } catch (exception: Exception) {
                val errorCode = when (exception) {
                    is HttpException -> exception.code()
                    else -> null
                }

                val messageResId = HttpErrorCodeType.entries.firstOrNull {
                    it.code == errorCode
                }?.messageResId

                _uiState.value = DetailsFilmUiState.Error(messageResId)
            }
        }
    }

    companion object {
        fun createFactory(
            filmsRepository: FilmsRepository,
            filmId: Long
        ): ViewModelProvider.Factory {
            return viewModelFactory {
                initializer {
                    DetailsFilmViewModel(filmsRepository = filmsRepository, filmId = filmId)
                }
            }
        }
    }
}