package ru.fdev.kinopoiskfilms.ui.screens.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.fdev.kinopoiskfilms.R
import ru.fdev.kinopoiskfilms.ui.screens.populars_films.models.FilmUi
import ru.fdev.kinopoiskfilms.ui.theme.KinopoiskFilmsTheme

@Composable
fun FilmCard(film: FilmUi, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.onPrimary
        ),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            AsyncImageWithShimmer(
                url = film.posterUrl,
                modifier = Modifier
                    .size(90.dp, 120.dp)
                    .clip(
                        RoundedCornerShape(12.dp),
                    )
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                val notFoundParam = stringResource(R.string.not_found_param)
                Text(
                    text = film.title ?: notFoundParam,
                    fontSize = 18.sp,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2
                )
                Text(
                    text = stringResource(
                        R.string.year_film,
                        film.year ?: notFoundParam
                    ),
                    color = MaterialTheme.colorScheme.secondary,
                    fontSize = 16.sp
                )
                Text(
                    text = stringResource(
                        R.string.rating_film,
                        film.rating ?: notFoundParam
                    ),
                    color = MaterialTheme.colorScheme.secondary,
                    fontSize = 16.sp
                )
            }
        }
    }
}

@Preview
@Composable
fun FilmCardPreview() {
    KinopoiskFilmsTheme {
        FilmCard(
            film = FilmUi(
                id = 1L,
                title = "Film Title",
                posterUrl = "",
                year = "2020",
                rating = 8.5
            ),
            onClick = {}
        )
    }
}