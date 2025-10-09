package com.venya.core_database.di

import android.content.Context
import com.venya.core_database.dao.BookMarkMoviesDao
import com.venya.core_database.db.MovieAppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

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

@Module
@InstallIn(SingletonComponent::class)
class DatabaseModule
{
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): MovieAppDatabase {
        return MovieAppDatabase.getInstance(context)
    }

    @Provides
    @Singleton
    fun provideBookmarkedMovieDao(database: MovieAppDatabase): BookMarkMoviesDao {
        return database.bookmarkedMovieDao()
    }
}