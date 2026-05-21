package com.example.flightsearch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.flightsearch.ui.screens.FlightSearchScreen
import com.example.flightsearch.ui.theme.FlightsearchTheme
import com.example.flightsearch.ui.viewmodel.FlightViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val application = application as FlightSearchApp
        val viewModel: FlightViewModel by viewModels {
            FlightViewModel.Factory(
                application.database.airportDao(),
                application.userPreferencesRepository
            )
        }

        setContent {
            FlightsearchTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FlightSearchScreen(viewModel = viewModel)
                }
            }
        }
    }
}