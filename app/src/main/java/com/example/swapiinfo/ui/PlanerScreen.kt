package com.example.swapiinfo.ui

import InfoItem
import SearchBar
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.swapiinfo.domain.Planet
import com.example.swapiinfo.presentation.MainViewModel
import com.example.swapiinfo.presentation.UiState

@Composable
fun PlanetScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit
) {
    val state by viewModel.planetState.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val planets by viewModel.filteredPlanets.collectAsState()

    PlanetScreenContent(
        state = state,
        searchQuery = searchQuery,
        planets = planets,
        onBack = onBack,
        onSearchChange = { viewModel.onSearchQueryChange(it) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlanetScreenContent(
    state: UiState<List<Planet>>,
    searchQuery: String,
    planets: List<Planet>,
    onBack: () -> Unit,
    onSearchChange: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Planets") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            SearchBar(query = searchQuery, onQueryChange = onSearchChange)

            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                when (state) {
                    is UiState.Loading -> CircularProgressIndicator()
                    is UiState.Error -> Text(text = state.message, color = Color.Red)
                    is UiState.Empty -> Text("No planets found")
                    is UiState.Success -> {
                        LazyColumn(modifier = Modifier.fillMaxSize()) {
                            items(planets) { planet ->
                                PlanetCard(planet = planet, onClick = { /* Детали позже */ })
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PlanetCard(planet: Planet, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = planet.name,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.tertiary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                InfoItem(label = "Climate:", value = planet.climate, modifier = Modifier.weight(1f))
                InfoItem(
                    label = "Terrain:",
                    value = planet.terrain.split(",").first(),
                    modifier = Modifier.weight(1f)
                )
                InfoItem(
                    label = "Population:",
                    value = planet.population,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
