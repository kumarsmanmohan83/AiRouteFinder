package com.example.careercraft

import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.careercraft.data.LatLng
import com.example.careercraft.data.Screen
import com.example.careercraft.ui.dashboard.DashboardScreen
import com.example.careercraft.ui.home.CommuteResultScreen
import com.example.careercraft.ui.home.ForecastScreen
import com.example.careercraft.ui.home.HomeScreen
import com.example.careercraft.ui.home.MapScreen
import com.example.careercraft.ui.home.OnboardingScreen
import com.example.careercraft.ui.home.ResultScreen
import com.example.careercraft.utils.AppState
import com.example.careercraft.utils.Constant
import com.google.android.libraries.places.api.Places
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.HiltAndroidApp

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (!Places.isInitialized()) {
            Places.initialize(applicationContext, Constant.GOOGLE_PLACES_API_KEY)
        }

        setContent {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = "home") {
                composable("home") { HomeScreen(navController) }
                composable("results/{from}/{to}") { backStackEntry ->
                    val from = backStackEntry.arguments?.getString("from") ?: ""
                    val to = backStackEntry.arguments?.getString("to") ?: ""

                    val fromLatLng = navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.get<LatLng>("fromLatLong") ?: LatLng(0.0, 0.0)

                    val toLatLng = navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.get<LatLng>("toLatLong") ?: LatLng(0.0, 0.0)

                    CommuteResultScreen(from,to,fromLatLng,toLatLng)
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class, ExperimentalAnimationApi::class)
@Composable
fun CommuteSenseApp() {
    val nav = rememberNavController()
    val appState = remember { AppState() }


    val startDest =
        if (appState.settingsFlow.collectAsState().value.isConfigured) Screen.Dashboard.route else Screen.Onboarding.route


    MaterialTheme(colorScheme = lightColorScheme()) {
        NavHost(
            navController = nav,
            startDestination = startDest
        ) {
            composable(Screen.Onboarding.route) {
                OnboardingScreen(
                    state = appState,
                    onDone = {
                        appState.markConfigured()
                        nav.navigate(Screen.Dashboard.route) {
                            popUpTo(Screen.Onboarding.route) { inclusive = true }
                        }
                    }
                )
            }
            composable(Screen.Dashboard.route) {
                Scaffold(
                    topBar = { TopAppBar(title = { Text(Screen.Dashboard.title) }) }
                ) { inner ->
                    DashboardScreen(
                        modifier = Modifier.padding(inner),
                        state = appState,
                        onOpenMap = { nav.navigate(Screen.Map.route) },
                        onOpenForecast = { nav.navigate(Screen.Forecast.route) }
                    )
                }
            }
            composable(Screen.Map.route) {
                Scaffold(
                    topBar = {
                        TopAppBar(title = { Text(Screen.Map.title) }, navigationIcon = {
                            TextButton(onClick = { nav.popBackStack() }) { Text("Back") }
                        })
                    }
                ) { inner ->
                    MapScreen(Modifier.padding(inner), appState)
                }
            }
            composable(Screen.Forecast.route) {
                Scaffold(
                    topBar = {
                        TopAppBar(title = { Text(Screen.Forecast.title) }, navigationIcon = {
                            TextButton(onClick = { nav.popBackStack() }) { Text("Back") }
                        })
                    }
                ) { inner ->
                    ForecastScreen(Modifier.padding(inner), appState)
                }
            }
        }
    }
}
