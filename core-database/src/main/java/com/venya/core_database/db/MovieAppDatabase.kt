package com.venya.core_database.db

import android.content.Context
import androidx.room.Database
import androidx.room.RoomDatabase
import com.venya.core_database.dao.BookMarkMoviesDao
import com.venya.core_database.model.BookMarkedMovie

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

@Database(
    entities = [BookMarkedMovie::class],
    version = 1,
    exportSchema = false
)
abstract class MovieAppDatabase : RoomDatabase() {
    abstract fun bookmarkedMovieDao(): BookMarkMoviesDao

    companion object {
        const val DATABASE_NAME = "movie_app_database"
        fun getInstance(context: Context) : MovieAppDatabase {
            return androidx.room.Room.databaseBuilder(
                context,
                MovieAppDatabase::class.java,
                DATABASE_NAME
            )
                .fallbackToDestructiveMigration(true)
                .build()
        }
    }
}