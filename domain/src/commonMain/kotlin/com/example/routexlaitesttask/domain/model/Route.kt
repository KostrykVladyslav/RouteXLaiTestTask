package com.example.routexlaitesttask.domain.model

data class Route(
    val origin: Coordinate,
    val stops: List<Coordinate> = emptyList()
)
