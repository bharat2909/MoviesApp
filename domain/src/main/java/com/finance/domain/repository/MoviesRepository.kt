package com.finance.domain.repository

import com.finance.domain.models.Movie

interface MoviesRepository {
    suspend fun getMovies(query: String) : List<Movie>
}
