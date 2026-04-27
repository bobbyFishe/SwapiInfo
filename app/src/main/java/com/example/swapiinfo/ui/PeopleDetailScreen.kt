package com.example.swapiinfo.ui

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.swapiinfo.R
import com.example.swapiinfo.domain.FilmLink
import com.example.swapiinfo.domain.Person
import com.example.swapiinfo.presentation.MainViewModel
import com.example.swapiinfo.presentation.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PeopleDetailScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit,
    onFilmClick: (String) -> Unit
) {
    val state by viewModel.selectedPersonState.collectAsState()

    val filmsState by viewModel.filmsState.collectAsState()

    val filmLinks by remember(state, filmsState) {
        derivedStateOf {
            val person = (state as? UiState.Success)?.data
            if (person != null) {
                viewModel.getFilmNamesForPerson(person)
            } else {
                emptyList()
            }
        }
    }

    LaunchedEffect(Unit) {
        if (viewModel.filmsState.value !is UiState.Success) {
            viewModel.loadFilms()
        }
    }

    PeopleDetailContent(
        state = state,
        onBack = onBack,
        filmLinks = filmLinks.map { FilmLink(it.first, it.second) },
        onFilmClick = onFilmClick
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PeopleDetailContent(
    state: UiState<Person>,
    onBack: () -> Unit,
    filmLinks: List<FilmLink>,
    onFilmClick: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.character_details)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            when (val s = state) {
                is UiState.Loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                is UiState.Success -> {
                    val person = s.data
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        DetailCard {
                            Column {
                                Text(person.name, style = MaterialTheme.typography.headlineMedium)
                                if (person.gender != "n/a") {
                                    Text(
                                        stringResource(R.string.sex, person.gender),
                                        style = MaterialTheme.typography.titleMedium,
                                        color = Color.Gray
                                    )
                                }
                            }
                        }

                        DetailCard {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                InfoRow(
                                    label = stringResource(R.string.height),
                                    value = person.height
                                )
                                InfoRow(
                                    label = stringResource(R.string.weight),
                                    value = person.mass
                                )
                                InfoRow(
                                    label = stringResource(R.string.year_of_birth),
                                    value = person.birthYear
                                )
                            }
                        }

                        DetailCard {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                InfoRow(
                                    label = stringResource(R.string.eye_color),
                                    value = person.eyeColor
                                )
                                InfoRow(
                                    label = stringResource(R.string.hair_color),
                                    value = person.hairColor
                                )
                                InfoRow(
                                    label = stringResource(R.string.skin_color),
                                    value = person.skinColor
                                )
                            }
                        }

                        DetailCard {
                            Column {
                                Text(
                                    stringResource(R.string.appears_films),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(Modifier.height(8.dp))

                                filmLinks.forEach { (title, url) ->
                                    Text(
                                        text = "🎬 $title",
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { onFilmClick(url) }
                                            .padding(vertical = 6.dp),
                                        color = MaterialTheme.colorScheme.tertiary,
                                        style = MaterialTheme.typography.bodyMedium,
                                        textDecoration = TextDecoration.Underline
                                    )
                                }
                            }
                        }
                    }
                }

                is UiState.Error -> Text(s.message, Modifier.align(Alignment.Center))
                else -> {}
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PeopleDetailPreview() {
    val mockPerson = Person(
        name = "Luke Skywalker",
        height = "172",
        mass = "77",
        hairColor = "blond",
        skinColor = "fair",
        eyeColor = "blue",
        birthYear = "19BBY",
        gender = "male",
        homeworld = "Tatooine",
        films = listOf("A New Hope", "Empire Strikes Back"),
        species = emptyList(),
        vehicles = emptyList(),
        starships = emptyList(),
        created = "",
        edited = "",
        url = ""
    )

    MaterialTheme {
        PeopleDetailContent(
            state = UiState.Success(mockPerson),
            onBack = {},
            filmLinks = listOf(),
            onFilmClick = {}
        )
    }
}
