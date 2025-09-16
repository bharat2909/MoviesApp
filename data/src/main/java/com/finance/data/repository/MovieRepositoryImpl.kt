package com.finance.data.repository

import com.finance.data.dto.toDomain
import com.finance.data.network.MoviesAPI
import com.finance.domain.models.Movie
import com.finance.domain.repository.MoviesRepository

class MovieRepositoryImpl(private val api: MoviesAPI) : MoviesRepository {
    override suspend fun getMovies(query: String): List<Movie> {
        return api.getMovies(query).map { it.toDomain() }
    }
}
