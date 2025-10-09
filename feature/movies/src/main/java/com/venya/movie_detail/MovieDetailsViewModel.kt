package com.venya.movie_detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.venya.core_domain.model.Movie
import com.venya.core_domain.usecase.AddMovieToBookMarksUseCase
import com.venya.core_domain.usecase.GetMovieDetailsUseCase
import com.venya.core_domain.usecase.RemoveMovieFromBookMarksUseCase
import com.venya.core_domain.util.ApiResponse
import com.venya.movie_list.MoviesState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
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
class MovieDetailsViewModel @Inject constructor(
    private val getMovieDetailsUseCase: GetMovieDetailsUseCase,
    private val addMovieToBookMarksUseCase: AddMovieToBookMarksUseCase,
    private val removeMovieFromBookMarksUseCase: RemoveMovieFromBookMarksUseCase,
) : ViewModel() {
    val _moviesState = MutableStateFlow(MoviesState())
    val moviesState: StateFlow<MoviesState> = _moviesState.asStateFlow()

    internal fun loadMovieDetails(movieId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            _moviesState.update {
                it.copy(isLoading = true,error = "")
            }
            val apiResponse = getMovieDetailsUseCase(movieId)
            when (apiResponse) {
                is ApiResponse.Success -> {
                    _moviesState.update {
                        it.copy(isLoading = false, movieDetails = apiResponse.data)
                    }
                }

                is ApiResponse.Error -> {
                    _moviesState.update {
                        it.copy(
                            isLoading = false,
                            error = "Failed to load movie details"
                        )
                    }
                }
            }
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
            _moviesState.update {
                it.copy(
                    movieDetails = _moviesState.value.movieDetails?.copy(isBookMarked = true)
                )
            }

        }
    }

    internal fun removeMovieFromBookMarks(movieId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            removeMovieFromBookMarksUseCase(movieId)
            _moviesState.update {
                it.copy(
                    movieDetails = _moviesState.value.movieDetails?.copy(isBookMarked = false)
                )
            }
        }
    }

}