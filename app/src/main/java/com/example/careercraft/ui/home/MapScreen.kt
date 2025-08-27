package com.example.careercraft.ui.home

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.careercraft.utils.AppState

// ----------------------------
// Map Screen
// ----------------------------
@Composable
fun MapScreen(modifier: Modifier = Modifier, state: AppState) {
    val ctx = LocalContext.current
    val routes by state.routes.collectAsState()


    Column(modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Suggested routes", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.weight(1f)) {
            items(routes) { r ->
                ElevatedCard(Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column(Modifier.weight(1f)) {
                            Text(r.name, fontWeight = FontWeight.SemiBold)
                            Text("ETA ${r.etaMin} min • ${r.distanceKm} km • ${r.mode}")
                        }
                        Button(onClick = {
// Deep link to Google Maps navigation — replace with lat/lng for real use
                            val uri = Uri.parse("google.navigation:q=" + Uri.encode("${r.name} route"))
                            val intent = Intent(Intent.ACTION_VIEW, uri).apply { setPackage("com.google.android.apps.maps") }
                            ctx.startActivity(intent)
                        }) { Text("Navigate") }
                    }
                }
            }
        }
        Button(onClick = { state.recalcPredictions() }, modifier = Modifier.fillMaxWidth()) {
            Text("Refresh Predictions (Simulated)")
        }
    }
}