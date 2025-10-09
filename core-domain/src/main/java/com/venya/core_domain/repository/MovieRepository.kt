package com.venya.core_domain.repository

import com.venya.core_domain.model.Movie
import kotlinx.coroutines.flow.Flow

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
interface MovieRepository
{
    suspend fun getMovies(): Flow<List<Movie>>

    suspend fun getMovieDetails(id: String): Movie

    suspend fun addMovieToBookMarks(movie: Movie)

    suspend fun removeMovieFromBookMarks(movieId: String)

    suspend fun fetchBookmarkedMovies(): Flow<List<Movie>>
}