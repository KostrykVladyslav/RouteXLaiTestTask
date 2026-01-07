package com.example.routexlaitesttask.feature.map.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.routexlaitesttask.domain.model.Coordinate
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.rememberCameraPositionState
import com.google.maps.android.compose.rememberMarkerState

@Composable
actual fun MapView(
    origin: Coordinate?,
    stops: List<Coordinate>,
    modifier: Modifier
) {
    if (origin == null) {
        Box(
            modifier = modifier,
            contentAlignment = Alignment.Center
        ) {
            Text("Set origin to view map")
        }
        return
    }

    val originLatLng = LatLng(origin.latitude, origin.longitude)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(originLatLng, 10f)
    }

    LaunchedEffect(origin) {
        cameraPositionState.animate(
            CameraUpdateFactory.newLatLngZoom(originLatLng, 10f)
        )
    }

    GoogleMap(
        modifier = modifier,
        cameraPositionState = cameraPositionState
    ) {
        Marker(
            state = rememberMarkerState(position = originLatLng),
            title = "Origin"
        )

        stops.forEachIndexed { index, coordinate ->
            Marker(
                state = rememberMarkerState(
                    position = LatLng(coordinate.latitude, coordinate.longitude)
                ),
                title = "Stop ${index + 1}"
            )
        }
    }
}
