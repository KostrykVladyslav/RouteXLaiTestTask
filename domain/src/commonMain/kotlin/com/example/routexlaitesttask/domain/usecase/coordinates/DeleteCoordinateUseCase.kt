package com.example.routexlaitesttask.domain.usecase.coordinates

import com.example.routexlaitesttask.domain.entities.OperationStatus
import com.example.routexlaitesttask.domain.repository.coordinates.CoordinatesRepository
import com.example.routexlaitesttask.domain.usecase.UseCase

class DeleteCoordinateUseCase(private val repository: CoordinatesRepository) : UseCase<OperationStatus> {

    suspend fun execute(lat: Double, lng: Double): OperationStatus {
        repository.deleteCoordinate(lat, lng)
        return OperationStatus.SUCCESS
    }
}
