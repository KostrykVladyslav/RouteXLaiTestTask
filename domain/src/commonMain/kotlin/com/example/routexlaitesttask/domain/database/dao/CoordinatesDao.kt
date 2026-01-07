package com.example.routexlaitesttask.domain.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.routexlaitesttask.domain.database.entity.CoordinateDatabaseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CoordinatesDao {

    @Insert
    suspend fun insertDish(coordinate: CoordinateDatabaseEntity)

    @Query("SELECT count(*) FROM coordinates")
    suspend fun count(): Int

    @Query("SELECT * FROM coordinates")
    fun getAllAsFlow(): Flow<List<CoordinateDatabaseEntity>>

    @Query("DELETE FROM coordinates WHERE latitude = :latitude AND longitude = :longitude")
    suspend fun deleteCoordinate(latitude: Double, longitude: Double)
}