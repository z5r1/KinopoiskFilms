@file:OptIn(ExperimentalMaterial3Api::class)

package ru.fdev.kinopoiskfilms.ui.screens.details_films

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import ru.fdev.kinopoiskfilms.R
import ru.fdev.kinopoiskfilms.ui.screens.components.CustomSnackbarHost
import ru.fdev.kinopoiskfilms.ui.screens.components.models.CustomSnackbarVisuals
import ru.fdev.kinopoiskfilms.ui.screens.components.PhotoGallery
import ru.fdev.kinopoiskfilms.ui.screens.details_films.models.DetailsFilmUiState
import ru.fdev.kinopoiskfilms.ui.screens.details_films.models.FilmDetailsUi
import ru.fdev.kinopoiskfilms.ui.theme.KinopoiskFilmsTheme
import ru.fdev.kinopoiskfilms.utils.IntentActionUtils
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

private val randomBadgeColors = listOf(Color(0xFF0029AF), Color(0xFFAD0000), Color(0xFF00AF35))

@Composable
fun DetailsFilmScreen(
    viewModel: DetailsFilmViewModel,
    onBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    Scaffold(
        modifier = Modifier
            .statusBarsPadding()
            .systemBarsPadding(),
        snackbarHost = {
            CustomSnackbarHost(hostState = snackbarHostState)
        },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.description_film),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Center
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.onPrimary,
                    titleContentColor = MaterialTheme.colorScheme.secondary,
                ),
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = painterResource(R.drawable.ic_back),
                            tint = MaterialTheme.colorScheme.primary,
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

                is DetailsFilmUiState.Success -> Content(
                    film = state.film,
                    onShowMessage = { customMessage, onActionPerformed ->
                        scope.launch {
                            val result = snackbarHostState.showSnackbar(
                                customMessage
                            )
                            if (result == SnackbarResult.ActionPerformed) {
                                onActionPerformed?.invoke()
                            }
                        }
                    })

                is DetailsFilmUiState.Error -> Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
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
private fun Content(
    film: FilmDetailsUi,
    onShowMessage: (CustomSnackbarVisuals, (() -> Unit)?) -> Unit
) {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(360.dp)
                .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
        ) {
            PhotoGallery(
                modifier = Modifier
                    .fillMaxSize(),
                images = List(5) { film.posterUrl }.filterNotNull()
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.8f),
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                film.title?.let {
                    Text(
                        text = it,
                        fontSize = 28.sp,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontWeight = FontWeight.Bold
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    film.year?.let {
                        Text(
                            text = it.toString(),
                            color = MaterialTheme.colorScheme.onPrimary,
                            fontSize = 14.sp
                        )
                    }
                    film.rating?.let {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_star),
                                tint = MaterialTheme.colorScheme.primary,
                                contentDescription = null
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = DecimalFormat(
                                    "0.0#",
                                    DecimalFormatSymbols(Locale.ENGLISH)
                                ).format(it),
                                color = MaterialTheme.colorScheme.primary,
                                fontSize = 14.sp
                            )
                        }
                    }
                }

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    film.genres?.forEachIndexed { index, it ->
                        TextBadge(
                            text = it.replaceFirstChar { it.uppercase() },
                            colorBg = (randomBadgeColors.getOrNull(index)
                                ?: MaterialTheme.colorScheme.tertiary).copy(alpha = 0.6f),
                        )
                    }
                }
            }

            val titleButtonMessage = stringResource(R.string.trailer_not_available_title)
            val descriptionButtonMessage =
                stringResource(R.string.trailer_not_available_description)
            val actionLabelButtonMessage =
                stringResource(R.string.trailer_not_available_description_action)
            Button(
                modifier = Modifier
                    .align(Alignment.Center),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.5f),
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                onClick = {
                    onShowMessage(
                        CustomSnackbarVisuals(
                            title = titleButtonMessage,
                            message = descriptionButtonMessage,
                            actionLabel = actionLabelButtonMessage,
                        ),
                        {
                            film.webUrl?.let { url ->
                                IntentActionUtils.openUrl(
                                    context,
                                    url
                                )
                            }
                        })
                }
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_play),
                    tint = MaterialTheme.colorScheme.onPrimary,
                    contentDescription = null
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = stringResource(R.string.trailer),
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontSize = 16.sp
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            val notFoundParam = stringResource(R.string.not_found_param)
            Text(
                text = stringResource(
                    R.string.genre_film,
                    film.genres?.joinToString() ?: notFoundParam
                ),
                color = MaterialTheme.colorScheme.secondary,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = stringResource(
                    R.string.country_film,
                    film.countries?.joinToString() ?: notFoundParam
                ),
                color = MaterialTheme.colorScheme.secondary,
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
}

@Composable
private fun TextBadge(text: String, colorBg: Color) {
    Text(
        modifier = Modifier
            .background(
                color = colorBg,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(vertical = 4.dp, horizontal = 8.dp),
        text = text,
        color = MaterialTheme.colorScheme.onPrimary,
        fontSize = 14.sp
    )
}

@Preview(showBackground = true)
@Composable
private fun ContentPreview() {
    KinopoiskFilmsTheme {
        val film = FilmDetailsUi(
            id = 1L,
            title = "title",
            posterUrl = "",
            webUrl = "",
            description = "description",
            year = 2020,
            rating = 8.4,
            genres = listOf("genre1", "genre2"),
            countries = listOf("country1", "country2"),
        )
        Content(film, onShowMessage = { _, _ -> })
    }
}