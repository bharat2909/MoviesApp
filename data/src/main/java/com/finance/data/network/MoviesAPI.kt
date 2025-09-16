package com.finance.data.network

import com.finance.data.dto.MoviesDto
import retrofit2.http.GET
import retrofit2.http.Query

interface MoviesAPI {
    @GET
    suspend fun getMovies(@Query(value = "s") query: String): List<MoviesDto>
}
