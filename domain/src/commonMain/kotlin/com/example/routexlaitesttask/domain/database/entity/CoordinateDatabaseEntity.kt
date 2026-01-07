package com.example.routexlaitesttask.domain.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "coordinates")
data class CoordinateDatabaseEntity(
    @PrimaryKey(autoGenerate = true)
    val position: Int = 0,
    val latitude: Double,
    val longitude: Double
)