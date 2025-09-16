package com.finance.moviesapp.presentation

data class MovieState(
    val loading: Boolean = false,
    val searchQuery: String = "",
)
