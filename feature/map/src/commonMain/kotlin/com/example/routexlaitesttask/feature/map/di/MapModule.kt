package com.example.routexlaitesttask.feature.map.di

import com.example.routexlaitesttask.feature.map.viewmodel.MapViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val mapModule = module {
    singleOf(::MapViewModel)
}
