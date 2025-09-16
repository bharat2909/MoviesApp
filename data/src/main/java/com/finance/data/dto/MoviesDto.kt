package com.finance.data.dto

import com.finance.domain.models.Movie

data class MoviesDto(
    val imdbID: Int,
    val Title: String,
    val Year: Int,
    val Type: String,
    val Poster: String
)

fun MoviesDto.toDomain() = Movie(
    title = Title,
    imdbID = imdbID,
    year = Year,
    type = Type,
    poster = Poster
)
