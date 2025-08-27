package com.example.careercraft.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.careercraft.data.Settings
import com.example.careercraft.data.TransportMode
import com.example.careercraft.utils.AppState
import kotlinx.coroutines.launch

// ----------------------------
// Onboarding Screen
// ----------------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingScreen(state: AppState, onDone: () -> Unit) {
    val scope = rememberCoroutineScope()
    var home by remember { mutableStateOf("") }
    var work by remember { mutableStateOf("") }
    val modes = remember { mutableStateListOf(TransportMode.Car) }
    val canContinue = home.isNotBlank() && work.isNotBlank()


    Scaffold(
        topBar = { TopAppBar(title = { Text("Welcome") }) }
    ) { inner ->
        Column(
            modifier = Modifier.padding(inner).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Set up your daily commute", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
            OutlinedTextField(value = home, onValueChange = { home = it }, label = { Text("Home label or address") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = work, onValueChange = { work = it }, label = { Text("Work label or address") }, modifier = Modifier.fillMaxWidth())
            Text("Preferred modes", fontWeight = FontWeight.Medium)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                TransportMode.values().forEach { mode ->
                    FilterChip(
                        selected = modes.contains(mode),
                        onClick = {
                            if (modes.contains(mode)) modes.remove(mode) else modes.add(mode)
                        },
                        label = { Text(mode.name) }
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = {
                    scope.launch {
                        state.updateSettings(Settings(home, work, modes.toSet()))
                        state.recalcPredictions()
                        onDone()
                    }
                },
                enabled = canContinue,
                modifier = Modifier.fillMaxWidth()
            ) { Text("Continue") }
        }
    }
}