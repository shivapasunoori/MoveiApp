package com.venya.movie_list.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.venya.movie_list.usecase.LoadMovieListUseCase
import com.venya.movie_list.MovieListState
import com.venya.movie_list.usecase.GetMovieDetailsUseCase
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
class MovieListViewModel @Inject constructor(
    private val loadMovieListUseCase: LoadMovieListUseCase,
    private val getMovieDetailsUseCase: GetMovieDetailsUseCase
) : ViewModel()
{
    val _movieListState = MutableStateFlow(MovieListState())
    val movieListState: StateFlow<MovieListState> = _movieListState.asStateFlow()


    internal fun loadMovies()
    {
        viewModelScope.launch(Dispatchers.IO) {
            _movieListState.update {
                it.copy(isLoading = true)
            }
            try{
                val movies = loadMovieListUseCase()
                _movieListState.update {
                    it.copy(isLoading = false, movies = movies)
                }
            }
            catch (e: Exception) {
                _movieListState.update {
                    it.copy(isLoading = false)
                }
            }
        }
    }

    internal fun loadMovieDetails(movieId: String)
    {
        viewModelScope.launch(Dispatchers.IO) {
            _movieListState.update {
                it.copy(isLoading = true)
            }
            try{
                val movieDetails = getMovieDetailsUseCase(movieId)
                _movieListState.update {
                    it.copy(isLoading = false, movieDetails = movieDetails)
                }
            }
            catch (e: Exception) {
                _movieListState.update {
                    it.copy(isLoading = false)
                }
            }
        }
    }
}