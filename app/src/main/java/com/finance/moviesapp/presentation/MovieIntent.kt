package com.finance.moviesapp.presentation

sealed class MovieIntent {

    class updateQuery(query: String): MovieIntent()
    object PerformSearch: MovieIntent()
    object ClearSearch: MovieIntent()

}
