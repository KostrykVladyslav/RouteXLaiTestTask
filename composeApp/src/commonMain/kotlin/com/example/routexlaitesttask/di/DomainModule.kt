package com.example.routexlaitesttask.di

import com.example.routexlaitesttask.data.repository.CoordinatesRepositoryImpl
import com.example.routexlaitesttask.domain.database.database.AppDatabase
import com.example.routexlaitesttask.domain.repository.coordinates.CoordinatesRepository
import org.koin.core.module.Module
import org.koin.dsl.module

expect val appDatabaseModule: Module

val domainModule = module {
    single { get<AppDatabase>().getCoordinatesDao() }

    single<CoordinatesRepository> { CoordinatesRepositoryImpl(get()) }
}
