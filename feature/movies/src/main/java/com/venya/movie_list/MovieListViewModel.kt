package com.venya.movie_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.venya.core_domain.model.Movie
import com.venya.core_domain.usecase.AddMovieToBookMarksUseCase
import com.venya.core_domain.usecase.GetLocalBookMarkedMovieListUseCase
import com.venya.core_domain.usecase.GetMovieListUseCase
import com.venya.core_domain.usecase.RemoveMovieFromBookMarksUseCase
import com.venya.core_domain.util.ApiResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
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
    private val addMovieToBookMarksUseCase: AddMovieToBookMarksUseCase,
    private val removeMovieFromBookMarksUseCase: RemoveMovieFromBookMarksUseCase,
    private val getLocalBookMarkedMovieListUseCase: GetLocalBookMarkedMovieListUseCase
) : ViewModel() {

    val _moviesState = MutableStateFlow(MoviesState())
    val moviesState: StateFlow<MoviesState> = _moviesState.asStateFlow()

    init {
        loadMovies()
    }

    internal fun loadMovies() {
        viewModelScope.launch(Dispatchers.IO) {
            _moviesState.update {
                it.copy(isLoading = true,error = "")
            }

            val result = getMovieListUseCase()
            when (result) {
                is ApiResponse.Success -> {
                    val movies = result.data
                    _moviesState.update {
                        it.copy(
                            isLoading = false,
                            movies = movies,
                            filteredMovies = movies
                        )
                    }
                }

                is ApiResponse.Error -> {
                    _moviesState.update {
                        it.copy(
                            isLoading = false,
                            error = "Failed to load movies. Please try again"
                        )
                    }
                }
            }
        }
    }

    internal fun checkBookMarkUpdate() {
        viewModelScope.launch(Dispatchers.IO) {
            if (_moviesState.value.movies.isEmpty()) return@launch
            try {
                getLocalBookMarkedMovieListUseCase().collectLatest { bookmarkedMovies ->
                    val bookmarkedMovieIds = bookmarkedMovies.map { it.id }.toSet()
                    _moviesState.update { state ->
                        val updatedMovies = state.movies.map {
                            if (bookmarkedMovieIds.contains(it.id)) it.copy(isBookMarked = true) else it.copy(
                                isBookMarked = false
                            )
                        }
                        state.copy(movies = updatedMovies, filteredMovies = updatedMovies)
                    }
                    updateFilteredAndSortedList()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    internal fun onQueryChange(query: String) {
        _moviesState.update {
            it.copy(searchQuery = query)
        }
        updateFilteredAndSortedList()
    }

    internal fun onSortChange(sortOption: SortOption) {
        _moviesState.update {
            it.copy(sortOption = sortOption)
        }
        updateFilteredAndSortedList()
    }

    private fun updateFilteredAndSortedList() {
        val state = _moviesState.value
        val query = _moviesState.value.searchQuery.lowercase()
        val allMovies = _moviesState.value.movies

        val filteredList = if (query.isEmpty()) {
            allMovies
        } else {
            allMovies.filter {
                it.title.lowercase().contains(query) || it.releaseDate.lowercase().contains(query)
            }
        }

        val sortedList = when (state.sortOption) {
            SortOption.TITLE -> filteredList.sortedBy { it.title }
            SortOption.RELEASE_DATE -> filteredList.sortedBy { it.releaseDate }
            SortOption.RATING -> filteredList.sortedByDescending { it.rating }
            else -> filteredList
        }

        _moviesState.update {
            it.copy(filteredMovies = sortedList)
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
            try {
                addMovieToBookMarksUseCase(movie)
                _moviesState.update { state ->
                    val updatedMovies = state.filteredMovies.map {
                        if (it.id == movie.id) it.copy(isBookMarked = true) else it
                    }
                    state.copy(filteredMovies = updatedMovies)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    internal fun removeMovieFromBookMarks(movieId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                removeMovieFromBookMarksUseCase(movieId)
                _moviesState.update { state ->
                    val updatedMovies = state.filteredMovies.map {
                        if (it.id == movieId) it.copy(isBookMarked = false) else it
                    }
                    state.copy(filteredMovies = updatedMovies)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}