package com.venya.movie_list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.venya.core_domain.model.Movie
import com.venya.movie_list.components.MovieSearchTextField
import com.venya.movie_list.components.MovieTile

/**
 * Copyright (c) 2025 Your Volta Services Pvt Ltd- All rights reserved.
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF
 * MERCHANTABILITY,   FITNESS    FOR A PARTICULAR   PURPOSE   AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE
 * LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION
 * OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION
 * WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.

 * Created by Shiva Pasunoori on 09-10-2025.
 */


@Composable
fun MoviesScreen(
    onMovieClick: (String) -> Unit,
    onBookMarkClick: () -> Unit,
    viewModel: MovieListViewModel = hiltViewModel()
) {
    val state = viewModel.movieListState.collectAsStateWithLifecycle()
    MovieScreenLocal(
        state = state.value,
        onMovieClick = onMovieClick,
        onBookMarkUpdate = { it ->
            viewModel.updateBookmark(
                movie = it
            )
        },
        onBookMarkClick = {
            onBookMarkClick()
        },
        onQueryChanged = {
            viewModel.onQueryChange(it)
        }
    )

    LaunchedEffect(Unit) {
        viewModel.loadMovies()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieScreenLocal(
    state: MovieListState,
    onMovieClick: (String) -> Unit,
    onBookMarkClick: () -> Unit,
    onBookMarkUpdate: (movie: Movie) -> Unit,
    onQueryChanged: (String) -> Unit = { _ -> }
) {
    val listState = rememberLazyListState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Movies")
                },
                actions = {
                    // You can add bookmark icon here later
                    IconButton(
                        onClick = {
                            onBookMarkClick()
                        }
                    )
                    {
                        Icon(
                            imageVector = Icons.Default.Bookmark,
                            contentDescription = "Bookmarks Icon",
                            tint = Color.Red
                        )
                    }
                }
            )
        }
    )
    { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        )
        {
            MovieSearchTextField(
                searchQuery = state.searchQuery
            )
            {
                onQueryChanged(it)
            }

            Spacer(modifier = Modifier.padding(8.dp))

            if (state.isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            LazyColumn(
                state = listState,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(state.filteredMovies) { movie ->
                    MovieTile(
                        movie = movie,
                        onClick = {
                            onMovieClick(movie.id)
                        },
                        onBookMarkUpdate = {
                            onBookMarkUpdate(
                                movie
                            )
                        }
                    )
                }
            }
        }
    }
}

@Composable
@Preview
fun MovieScreenPreview() {
    MovieScreenLocal(
        state = MovieListState(),
        onMovieClick = {},
        onBookMarkUpdate = { _ ->

        },
        onBookMarkClick = {
        },
    )
}