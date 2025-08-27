package com.example.careercraft.ui.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.careercraft.utils.AppState

// ----------------------------
// Dashboard Screen
// ----------------------------
@Composable
fun DashboardScreen(
    modifier: Modifier = Modifier,
    state: AppState,
    onOpenMap: () -> Unit,
    onOpenForecast: () -> Unit
) {
    val settings by state.settingsFlow.collectAsState()
    val eta by state.todayEta.collectAsState()
    val best by state.bestLeaveTime.collectAsState()
    val stress by state.stressScore.collectAsState()


    LazyColumn(modifier = modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            ElevatedCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Best time to leave today", style = MaterialTheme.typography.labelMedium)
                    Text(best, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Text("From ${settings.homeLabel} → ${settings.workLabel}")
                }
            }
        }
        item {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                StatCard(title = "Today's ETA", value = "$eta min")
                StatCard(title = "Stress", value = stress)
            }
        }
        item {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(onClick = onOpenMap, modifier = Modifier.weight(1f)) { Text("See Routes") }
                Button(onClick = onOpenForecast, modifier = Modifier.weight(1f)) { Text("Weekly Forecast") }
            }
        }
        item {
            InsightCard(
                title = "AI Insight",
                text = "Leaving before 8:10 AM usually saves ~12 minutes vs after 8:30 AM."
            )
        }
    }
}

@Composable
fun StatCard(title: String, value: String) {
    ElevatedCard(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), horizontalAlignment = Alignment.Start) {
            Text(title, style = MaterialTheme.typography.labelMedium)
            Text(value, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }
    }
}


@Composable
fun InsightCard(title: String, text: String) {
    ElevatedCard(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, fontWeight = FontWeight.SemiBold)
            Text(text)
        }
    }
}