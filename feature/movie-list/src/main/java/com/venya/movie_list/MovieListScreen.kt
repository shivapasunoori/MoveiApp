package com.venya.movie_list

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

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
@Composable
fun MovieListScreen()
{
//    val movieListViewModel: MovieListViewModel = hiltViewModel()
//    val state by movieListViewModel.movieListState.collectAsStateWithLifecycle()
//
//    LaunchedEffect(Unit)
//    {
//        movieListViewModel.loadMovies()
//    }
//
//    MovieListScreenLocal(state = state)
}

@Composable
fun MovieListScreenLocal(
    state: MovieListState
)
{

}

@Preview(showBackground = true)
@Composable
fun MovieListScreenPreview()
{
    MovieListScreenLocal(
        state = MovieListState()
    )
}