package com.example.routexlaitesttask.domain.usecase.coordinates

import com.example.routexlaitesttask.domain.model.Coordinate
import com.example.routexlaitesttask.domain.repository.coordinates.CoordinatesRepository
import com.example.routexlaitesttask.domain.usecase.UseCase
import kotlinx.coroutines.flow.Flow

class GetAllCoordinatesUseCase(private val repository: CoordinatesRepository) :
    UseCase<Flow<List<Coordinate>>> {

    suspend fun execute(): Flow<List<Coordinate>> {
        return repository.getAllCoordinates()
    }
}