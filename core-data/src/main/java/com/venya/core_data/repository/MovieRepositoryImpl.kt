package com.venya.core_data.repository

import com.venya.core_data.mapper.toMovie
import com.venya.core_database.dao.BookMarkMoviesDao
import com.venya.core_database.model.BookMarkedMovie
import com.venya.core_domain.model.Movie
import com.venya.core_domain.repository.MovieRepository
import com.venya.core_network.api.MovieApiService
import com.venya.core_network.dto.MovieDto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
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
class MovieRepositoryImpl @Inject constructor(
    private val apiService: MovieApiService,
    private val bookMarkMoviesDao: BookMarkMoviesDao
) : MovieRepository {
    override suspend fun getMovies(): Flow<List<Movie>> {
        return combine(
            flow { emit(apiService.getMovies().map{ it.toMovie() }) },
            bookMarkMoviesDao.getBookMarkedMovies()
        ){
            moviesFromApi, bookmarkedMovies ->
                moviesFromApi.map { movie ->
                    val isBookmarked = bookmarkedMovies.any { bookmarkedMovie -> bookmarkedMovie.id == movie.id }
                    movie.copy(isBookMarked = isBookmarked)
                }
        }
    }

    override suspend fun getMovieDetails(id: String): Movie {
        val movieDto: MovieDto = apiService.getMovieDetails(id)
        val movie = movieDto.toMovie()
        val isBookMarked = bookMarkMoviesDao.isMovieBookmarked(id)
        return movie.copy(isBookMarked = isBookMarked)
    }

    override suspend fun addMovieToBookMarks(movie: Movie) {
        val bookMarkedMovie = BookMarkedMovie(
            id = movie.id,
            title = movie.title,
            releaseDate = movie.releaseDate,
            posterUrl = movie.posterUrl,
            rating = movie.rating,
        )
        bookMarkMoviesDao.addMovieToBookMarks(movie = bookMarkedMovie)
    }

    override suspend fun removeMovieFromBookMarks(movieId: String) {
        bookMarkMoviesDao.deleteMovieFromBookMarks(movieId)
    }

    override suspend fun fetchBookmarkedMovies(): Flow<List<Movie>> {
        return bookMarkMoviesDao.getBookMarkedMovies().map { movies ->
            movies.map {
                Movie(
                    id = it.id,
                    title = it.title,
                    releaseDate = it.releaseDate,
                    posterUrl = it.posterUrl,
                    rating = it.rating,
                    director = "",
                    description = "",
                    genre = "",
                    cast = ""
                )
            }
        }
    }
}