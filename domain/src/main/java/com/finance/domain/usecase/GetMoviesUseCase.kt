package com.finance.domain.usecase

import com.finance.domain.models.Movie
import com.finance.domain.repository.MoviesRepository
import javax.inject.Inject

class GetMoviesUseCase @Inject constructor (val repository: MoviesRepository) {

    suspend operator fun invoke(query: String): List<Movie> {
        return repository.getMovies(query)
    }
}
