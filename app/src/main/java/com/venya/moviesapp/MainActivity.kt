package com.venya.moviesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.venya.bookmarks.BookMarksScreen
import com.venya.movie_detail.MovieDetailsScreen
import com.venya.movie_list.MoviesScreen
import com.venya.moviesapp.ui.theme.MoviesAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MoviesAppTheme {
                MovieApp()
            }
        }
    }
}

@Composable
fun MovieApp(
) {

    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "movie_list"
    ) {
        // Movie List Screen
        // Movie Detail Screen
        // Bookmarks Screen

        composable(route = "movie_list") {
            MoviesScreen(
                onMovieClick = { movieId ->
                    navController.navigate("movie_details/$movieId")
                },
                onBookMarkClick = {
                    navController.navigate("bookmarks")
                }
            )
        }

        composable(
            route = "movie_details/{movieId}",
            arguments = listOf(
                navArgument("movieId") {
                    type = NavType.StringType
                }
            )
        )
        { backStackEntry ->
            val movieId = backStackEntry.arguments?.getString("movieId") ?: ""
            MovieDetailsScreen(
                movieId = movieId,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(route = "bookmarks")
        {
            BookMarksScreen(
                onMovieClick = { movieId ->
                    navController.navigate("movie_details/$movieId")
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
