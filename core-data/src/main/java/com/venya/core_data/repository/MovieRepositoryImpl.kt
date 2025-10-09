package com.venya.core_data.repository

import com.venya.core_data.mapper.toMovie
import com.venya.core_domain.model.Movie
import com.venya.core_domain.repository.MovieRepository
import com.venya.core_network.api.MovieApiService
import com.venya.core_network.dto.MovieDto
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
    private val apiService: MovieApiService
) : MovieRepository
{
    override suspend fun getMovies(): List<Movie> {
        val moviesList: List<MovieDto> = apiService.getMovies()
        return moviesList.map {
            it.toMovie()
        }
    }

    override suspend fun getMovieDetails(id: String): Movie {
        val movieDto: MovieDto = apiService.getMovieDetails(id)
        return movieDto.toMovie()
    }
}