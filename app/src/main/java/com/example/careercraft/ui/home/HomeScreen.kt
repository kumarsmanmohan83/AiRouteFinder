package com.example.careercraft.ui.home

import android.os.Bundle
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.careercraft.data.LatLng
import com.example.careercraft.utils.MapUtils.CityPicker
import com.google.android.libraries.places.api.model.Place
import timber.log.Timber

@Composable
fun HomeScreen(navController: NavController) {
//    var fromCity by remember { mutableStateOf("") }
//    var toCity by remember { mutableStateOf("") }

    //declare states for selected places of type Place
    var fromPlace by remember { mutableStateOf<Place?>(null) }
    var toPlace by remember { mutableStateOf<Place?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("CommuteSense", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(20.dp))

        CityPicker(
            label = "From City",
            selectedCity = fromPlace?.name ?: "",
            onCitySelected = {
                fromPlace = it

            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        CityPicker(
            label = "To City",
            selectedCity = toPlace?.name ?: "",
            onCitySelected = { toPlace = it }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                if (fromPlace != null && toPlace != null) {
                    val fromLatLong = LatLng(fromPlace?.latLng?.latitude ?: 0.0,fromPlace?.latLng?.longitude ?: 0.0)
                    val toLatLong = LatLng(toPlace?.latLng?.latitude ?: 0.0,toPlace?.latLng?.longitude ?: 0.0)
                    // ✅ Save to SavedStateHandle of the current entry
                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set("fromLatLong", fromLatLong)

                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set("toLatLong", toLatLong)

                    // Navigate with string params only
                    navController.navigate("results/${fromPlace?.name}/${toPlace?.name}")
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Find Route")
        }
    }
}

