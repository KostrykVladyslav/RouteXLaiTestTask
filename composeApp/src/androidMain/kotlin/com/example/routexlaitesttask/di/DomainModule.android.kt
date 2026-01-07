package com.example.routexlaitesttask.di

import com.example.routexlaitesttask.domain.database.database.AppDatabase
import com.example.routexlaitesttask.domain.database.database.getDatabaseBuilder
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

actual val appDatabaseModule: Module = module {
    single<AppDatabase> {
        getDatabaseBuilder(androidContext()).build()
    }
}