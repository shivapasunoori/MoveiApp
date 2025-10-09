package com.venya.movie_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.venya.core_domain.model.Movie
import com.venya.core_domain.usecase.AddMovieToBookMarksUseCase
import com.venya.core_domain.usecase.GetLocalBookMarkedMovieListUseCase
import com.venya.core_domain.usecase.GetMovieDetailsUseCase
import com.venya.core_domain.usecase.GetMovieListUseCase
import com.venya.core_domain.usecase.RemoveMovieFromBookMarksUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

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

@HiltViewModel
class MovieListViewModel @Inject constructor(
    private val getMovieListUseCase: GetMovieListUseCase,
    private val getMovieDetailsUseCase: GetMovieDetailsUseCase,
    private val addMovieToBookMarksUseCase: AddMovieToBookMarksUseCase,
    private val removeMovieFromBookMarksUseCase: RemoveMovieFromBookMarksUseCase,
    private val getLocalBookMarkedMovieListUseCase: GetLocalBookMarkedMovieListUseCase
) : ViewModel() {
    val _movieListState = MutableStateFlow(MovieListState())
    val movieListState: StateFlow<MovieListState> = _movieListState.asStateFlow()

    internal fun loadMovies() {
        viewModelScope.launch(Dispatchers.IO) {
            _movieListState.update {
                it.copy(isLoading = true)
            }
            try {
                getMovieListUseCase().collect { movies ->
                    _movieListState.update {
                        it.copy(isLoading = false, movies = movies, filteredMovies = movies)
                    }
                }
            } catch (e: Exception) {
                _movieListState.update {
                    it.copy(isLoading = false)
                }
            }
        }
    }

    internal fun loadMovieDetails(movieId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            _movieListState.update {
                it.copy(isLoading = true)
            }
            try {
                val movieDetails = getMovieDetailsUseCase(movieId)
                _movieListState.update {
                    it.copy(isLoading = false, movieDetails = movieDetails)
                }
            } catch (e: Exception) {
                _movieListState.update {
                    it.copy(isLoading = false)
                }
            }
        }
    }

    internal fun onQueryChange(query: String) {
        _movieListState.update {
            it.copy(searchQuery = query)
        }
        filterMovies()
    }

    internal fun filterMovies() {
        val query = _movieListState.value.searchQuery.lowercase()
        val allMovies = _movieListState.value.movies
        if (query.isEmpty()) {
            _movieListState.update {
                it.copy(filteredMovies = allMovies)
            }
            return
        }
        val filteredList = allMovies.filter {
            it.title.lowercase().contains(query) || it.releaseDate.lowercase().contains(query)
        }

        _movieListState.update {
            it.copy(filteredMovies = filteredList)
        }
    }

    internal fun updateBookmark(movie: Movie) {
        if (movie.isBookMarked) {
            removeMovieFromBookMarks(movie.id)
        } else {
            addMovieToBookMarks(movie)
        }
    }

    internal fun addMovieToBookMarks(movie: Movie) {
        viewModelScope.launch(Dispatchers.IO) {
            addMovieToBookMarksUseCase(movie)
            _movieListState.update {
                it.copy(
                    movieDetails = _movieListState.value.movieDetails?.copy(isBookMarked = true)
                )
            }

        }
    }

    internal fun removeMovieFromBookMarks(movieId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            removeMovieFromBookMarksUseCase(movieId)
            _movieListState.update {
                it.copy(
                    movieDetails = _movieListState.value.movieDetails?.copy(isBookMarked = false)
                )
            }
        }
    }

    internal fun fetchBookmarkedMovies()
    {
        viewModelScope.launch(Dispatchers.IO) {
            _movieListState.update {
                it.copy(isLoading = true)
            }
            try {
                getLocalBookMarkedMovieListUseCase().collectLatest { movies ->
                    _movieListState.update {
                        it.copy(isLoading = false, movies = movies)
                    }
                }
            } catch (e: Exception) {
                _movieListState.update {
                    it.copy(isLoading = false)
                }
            }
        }
    }
}