package com.example.routexlaitesttask.data.repository

import com.example.routexlaitesttask.domain.database.dao.CoordinatesDao
import com.example.routexlaitesttask.domain.database.entity.CoordinateDatabaseEntity
import com.example.routexlaitesttask.domain.model.Coordinate
import com.example.routexlaitesttask.domain.repository.coordinates.CoordinatesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CoordinatesRepositoryImpl(private val dao: CoordinatesDao) : CoordinatesRepository {

    override suspend fun getAllCoordinates(): Flow<List<Coordinate>> {
        return dao.getAllAsFlow().map { list ->
            list.map { entity ->
                Coordinate(
                    latitude = entity.latitude,
                    longitude = entity.longitude
                )
            }
        }
    }

    override suspend fun insertCoordinate(lat: Double, lng: Double) {
        dao.insertDish(CoordinateDatabaseEntity(latitude = lat, longitude = lng))
    }

    override suspend fun deleteCoordinate(lat: Double, lng: Double) {
        dao.deleteCoordinate(lat, lng)
    }
}