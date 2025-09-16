package com.finance.domain.models

data class Movie(
    val imdbID: Int,
    val title: String,
    val year: Int,
    val type: String,
    val poster: String
)
