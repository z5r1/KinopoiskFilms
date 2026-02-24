@file:OptIn(ExperimentalMaterial3Api::class)

package ru.fdev.kinopoiskfilms.ui.screens.details_films

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.fdev.kinopoiskfilms.R
import ru.fdev.kinopoiskfilms.ui.screens.components.AsyncImageWithShimmer
import ru.fdev.kinopoiskfilms.ui.screens.details_films.models.DetailsFilmUiState
import ru.fdev.kinopoiskfilms.ui.screens.details_films.models.FilmDetailsUi
import ru.fdev.kinopoiskfilms.ui.theme.KinopoiskFilmsTheme

@Composable
fun DetailsFilmScreen(
    viewModel: DetailsFilmViewModel,
    onBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    Scaffold(
        modifier = Modifier
            .statusBarsPadding()
            .systemBarsPadding(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.description_film),
                        fontSize = 20.sp,
                        textAlign = TextAlign.Center
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                ),
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = painterResource(R.drawable.ic_back),
                            contentDescription = null
                        )
                    }
                }
            )
        },
        containerColor = MaterialTheme.colorScheme.onPrimary
    ) { paddings ->
        Box(
            modifier = Modifier
                .padding(paddings)
                .fillMaxSize()
        ) {
            when (val state = uiState) {
                DetailsFilmUiState.Loading -> CircularProgressIndicator(
                    modifier = Modifier.align(
                        Alignment.Center
                    )
                )

                is DetailsFilmUiState.Success -> Content(film = state.film)

                is DetailsFilmUiState.Error -> Text(
                    modifier = Modifier
                        .fillMaxWidth().padding(16.dp)
                        .align(Alignment.Center),
                    text = stringResource(state.stringResId ?: R.string.error_loading_film_details),
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.tertiary
                )
            }
        }
    }
}

@Composable
private fun Content(film: FilmDetailsUi) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        val notFoundParam = stringResource(R.string.not_found_param)

        AsyncImageWithShimmer(
            url = film.posterUrl,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .clip(MaterialTheme.shapes.medium)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = film.title ?: notFoundParam,
            fontSize = 22.sp,
            color = MaterialTheme.colorScheme.secondary,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = stringResource(
                R.string.year_film,
                film.year ?: notFoundParam
            ),
            color = MaterialTheme.colorScheme.secondary,
            fontSize = 16.sp
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = stringResource(
                R.string.rating_film,
                film.rating ?: notFoundParam
            ),
            color = MaterialTheme.colorScheme.secondary,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = stringResource(
                R.string.genre_film,
                film.genres?.joinToString() ?: notFoundParam
            ),
            color = MaterialTheme.colorScheme.tertiary,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = stringResource(
                R.string.country_film,
                film.countries?.joinToString() ?: notFoundParam
            ),
            color = MaterialTheme.colorScheme.tertiary,
            fontSize = 14.sp
        )

        film.description?.let {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = it,
                color = MaterialTheme.colorScheme.secondary,
                fontSize = 14.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ContentPreview() {
    KinopoiskFilmsTheme {
        val film = FilmDetailsUi(
            id = 1L,
            title = "title",
            posterUrl = "",
            description = "description",
            year = 2020,
            rating = 8.0,
            genres = listOf("genre1", "genre2"),
            countries = listOf("country1", "country2"),
        )
        Content(film)
    }
}