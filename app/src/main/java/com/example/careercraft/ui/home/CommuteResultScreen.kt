package com.example.careercraft.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.careercraft.data.CommuteOption
import com.example.careercraft.data.LatLng
import com.example.careercraft.data.Route
import com.example.careercraft.data.RouteResponse
import com.example.careercraft.utils.DataUtils.formatDistance
import com.example.careercraft.utils.DataUtils.formatDuration
import com.example.careercraft.viewmodel.CommuteViewModel
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.Marker
import com.google.android.libraries.places.api.model.Place
import com.google.maps.android.PolyUtil
import com.google.maps.android.compose.CameraPositionState
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState
import com.google.maps.android.compose.rememberMarkerState


//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun CommuteResultScreen(
//    from: String,
//    to: String,
//    origin: LatLng,
//    destination: LatLng,
//    viewModel: CommuteViewModel = viewModel()
//) {
//    val routeState by viewModel.routeState.observeAsState()
//    val loading by viewModel.loading.observeAsState(false)
//    val error by viewModel.error.observeAsState()
//
//    var selectedMode by remember { mutableStateOf("DRIVE") }
//
//    // 🔄 Trigger API call whenever mode changes
//    LaunchedEffect(selectedMode) {
//        viewModel.getRoute(LatLng(17.448940, 78.369567),
//            LatLng(17.273959851642065, 78.65430114892693), selectedMode)
//    }
//
//
//    Scaffold(
//        topBar = {
//            CenterAlignedTopAppBar(
//                title = { Text("Commute Results", fontWeight = FontWeight.Bold) }
//            )
//        }
//    ) { paddingValues ->
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(paddingValues)
//                .padding(16.dp),
//            verticalArrangement = Arrangement.spacedBy(16.dp)
//        ) {
//            // 🔹 From & To details
//            Card(
//                shape = RoundedCornerShape(16.dp),
//                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)),
//                modifier = Modifier.fillMaxWidth()
//            ) {
//                Column(Modifier.padding(16.dp)) {
//                    Text("From", fontSize = 12.sp, color = Color.Gray)
//                    Text(from, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
//                    Spacer(Modifier.height(8.dp))
//                    Text("To", fontSize = 12.sp, color = Color.Gray)
//                    Text(to, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
//                }
//            }
//
//            // 🔹 Travel Mode Selector
//            Card(
//                shape = RoundedCornerShape(16.dp),
//                colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F8E9)),
//                modifier = Modifier.fillMaxWidth()
//            ) {
//                Column(Modifier.padding(16.dp)) {
//                    Text("Travel Mode", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
//                    Spacer(Modifier.height(12.dp))
//                    Row(
//                        horizontalArrangement = Arrangement.SpaceEvenly,
//                        modifier = Modifier.fillMaxWidth()
//                    ) {
//                        val modes = listOf(
//                            "DRIVE" to "🚗",
//                            "WALK" to "🚶",
//                            "TRANSIT" to "🚆",
//                            "BICYCLE" to "🚴"
//                        )
//                        modes.forEach { (mode, emoji) ->
//                            AssistChip(
//                                onClick = { selectedMode = mode },
//                                label = { Text(emoji) },
//                                colors = AssistChipDefaults.assistChipColors(
//                                    containerColor = if (selectedMode == mode) Color(0xFF64B5F6) else Color.LightGray,
//                                    labelColor = Color.Black
//                                )
//                            )
//                        }
//                    }
//                }
//            }
//
//            // 🔹 Route Info
//            Card(
//                shape = RoundedCornerShape(16.dp),
//                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
//                modifier = Modifier.fillMaxWidth()
//            ) {
//                Column(
//                    modifier = Modifier
//                        .padding(16.dp)
//                        .fillMaxWidth(),
//                    horizontalAlignment = Alignment.CenterHorizontally
//                ) {
//                    Text("Route Details", fontWeight = FontWeight.Bold, fontSize = 16.sp)
//
//                    if (routeState == null) {
//                        Spacer(Modifier.height(16.dp))
//                        CircularProgressIndicator()
//                    } else {
//                        val leg = routeState?.routes?.firstOrNull()?.legs?.firstOrNull()
//                        Spacer(Modifier.height(12.dp))
//                        Text(
//                            "Distance: ${formatDistance(leg?.distanceMeters)}",
//                            fontSize = 14.sp,
//                            fontWeight = FontWeight.Medium
//                        )
//                        Text(
//                            "Duration: ${formatDuration(leg?.duration)}",
//                            fontSize = 14.sp,
//                            fontWeight = FontWeight.Medium
//                        )
//                        Text(
//                            "Mode: $selectedMode",
//                            fontSize = 14.sp,
//                            fontWeight = FontWeight.Medium
//                        )
//                    }
//                }
//            }
//        }
//    }
//}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommuteResultScreen(
    from: String,
    to: String,
    origin: LatLng,
    destination: LatLng,
    viewModel: CommuteViewModel = viewModel()
) {
    var selectedMode by remember { mutableStateOf("DRIVE") }

    // Trigger API call whenever mode changes
    LaunchedEffect(selectedMode, origin, destination) {
        viewModel.getRoute(origin, destination, selectedMode)
    }

    val routeResponse by viewModel.routeState.observeAsState()
    val loading by viewModel.loading.observeAsState(false)
    val error by viewModel.error.observeAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Commute Results", fontWeight = androidx.compose.ui.text.font.FontWeight.Bold) }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // From / To Info
            Card(
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("From", fontSize = 12.sp, color = Color.Gray)
                    Text(from, fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold, fontSize = 16.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("To", fontSize = 12.sp, color = Color.Gray)
                    Text(to, fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold, fontSize = 16.sp)
                }
            }

            // Travel Mode Selector
            Card(
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F8E9)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("Travel Mode", fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold, fontSize = 14.sp)
                    Spacer(Modifier.height(12.dp))
                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        val modes = listOf(
                            "DRIVE" to "🚗",
                            "WALK" to "🚶",
                            "TRANSIT" to "🚆",
                            "BICYCLE" to "🚴"
                        )
                        modes.forEach { (mode, emoji) ->
                            AssistChip(
                                onClick = { selectedMode = mode },
                                label = { Text(emoji) },
                                colors = AssistChipDefaults.assistChipColors(
                                    containerColor = if (selectedMode == mode) Color(0xFF64B5F6) else Color.LightGray,
                                    labelColor = Color.Black
                                )
                            )
                        }
                    }
                }
            }

            // Routes / Loading / Error
            when {
                loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
                error != null -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(error ?: "Unknown error", color = MaterialTheme.colorScheme.error)
                }
                routeResponse != null -> {
                    //RouteList(routeResponse!!)
                    val route = routeResponse!!.routes?.firstOrNull()
                    if (route != null) {
                        RouteWithMap(route, origin, destination)
                    } else {
                        Text("No routes found")
                    }
                }
                else -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No routes found. Please search.")
                }
            }
        }
    }
}

@Composable
fun RouteList(routeResponse: RouteResponse) {
    val routes = routeResponse.routes
    if (routes?.isEmpty() == true) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No travel options found")
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(routes?.size ?: 0) { route ->
                RouteCard(routes?.get(route))
            }
        }
    }
}

@Composable
fun RouteWithMap(route: Route, origin: LatLng, destination: LatLng) {
    val polylinePoints = remember(route.polyline?.encodedPolyline) {
        route.polyline?.encodedPolyline?.let { PolyUtil.decode(it) } ?: emptyList()
    }

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(com.google.android.gms.maps.model.LatLng(origin.latitude,origin.longitude), 12f)
    }


    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Show distance & duration
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(6.dp)
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("🚗 Travel Option", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                Text("Distance: ${formatDistance(route.distanceMeters)}", style = MaterialTheme.typography.bodyMedium)
                Text("Duration: ${formatDuration(route.duration)}", style = MaterialTheme.typography.bodyMedium)
            }
        }

        // Google Map with polyline
        GoogleMap(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp),
            cameraPositionState = cameraPositionState
        ) {
            Marker(
                state = rememberMarkerState(position = com.google.android.gms.maps.model.LatLng(origin.latitude,origin.longitude)),
                title = "Origin"
            )
            Marker(
                state = rememberMarkerState(position = com.google.android.gms.maps.model.LatLng(destination.latitude,destination.longitude)),
                title = "Destination"
            )

            if (polylinePoints.isNotEmpty()) {
                Polyline(
                    points = polylinePoints,
                    color = Color.Blue,
                    width = 8f
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RouteCard(route: Route?) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("🚗 Travel Option", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            Text("Distance: ${formatDistance(route?.distanceMeters)}", style = MaterialTheme.typography.bodyMedium)
            Text("Duration: ${formatDuration(route?.duration)}", style = MaterialTheme.typography.bodyMedium)
            if (!route?.polyline?.encodedPolyline.isNullOrEmpty()) {
                Spacer(Modifier.height(8.dp))
                Text("Polyline available ✅", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}
