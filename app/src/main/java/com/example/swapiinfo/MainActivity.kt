package com.example.swapiinfo

import FilmsScreen
import PeopleScreen
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.swapiinfo.presentation.Dest
import com.example.swapiinfo.presentation.MainViewModel
import com.example.swapiinfo.ui.CategoriesScreen
import com.example.swapiinfo.ui.FilmDetailScreen
import com.example.swapiinfo.ui.PeopleDetailScreen
import com.example.swapiinfo.ui.PlanetScreen
import org.koin.androidx.compose.koinViewModel


class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StarWarsAppNavigation()
        }
    }
}

@Composable
fun StarWarsAppNavigation() {
    val navController = rememberNavController()
    val viewModel: MainViewModel = koinViewModel()

    NavHost(
        navController = navController,
    startDestination = Dest.CATEGORIES
    ) {
        composable(Dest.CATEGORIES) {
            CategoriesScreen(
                viewModel = viewModel,
                onCategoryClick = { category ->
                    when (category.name.lowercase()) {
                        "people" -> navController.navigate(Dest.PEOPLE)
                        "films" -> navController.navigate(Dest.FILMS)
                        "planets" -> navController.navigate(Dest.PLANETS)
                    }
                }
            )
        }

        composable(Dest.PEOPLE) {
            LaunchedEffect(Unit) { viewModel.loadPeople() }
            PeopleScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onPersonClick = { person ->
                    val encodedUrl = java.net.URLEncoder.encode(person.url, "UTF-8")
                    navController.navigate("person_detail/$encodedUrl")
                }
            )
        }

        composable(Dest.FILMS) {
            LaunchedEffect(Unit) { viewModel.loadFilms() }
            FilmsScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onFilmClick = { film ->
                    val encodedUrl = java.net.URLEncoder.encode(film.url, "UTF-8")
                    navController.navigate("film_detail/$encodedUrl")
                }
            )
        }

        composable(Dest.PLANETS) {
            LaunchedEffect(Unit) { viewModel.loadPlanets() }
            PlanetScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Dest.FILM_DETAIL,
            arguments = listOf(navArgument("filmUrl") { type = NavType.StringType })
        ) { backStackEntry ->
            val url = backStackEntry.arguments?.getString("filmUrl")?.let {
                java.net.URLDecoder.decode(it, "UTF-8")
            }
            LaunchedEffect(url) {
                url?.let { viewModel.loadFilmDetail(it) }
            }
            FilmDetailScreen(viewModel = viewModel, onBack = { navController.popBackStack() })
        }

        composable(
            route = Dest.PERSON_DETAIL,
            arguments = listOf(navArgument("personUrl") { type = NavType.StringType })
        ) { backStackEntry ->
            val url = backStackEntry.arguments?.getString("personUrl")?.let {
                java.net.URLDecoder.decode(it, "UTF-8")
            }
            LaunchedEffect(url) { url?.let { viewModel.loadPersonDetail(it) } }
            PeopleDetailScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onFilmClick = { filmUrl ->
                    val encodedFilmUrl = java.net.URLEncoder.encode(filmUrl, "UTF-8")
                    navController.navigate("film_detail/$encodedFilmUrl")
                }
            )
        }
    }
}

