package com.venya.core_data.di

import com.venya.core_domain.repository.MovieRepository
import com.venya.core_domain.usecase.AddMovieToBookMarksUseCase
import com.venya.core_domain.usecase.GetLocalBookMarkedMovieListUseCase
import com.venya.core_domain.usecase.GetMovieDetailsUseCase
import com.venya.core_domain.usecase.GetMovieListUseCase
import com.venya.core_domain.usecase.RemoveMovieFromBookMarksUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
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
class UseCaseModule {

    @Provides
    @Singleton
    fun provideGetMoviesListUseCase(movieRepository: MovieRepository): GetMovieListUseCase {
        return GetMovieListUseCase(movieRepository)
    }

    @Provides
    @Singleton
    fun provideGetMovieDetailsUseCase(movieRepository: MovieRepository): GetMovieDetailsUseCase {
        return GetMovieDetailsUseCase(movieRepository)
    }

    @Provides
    @Singleton
    fun provideAddMovieToBookmarksUseCase(movieRepository: MovieRepository): AddMovieToBookMarksUseCase {
        return AddMovieToBookMarksUseCase(movieRepository)
    }

    @Provides
    @Singleton
    fun provideRemoveMovieFromBookmarksUseCase(movieRepository: MovieRepository): RemoveMovieFromBookMarksUseCase {
        return RemoveMovieFromBookMarksUseCase(movieRepository)
    }

    @Provides
    @Singleton
    fun provideFetchBookmarkedMoviesUseCase(movieRepository: MovieRepository): GetLocalBookMarkedMovieListUseCase {
        return GetLocalBookMarkedMovieListUseCase(movieRepository)
    }
}