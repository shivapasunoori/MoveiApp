package com.venya.core_database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.venya.core_database.model.BookMarkedMovie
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

@Dao
interface BookMarkMoviesDao
{
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addMovieToBookMarks(movie: BookMarkedMovie)

    @Query("DELETE FROM bookmarked_movies WHERE id = :movieId")
    suspend fun deleteMovieFromBookMarks(movieId: String)

    @Query("SELECT * FROM bookmarked_movies")
    fun getBookMarkedMovies(): Flow<List<BookMarkedMovie>>

    @Query("SELECT id FROM bookmarked_movies")
    suspend fun getAllBookmarkedMovieIds(): List<String>

    @Query("SELECT EXISTS(SELECT * FROM bookmarked_movies WHERE id = :movieId)")
    suspend fun isMovieBookmarked(movieId: String): Boolean
}