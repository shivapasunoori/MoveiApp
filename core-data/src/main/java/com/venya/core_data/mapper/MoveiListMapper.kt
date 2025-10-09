package com.venya.core_data.mapper

import com.venya.core_common.Utils
import com.venya.core_database.model.BookMarkedMovie
import com.venya.core_domain.model.Movie
import com.venya.core_network.dto.MovieDto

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
fun MovieDto.toMovie(): Movie {
    return Movie(
        id = id.orEmpty(),
        title = title.orEmpty(),
        releaseDate = Utils.convertTimestampToDateLegacy(releaseDate?:0),
        rating = rating?.imdb ?:0.0,
        posterUrl = posterUrl.orEmpty(),
        description = description.orEmpty(),
        genre = genre?.joinToString(", ").orEmpty(),
        director = director,
        cast = cast?.joinToString(", ").orEmpty()
    )
}

fun MovieDto.toBookMarkedMovie(): BookMarkedMovie {
    return BookMarkedMovie(
        id = id.orEmpty(),
        title = title.orEmpty(),
        releaseDate = Utils.convertTimestampToDateLegacy(releaseDate?:0),
        rating = rating?.imdb?.toString() ?: "0.0",
        poster = posterUrl.orEmpty()
    )
}