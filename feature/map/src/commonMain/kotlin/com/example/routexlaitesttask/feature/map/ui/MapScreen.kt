package com.example.routexlaitesttask.feature.map.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import com.example.routexlaitesttask.core.ui.components.CoordinateItem
import com.example.routexlaitesttask.feature.map.ui.components.HistoryBottomSheet
import com.example.routexlaitesttask.feature.map.ui.components.MapView
import com.example.routexlaitesttask.feature.map.ui.components.OriginInputSection
import com.example.routexlaitesttask.feature.map.ui.components.StopInputSection
import com.example.routexlaitesttask.feature.map.viewmodel.MapViewModel
import org.koin.compose.koinInject

class MapScreen : Screen {
    @Composable
    override fun Content() {
        val viewModel = koinInject<MapViewModel>()
        MapContent(viewModel = viewModel)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MapContent(viewModel: MapViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    var showHistory by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Route Editor") },
                actions = {
                    IconButton(onClick = { showHistory = true }) {
                        Icon(
                            imageVector = Icons.Default.History,
                            contentDescription = "Localized description"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = paddingValues.calculateTopPadding())
                .imePadding()
        ) {
            MapView(
                origin = uiState.origin,
                stops = uiState.stops,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.4f)
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.6f)
                    .padding(16.dp)
            ) {
                item {
                    OriginInputSection(
                        origin = uiState.origin,
                        latitudeInput = uiState.originLatitudeInput,
                        longitudeInput = uiState.originLongitudeInput,
                        latitudeError = uiState.originLatitudeError,
                        longitudeError = uiState.originLongitudeError,
                        onLatitudeChanged = viewModel::onOriginLatitudeChanged,
                        onLongitudeChanged = viewModel::onOriginLongitudeChanged,
                        onSetOriginClick = viewModel::setOrigin
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider()
                    Spacer(modifier = Modifier.height(16.dp))
                }

                item {
                    StopInputSection(
                        latitudeInput = uiState.stopLatitudeInput,
                        longitudeInput = uiState.stopLongitudeInput,
                        latitudeError = uiState.stopLatitudeError,
                        longitudeError = uiState.stopLongitudeError,
                        onLatitudeChanged = viewModel::onStopLatitudeChanged,
                        onLongitudeChanged = viewModel::onStopLongitudeChanged,
                        onAddClick = viewModel::addStop
                    )
                }

                uiState.stops.forEach { stop ->
                    item {
                        CoordinateItem(
                            coordinate = stop,
                            onRemove = { viewModel.removeStop(stop) },
                            modifier = Modifier.padding(top = 16.dp)
                        )
                    }
                }
            }
        }
    }

    if (showHistory) {
        HistoryBottomSheet(
            historyCoordinates = uiState.historyCoordinates,
            onDismiss = { showHistory = false },
            onDelete = viewModel::deleteFromHistory,
            onAdd = { coordinate ->
                viewModel.addStopFromHistory(coordinate)
                showHistory = false
            }
        )
    }
}
