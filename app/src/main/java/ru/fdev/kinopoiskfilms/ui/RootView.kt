package ru.fdev.kinopoiskfilms.ui

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import ru.fdev.kinopoiskfilms.domain.FilmsRepository
import ru.fdev.kinopoiskfilms.ui.screens.details_films.DetailsFilmScreen
import ru.fdev.kinopoiskfilms.ui.screens.details_films.DetailsFilmViewModel
import ru.fdev.kinopoiskfilms.ui.screens.populars_films.PopularFilmsScreen
import ru.fdev.kinopoiskfilms.ui.screens.populars_films.PopularFilmsViewModel

@Composable
fun RootView(
    filmsRepository: FilmsRepository,
) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = NavigationRoute.PopularFilms,
        enterTransition = { fadeIn(animationSpec = tween(500)) },
        exitTransition = { fadeOut(animationSpec = tween(500)) }
    ) {
        composable<NavigationRoute.PopularFilms> {
            PopularFilmsScreen(
                viewModel = viewModel(
                    factory = PopularFilmsViewModel.createFactory(
                        filmsRepository
                    )
                ),
                onOpenFilmDetails = {
                    navController.navigate(NavigationRoute.DetailsFilm(it))
                }
            )
        }
        composable<NavigationRoute.DetailsFilm> { backStackEntry ->
            val routeParams: NavigationRoute.DetailsFilm = backStackEntry.toRoute()

            DetailsFilmScreen(
                viewModel = viewModel(
                    factory = DetailsFilmViewModel.createFactory(
                        filmsRepository = filmsRepository,
                        filmId = routeParams.filmId
                    )
                ),
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}