package com.example.careercraft.ui.home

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
import com.example.careercraft.utils.MapUtils.CityPicker

@Composable
fun HomeScreen(navController: NavController) {
    var fromCity by remember { mutableStateOf("") }
    var toCity by remember { mutableStateOf("") }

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
            selectedCity = fromCity,
            onCitySelected = { fromCity = it }
        )

        Spacer(modifier = Modifier.height(12.dp))

        CityPicker(
            label = "To City",
            selectedCity = toCity,
            onCitySelected = { toCity = it }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                if (fromCity.isNotEmpty() && toCity.isNotEmpty()) {
                    navController.navigate("results/$fromCity/$toCity")
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Find Route")
        }
    }
}

