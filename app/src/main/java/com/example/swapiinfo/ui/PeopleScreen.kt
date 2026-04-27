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
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.swapiinfo.R
import com.example.swapiinfo.domain.Person
import com.example.swapiinfo.presentation.MainViewModel
import com.example.swapiinfo.presentation.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PeopleScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit,
    onPersonClick: (Person) -> Unit
) {
    val state by viewModel.peopleState.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val people by viewModel.filteredPeople.collectAsState()

    PeopleScreenContent(
        state = state,
        searchQuery = searchQuery,
        people = people,
        onBack = onBack,
        onPersonClick = onPersonClick,
        onSearchChange = { viewModel.onSearchQueryChange(it) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PeopleScreenContent(
    state: UiState<List<Person>>,
    searchQuery: String,
    people: List<Person>,
    onBack: () -> Unit,
    onPersonClick: (Person) -> Unit,
    onSearchChange: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.characters)) },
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
            SearchBar(
                query = searchQuery,
                onQueryChange = { onSearchChange(it) }
            )
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                when (val s = state) {
                    is UiState.Loading -> CircularProgressIndicator()
                    is UiState.Error -> Text(text = s.message, color = Color.Red)
                    is UiState.Empty -> Text(stringResource(R.string.categories_no_found))
                    is UiState.Success -> {
                        LazyColumn(modifier = Modifier.fillMaxSize()) {
                            items(people) { person ->
                                PersonCard(person = person, onClick = { onPersonClick(person) })
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PersonCard(person: Person, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = person.name,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                InfoItem(label = "H:", value = person.height, modifier = Modifier.weight(1f))
                InfoItem(label = "M:", value = person.mass, modifier = Modifier.weight(1f))
                InfoItem(label = "Hair:", value = person.hairColor, modifier = Modifier.weight(1f))
                InfoItem(label = "Eyes:", value = person.eyeColor, modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun InfoItem(
    label: String,
    value: String,
    modifier: Modifier = Modifier.width(80.dp)
) {
    Column(modifier = modifier) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = Color.Gray,
            maxLines = 1
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            softWrap = true,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}


@Preview(showBackground = true)
@Composable
fun InfoItemPreview() {
    val fakePerson = Person(
        name = "Luke Skywalker",
        height = "172",
        mass = "77",
        hairColor = "Blond",
        skinColor = "Fair",
        eyeColor = "Blue",
        birthYear = "19BBY",
        gender = "Male",
        homeworld = "",
        films = emptyList(),
        species = emptyList(),
        vehicles = emptyList(),
        starships = emptyList(),
        created = "",
        edited = "",
        url = ""
    )
    PeopleScreenContent(
        state = UiState.Success(listOf(fakePerson, fakePerson)),
        searchQuery = "",
        people = listOf(fakePerson, fakePerson),
        onBack = {},
        onPersonClick = {},
        onSearchChange = {}
    )
}

@Preview(showBackground = true)
@Composable
fun PersonCardPreview() {
    val fakePerson = Person(
        name = "Luke Skywalker",
        height = "172",
        mass = "77",
        hairColor = "Blond",
        skinColor = "Fair",
        eyeColor = "Blue",
        birthYear = "19BBY",
        gender = "Male",
        homeworld = "",
        films = emptyList(),
        species = emptyList(),
        vehicles = emptyList(),
        starships = emptyList(),
        created = "",
        edited = "",
        url = ""
    )
    PersonCard(
        person = fakePerson,
        onClick = {}
    )
}
