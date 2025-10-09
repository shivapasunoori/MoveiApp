package com.venya.movie_list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.selection.selectable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Sort
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.text.style.TextAlign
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
    val state = viewModel.moviesState.collectAsStateWithLifecycle()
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
        },
        onSortChanged = {
            viewModel.onSortChange(it)
        },
        loadMovies = {
            viewModel.loadMovies()
        }
    )

    LaunchedEffect(Unit) {
        viewModel.checkBookMarkUpdate()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieScreenLocal(
    state: MoviesState,
    onMovieClick: (String) -> Unit,
    onBookMarkClick: () -> Unit,
    onBookMarkUpdate: (Movie) -> Unit,
    onQueryChanged: (String) -> Unit,
    onSortChanged: (SortOption) -> Unit,
    loadMovies: () -> Unit = {}
) {
    val listState = rememberLazyListState()
    var showBottomSheet by remember { mutableStateOf(false) }

    val sortOptions = listOf(SortOption.TITLE, SortOption.RELEASE_DATE, SortOption.RATING)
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
                            tint = Color.Gray
                        )
                    }
                    IconButton(
                        onClick = { showBottomSheet = true }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.Sort,
                            contentDescription = "Sort Icon"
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
            if(state.filteredMovies.isNotEmpty()) {
                MovieSearchTextField(
                    searchQuery = state.searchQuery
                )
                {
                    onQueryChanged(it)
                }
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

            if (state.error.isNotEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = "Error Icon",
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(48.dp).padding(bottom = 16.dp)
                        )
                        Text(
                            text = state.error,
                            color = MaterialTheme.colorScheme.error,
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )
                        Button(onClick = { loadMovies() }) {
                            Text("Retry")
                        }
                    }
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

    if (showBottomSheet) {
        ModalBottomSheet(
            containerColor = Color.White,
            onDismissRequest = { showBottomSheet = false }) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    "Select a filter",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.padding(8.dp))
                sortOptions.forEach { sortOption ->
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = (sortOption == state.sortOption),
                                onClick = {
                                    onSortChanged(sortOption)
                                    showBottomSheet = false
                                }
                            ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = (sortOption == state.sortOption),
                            onClick = {
                                onSortChanged(sortOption)
                                showBottomSheet = false
                            }
                        )
                        Text(
                            text = sortOption.displayName,
                            modifier = Modifier.padding(start = 16.dp),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
@Preview
fun MovieScreenPreview() {
    MovieScreenLocal(
        state = MoviesState(),
        onMovieClick = {},
        onBookMarkUpdate = { _ ->

        },
        onBookMarkClick = {
        },
        onQueryChanged = {},
        onSortChanged = {}
    )
}