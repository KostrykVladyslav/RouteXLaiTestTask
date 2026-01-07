package com.example.routexlaitesttask.feature.map.viewmodel

import com.example.routexlaitesttask.core.base.viewModel.BaseViewModel
import com.example.routexlaitesttask.domain.model.Coordinate
import com.example.routexlaitesttask.domain.usecase.coordinates.DeleteCoordinateUseCase
import com.example.routexlaitesttask.domain.usecase.coordinates.GetAllCoordinatesUseCase
import com.example.routexlaitesttask.domain.usecase.coordinates.InsertCoordinateUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update

class MapViewModel(
    private val insertCoordinateUseCase: InsertCoordinateUseCase,
    private val getAllCoordinatesUseCase: GetAllCoordinatesUseCase,
    private val deleteCoordinateUseCase: DeleteCoordinateUseCase
) : BaseViewModel() {

    private val _uiState = MutableStateFlow(MapUiState())
    val uiState: StateFlow<MapUiState> = _uiState.asStateFlow()

    init {
        loadHistory()
    }

    fun onOriginLatitudeChanged(value: String) {
        _uiState.update { it.copy(originLatitudeInput = value, originLatitudeError = null) }
    }

    fun onOriginLongitudeChanged(value: String) {
        _uiState.update { it.copy(originLongitudeInput = value, originLongitudeError = null) }
    }

    fun setOrigin() {
        val latitude = _uiState.value.originLatitudeInput.toDoubleOrNull()
        val longitude = _uiState.value.originLongitudeInput.toDoubleOrNull()

        val latError = when (latitude) {
            null -> "Invalid latitude"
            !in -90.0..90.0 -> "Latitude must be between -90 and 90"
            else -> null
        }

        val lonError = when (longitude) {
            null -> "Invalid longitude"
            !in -180.0..180.0 -> "Longitude must be between -180 and 180"
            else -> null
        }

        if (latError != null || lonError != null) {
            _uiState.update {
                it.copy(
                    originLatitudeError = latError,
                    originLongitudeError = lonError
                )
            }
            return
        }

        val origin = Coordinate(latitude!!, longitude!!)
        _uiState.update {
            it.copy(
                origin = origin,
                originLatitudeInput = "",
                originLongitudeInput = "",
                originLatitudeError = null,
                originLongitudeError = null
            )
        }
    }

    fun onStopLatitudeChanged(value: String) {
        _uiState.update { it.copy(stopLatitudeInput = value, stopLatitudeError = null) }
    }

    fun onStopLongitudeChanged(value: String) {
        _uiState.update { it.copy(stopLongitudeInput = value, stopLongitudeError = null) }
    }

    fun addStop() {
        val latitude = _uiState.value.stopLatitudeInput.toDoubleOrNull()
        val longitude = _uiState.value.stopLongitudeInput.toDoubleOrNull()

        val latError = when (latitude) {
            null -> "Invalid latitude"
            !in -90.0..90.0 -> "Latitude must be between -90 and 90"
            else -> null
        }

        val lonError = when (longitude) {
            null -> "Invalid longitude"
            !in -180.0..180.0 -> "Longitude must be between -180 and 180"
            else -> null
        }

        if (latError != null || lonError != null) {
            _uiState.update {
                it.copy(
                    stopLatitudeError = latError,
                    stopLongitudeError = lonError
                )
            }
            return
        }

        val coordinate = Coordinate(latitude!!, longitude!!)
        _uiState.update {
            it.copy(
                stops = it.stops + coordinate,
                stopLatitudeInput = "",
                stopLongitudeInput = "",
                stopLatitudeError = null,
                stopLongitudeError = null
            )
        }

        launch { insertCoordinateUseCase.execute(latitude, longitude) }
    }

    fun removeStop(coordinate: Coordinate) {
        _uiState.update {
            it.copy(stops = it.stops.filter { stop -> stop != coordinate })
        }
    }

    private fun loadHistory() {
        launch {
            getAllCoordinatesUseCase.execute()
                .onEach { coordinates ->
                    _uiState.update { it.copy(historyCoordinates = coordinates) }
                }
                .launchIn(this)
        }
    }

    fun deleteFromHistory(coordinate: Coordinate) {
        launch {
            deleteCoordinateUseCase.execute(coordinate.latitude, coordinate.longitude)
        }
    }

    fun addStopFromHistory(coordinate: Coordinate) {
        _uiState.update {
            it.copy(stops = it.stops + coordinate)
        }
    }
}
