package com.example.routexlaitesttask.feature.map.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.interop.UIKitView
import com.example.routexlaitesttask.domain.model.Coordinate
import kotlinx.cinterop.ExperimentalForeignApi
import platform.CoreLocation.CLLocationCoordinate2DMake
import platform.MapKit.MKCoordinateRegionMakeWithDistance
import platform.MapKit.MKMapView
import platform.MapKit.MKPointAnnotation

@OptIn(ExperimentalForeignApi::class)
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

    val mapView = remember { MKMapView() }

    UIKitView(
        factory = {
            mapView.apply {
                val region = MKCoordinateRegionMakeWithDistance(
                    CLLocationCoordinate2DMake(origin.latitude, origin.longitude),
                    100000.0,
                    100000.0
                )
                setRegion(region, animated = false)

                val originAnnotation = MKPointAnnotation().apply {
                    setCoordinate(CLLocationCoordinate2DMake(origin.latitude, origin.longitude))
                    setTitle("Origin")
                }
                addAnnotation(originAnnotation)

                stops.forEachIndexed { index, coordinate ->
                    val annotation = MKPointAnnotation().apply {
                        setCoordinate(CLLocationCoordinate2DMake(
                            coordinate.latitude,
                            coordinate.longitude
                        ))
                        setTitle("Stop ${index + 1}")
                    }
                    addAnnotation(annotation)
                }
            }
        },
        modifier = modifier,
        update = { view ->
            view.removeAnnotations(view.annotations)

            val originAnnotation = MKPointAnnotation().apply {
                setCoordinate(CLLocationCoordinate2DMake(origin.latitude, origin.longitude))
                setTitle("Origin")
            }
            view.addAnnotation(originAnnotation)

            stops.forEachIndexed { index, coordinate ->
                val annotation = MKPointAnnotation().apply {
                    setCoordinate(CLLocationCoordinate2DMake(
                        coordinate.latitude,
                        coordinate.longitude
                    ))
                    setTitle("Stop ${index + 1}")
                }
                view.addAnnotation(annotation)
            }
        }
    )
}
