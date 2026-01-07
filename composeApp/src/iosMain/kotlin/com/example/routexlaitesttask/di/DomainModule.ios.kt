package com.example.routexlaitesttask.di

import com.example.routexlaitesttask.domain.database.database.AppDatabase
import com.example.routexlaitesttask.domain.database.database.getRoomDatabase
import com.example.routexlaitesttask.domain.database.getDatabaseBuilder
import org.koin.core.module.Module
import org.koin.dsl.module

actual val appDatabaseModule: Module = module {
    single<AppDatabase> {
        println("Creating AppDatabase for iOS")
        try {
            val builder = getDatabaseBuilder()
            println("Got database builder")
            val database = getRoomDatabase(builder)
            println("Database built successfully")
            database
        } catch (e: Exception) {
            println("Error building database: ${e.message}")
            throw e
        }
    }
}