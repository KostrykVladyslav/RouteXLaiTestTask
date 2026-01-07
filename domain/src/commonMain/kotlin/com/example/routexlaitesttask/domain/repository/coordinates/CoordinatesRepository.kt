package com.example.routexlaitesttask.domain.repository.coordinates

import com.example.routexlaitesttask.domain.model.Coordinate
import com.example.routexlaitesttask.domain.repository.Repository
import kotlinx.coroutines.flow.Flow

interface CoordinatesRepository : Repository {

    suspend fun getAllCoordinates(): Flow<List<Coordinate>>

    suspend fun insertCoordinate(lat: Double, lng: Double)

    suspend fun deleteCoordinate(lat: Double, lng: Double)

}