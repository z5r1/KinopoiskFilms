@file:OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)

package ru.fdev.kinopoiskfilms.ui.screens.populars_films

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.map
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import ru.fdev.kinopoiskfilms.domain.FilmsRepository
import ru.fdev.kinopoiskfilms.ui.screens.populars_films.models.FilmUi
import ru.fdev.kinopoiskfilms.ui.screens.populars_films.models.SearchUiState
import ru.fdev.kinopoiskfilms.ui.screens.populars_films.models.toFilmUi

class PopularFilmsViewModel(private val filmsRepository: FilmsRepository) : ViewModel() {
    private val _searchState = MutableStateFlow(SearchUiState())
    val searchState: StateFlow<SearchUiState> = _searchState

    val filmsPagingFlow: Flow<PagingData<FilmUi>> =
        filmsRepository.getPopularFilms().map { pagingData ->
            pagingData.map { film -> film.toFilmUi() }
        }.cachedIn(viewModelScope)

    val searchFilmsPagingFlow: Flow<PagingData<FilmUi>> = _searchState
        .debounce(300)
        .filter { it.text.isNotBlank() }
        .distinctUntilChanged()
        .flatMapLatest { searchState ->
            filmsRepository.searchFilms(searchState.text)
        }.map { pagingData ->
            pagingData.map { film -> film.toFilmUi() }
        }
        .cachedIn(viewModelScope)

    fun onChangeSearchText(searchText: String) {
        _searchState.value = _searchState.value.copy(text = searchText)
    }

    fun onChangeShowSearchField(isShow: Boolean) {
        _searchState.value = _searchState.value.copy(isShowSearchField = isShow)
    }

    companion object {
        fun createFactory(filmsRepository: FilmsRepository): ViewModelProvider.Factory {
            return viewModelFactory {
                initializer {
                    PopularFilmsViewModel(filmsRepository)
                }
            }
        }
    }
}