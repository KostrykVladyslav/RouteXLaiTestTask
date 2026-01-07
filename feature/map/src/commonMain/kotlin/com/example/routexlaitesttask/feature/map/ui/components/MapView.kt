package com.example.routexlaitesttask.feature.map.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.routexlaitesttask.domain.model.Coordinate

@Composable
expect fun MapView(
    origin: Coordinate?,
    stops: List<Coordinate>,
    modifier: Modifier = Modifier
)
