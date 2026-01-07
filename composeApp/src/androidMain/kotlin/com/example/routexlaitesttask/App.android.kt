package com.example.routexlaitesttask

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import cafe.adriel.voyager.navigator.Navigator
import com.example.routexlaitesttask.di.appDatabaseModule
import com.example.routexlaitesttask.di.appModule
import com.example.routexlaitesttask.di.dataModule
import com.example.routexlaitesttask.di.domainModule
import com.example.routexlaitesttask.feature.map.di.mapModule
import com.example.routexlaitesttask.feature.map.ui.MapScreen
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.android.ext.koin.androidContext
import org.koin.compose.KoinApplication

@Composable
@Preview
actual fun App() {
    val context = LocalContext.current
    KoinApplication(application = {
        androidContext(context)
        modules(appModule, appDatabaseModule, dataModule, domainModule, mapModule)
    }) {
        MaterialTheme {
            Navigator(MapScreen())
        }
    }
}