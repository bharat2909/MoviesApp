package com.finance.data.di

import com.finance.data.network.MoviesAPI
import com.finance.data.repository.MovieRepositoryImpl
import com.finance.data.utils.Constants.baseURL
import com.finance.domain.repository.MoviesRepository
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Singleton
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Singleton
    @Provides
    fun providesRetrofit() = Retrofit.Builder()
        .baseUrl(baseURL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    @Provides
    fun providesMoviesApi(retrofit: Retrofit): MoviesAPI {
        return retrofit.create(MoviesAPI::class.java)
    }

    @Provides
    fun providesMovieRepository(api: MoviesAPI) : MoviesRepository {
        return MovieRepositoryImpl(api)
    }

}
