package com.venya.core_domain.usecase

import com.venya.core_domain.model.Movie
import com.venya.core_domain.repository.MovieRepository
import com.venya.core_domain.util.ApiResponse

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
class GetMovieDetailsUseCase(
    private val movieRepository: MovieRepository
)
{
    suspend operator fun invoke(movieId: String): ApiResponse<Movie> = try {
        ApiResponse.Success(movieRepository.getMovieDetails(movieId))
    } catch (e: Exception) {
        ApiResponse.Error(e)
    }
}