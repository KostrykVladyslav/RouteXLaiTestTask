package com.example.routexlaitesttask.feature.map.viewmodel

import androidx.compose.runtime.Stable
import com.example.routexlaitesttask.domain.model.Coordinate

@Stable
data class MapUiState(
    val origin: Coordinate? = null,
    val originLatitudeInput: String = "",
    val originLongitudeInput: String = "",
    val originLatitudeError: String? = null,
    val originLongitudeError: String? = null,
    val stops: List<Coordinate> = emptyList(),
    val stopLatitudeInput: String = "",
    val stopLongitudeInput: String = "",
    val stopLatitudeError: String? = null,
    val stopLongitudeError: String? = null,
    val historyCoordinates: List<Coordinate> = emptyList()
)
