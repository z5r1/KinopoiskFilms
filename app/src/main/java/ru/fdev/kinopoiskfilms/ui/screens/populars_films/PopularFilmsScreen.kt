@file:OptIn(ExperimentalMaterial3Api::class)

package ru.fdev.kinopoiskfilms.ui.screens.populars_films

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator
import androidx.compose.material3.pulltorefresh.pullToRefresh
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.LoadState
import androidx.paging.LoadStates
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import kotlinx.coroutines.flow.flowOf
import retrofit2.HttpException
import ru.fdev.kinopoiskfilms.R
import ru.fdev.kinopoiskfilms.ui.screens.components.FilmCard
import ru.fdev.kinopoiskfilms.ui.screens.populars_films.models.FilmUi
import ru.fdev.kinopoiskfilms.ui.screens.components.models.HttpErrorCodeType
import ru.fdev.kinopoiskfilms.ui.theme.KinopoiskFilmsTheme

@Composable
fun PopularFilmsScreen(
    viewModel: PopularFilmsViewModel,
    onOpenFilmDetails: (Long) -> Unit,
) {
    val lazyPagingItems = viewModel.filmsPagingFlow.collectAsLazyPagingItems()
    val searchLazyPagingItems = viewModel.searchFilmsPagingFlow.collectAsLazyPagingItems()
    val searchText by viewModel.searchText.collectAsStateWithLifecycle()

    val pullToRefreshState = rememberPullToRefreshState()
    val isRefreshing = lazyPagingItems.loadState.refresh is LoadState.Loading

    val lazyStateFilms = rememberLazyListState()
    val lazeStateSearch = rememberLazyListState()

    val currentLazyPagingItems =
        if (searchText.isEmpty()) lazyPagingItems else searchLazyPagingItems
    val currentLazyListState = if (searchText.isEmpty()) lazyStateFilms else lazeStateSearch

    Scaffold(
        modifier = Modifier
            .statusBarsPadding()
            .systemBarsPadding(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.popular_films),
                        fontSize = 20.sp,
                        textAlign = TextAlign.Center
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.onPrimary
    ) { paddings ->
        Box(
            Modifier
                .fillMaxSize()
                .padding(paddings)
                .pullToRefresh(
                    enabled = searchText.isEmpty(),
                    state = pullToRefreshState,
                    isRefreshing = isRefreshing,
                    onRefresh = { lazyPagingItems.refresh() }),
        ) {
            Content(
                lazyPagingItems = currentLazyPagingItems,
                lazyListState = currentLazyListState,
                searchText = searchText,
                onChangeSearchText = { viewModel.onChangeSearchText(it) },
                onFilmClick = onOpenFilmDetails,
            )
            Indicator(
                modifier = Modifier.align(Alignment.TopCenter),
                isRefreshing = isRefreshing,
                containerColor = MaterialTheme.colorScheme.onPrimary,
                color = MaterialTheme.colorScheme.primary,
                state = pullToRefreshState
            )
        }
    }
}

@Composable
private fun Content(
    lazyPagingItems: LazyPagingItems<FilmUi>,
    lazyListState: LazyListState,
    searchText: String,
    onChangeSearchText: (String) -> Unit,
    onFilmClick: (Long) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = searchText,
            onValueChange = { onChangeSearchText(it) },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(stringResource(R.string.search_films)) },
            singleLine = true,
            shape = MaterialTheme.shapes.medium,
            colors = OutlinedTextFieldDefaults.colors()
                .copy(
                    focusedTextColor = MaterialTheme.colorScheme.secondary,
                    unfocusedTextColor = MaterialTheme.colorScheme.secondary
                ),
            trailingIcon = {
                IconButton(onClick = { onChangeSearchText("") }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_close),
                        contentDescription = null
                    )
                }
            }
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            state = lazyListState,
            contentPadding = PaddingValues(vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(
                count = lazyPagingItems.itemCount,
            ) { index ->
                lazyPagingItems[index]?.let {
                    FilmCard(film = it) {
                        onFilmClick(it.id)
                    }
                }
            }

            when (val refreshState = lazyPagingItems.loadState.append) {
                is LoadState.Loading -> {
                    item { CircularProgressIndicator(modifier = Modifier.fillMaxWidth()) }
                }

                is LoadState.Error -> {
                    item {
                        ErrorTextMessage(refreshState)
                    }
                }

                else -> {}
            }
        }

        val refreshState = lazyPagingItems.loadState.refresh
        if (refreshState is LoadState.Error) {
            ErrorTextMessage(refreshState)
        }
    }
}

@Composable
private fun ErrorTextMessage(refreshState: LoadState.Error) {
    val errorCode = when (val error = refreshState.error) {
        is HttpException -> error.code()
        else -> null
    }

    val messageResId = HttpErrorCodeType.entries.firstOrNull {
        it.code == errorCode
    }?.messageResId

    Text(
        modifier = Modifier.fillMaxWidth(),
        text = stringResource(messageResId ?: R.string.error_loading_films),
        fontSize = 12.sp,
        textAlign = TextAlign.Center,
        color = MaterialTheme.colorScheme.tertiary
    )
}

@Preview(showBackground = true)
@Composable
private fun ContentPreview() {
    KinopoiskFilmsTheme {
        val film = FilmUi(
            id = 1L,
            title = "title",
            posterUrl = "",
            year = "2020",
            rating = 8.0,
        )
        val lazyPagingItems = flowOf(
            PagingData.from(
                listOf(film, film, film, film, film, film, film),
                sourceLoadStates =
                    LoadStates(
                        refresh = LoadState.NotLoading(false),
                        append = LoadState.NotLoading(false),
                        prepend = LoadState.NotLoading(false),
                    ),
            ),
        ).collectAsLazyPagingItems()

        Content(
            lazyPagingItems = lazyPagingItems,
            lazyListState = rememberLazyListState(),
            searchText = "",
            onChangeSearchText = {},
            onFilmClick = {},
        )
    }
}