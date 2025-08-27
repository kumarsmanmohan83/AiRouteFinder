package com.example.careercraft.utils

import android.app.Activity
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.google.android.libraries.places.api.model.Place
import com.google.android.libraries.places.widget.Autocomplete
import com.google.android.libraries.places.widget.AutocompleteActivity
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode

object MapUtils {
    @Composable
    fun CityPicker(
        label: String,
        selectedCity: String,
        onCitySelected: (String) -> Unit
    ) {
        val context = LocalContext.current
        val activity = context as ComponentActivity

        val launcher = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.StartActivityForResult()
        ) { result ->
            if (result.resultCode == Activity.RESULT_OK && result.data != null) {
                val place = Autocomplete.getPlaceFromIntent(result.data!!)
                onCitySelected(place.name ?: "")
            } else if (result.resultCode == AutocompleteActivity.RESULT_ERROR) {
                val status = Autocomplete.getStatusFromIntent(result.data!!)
                Log.e("Places", "Error: ${status.statusMessage}")
            }
        }

        OutlinedTextField(
            value = selectedCity,
            onValueChange = {},
            label = { Text(label) },
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    try {
                        val fields = listOf(Place.Field.ID, Place.Field.NAME, Place.Field.ADDRESS)
                        val intent = Autocomplete.IntentBuilder(
                            AutocompleteActivityMode.FULLSCREEN, // 👈 try FULLSCREEN instead of OVERLAY
                            fields
                        ).build(context)
                        launcher.launch(intent)
                    } catch (e: Exception) {
                        Log.e("Places", "Autocomplete launch failed", e)
                    }
                },
            readOnly = true
        )
    }


}