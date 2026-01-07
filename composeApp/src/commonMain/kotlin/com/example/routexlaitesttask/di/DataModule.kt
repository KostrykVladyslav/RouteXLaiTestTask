package com.example.routexlaitesttask.di

import com.example.routexlaitesttask.domain.usecase.coordinates.DeleteCoordinateUseCase
import com.example.routexlaitesttask.domain.usecase.coordinates.GetAllCoordinatesUseCase
import com.example.routexlaitesttask.domain.usecase.coordinates.InsertCoordinateUseCase
import org.koin.dsl.module

val dataModule = module {

    factory<GetAllCoordinatesUseCase> { GetAllCoordinatesUseCase(get()) }
    factory<InsertCoordinateUseCase> { InsertCoordinateUseCase(get()) }
    factory<DeleteCoordinateUseCase> { DeleteCoordinateUseCase(get()) }

}