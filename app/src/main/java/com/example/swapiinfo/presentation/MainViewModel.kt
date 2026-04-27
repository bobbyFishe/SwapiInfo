package com.example.swapiinfo.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.swapiinfo.domain.Category
import com.example.swapiinfo.domain.Film
import com.example.swapiinfo.domain.Person
import com.example.swapiinfo.domain.Planet
import com.example.swapiinfo.domain.StarWarsRepository
import com.example.swapiinfo.domain.usecase.GetCategoriesUseCase
import com.example.swapiinfo.domain.usecase.GetFilmsUseCase
import com.example.swapiinfo.domain.usecase.GetPeopleUseCase
import com.example.swapiinfo.domain.usecase.GetPlanetUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface UiState<out T> {
    object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
    object Empty : UiState<Nothing>
}


class MainViewModel(
    private val repository: StarWarsRepository,
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val getPeopleUseCase: GetPeopleUseCase,
    private val getFilmsUseCase: GetFilmsUseCase,
    private val getPlanetUseCase: GetPlanetUseCase
) : ViewModel() {

    private val _categoriesState = MutableStateFlow<UiState<List<Category>>>(UiState.Loading)
    val categoriesState = _categoriesState

    private val _peopleState = MutableStateFlow<UiState<List<Person>>>(UiState.Loading)
    val peopleState = _peopleState

    private val _filmsState = MutableStateFlow<UiState<List<Film>>>(UiState.Loading)
    val filmsState = _filmsState
    private val _planetState = MutableStateFlow<UiState<List<Planet>>>(UiState.Loading)
    val planetState = _planetState
    private val _selectedFilmState = MutableStateFlow<UiState<Film>>(UiState.Loading)
    val selectedFilmState = _selectedFilmState.asStateFlow()
    private val _selectedPersonState = MutableStateFlow<UiState<Person>>(UiState.Loading)
    val selectedPersonState = _selectedPersonState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    init {
        loadCategories()
    }

    val filteredPeople = combine(peopleState, _searchQuery) { state, query ->
        if (state is UiState.Success) {
            if (query.isEmpty()) state.data
            else state.data.filter { it.name.contains(query, ignoreCase = true) }
        } else emptyList()
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val filteredFilms = combine(filmsState, searchQuery) { state, query ->
        if (state is UiState.Success) {
            if (query.isEmpty()) state.data
            else state.data.filter { it.title.contains(query, ignoreCase = true) }
        } else emptyList()
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val filteredPlanets = combine(planetState, searchQuery) { state, query ->
        if (state is UiState.Success) {
            if (query.isEmpty()) state.data
            else state.data.filter { it.name.contains(query, ignoreCase = true) }
        } else emptyList()
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun loadFilmDetail(url: String) {
        viewModelScope.launch {
            _selectedFilmState.value = UiState.Loading
            try {
                val currentFilms = (filmsState.value as? UiState.Success)?.data
                val cachedFilm = currentFilms?.find { it.url == url }

                if (cachedFilm != null) {
                    _selectedFilmState.value = UiState.Success(cachedFilm)
                } else {
                    val film = repository.getFilmByUrl(url)
                    _selectedFilmState.value = UiState.Success(film)
                }
            } catch (e: Exception) {
                _selectedFilmState.value = UiState.Error("Ошибка загрузки фильма: ${e.message}")
            }
        }
    }


    fun loadPersonDetail(url: String) {
        viewModelScope.launch {
            _selectedPersonState.value = UiState.Loading
            try {
                val currentPeople = (peopleState.value as? UiState.Success)?.data
                val person = currentPeople?.find { it.url == url }

                if (person != null) {
                    _selectedPersonState.value = UiState.Success(person)
                } else {
                    val remotePerson = repository.getPersonByUrl(url)
                    _selectedPersonState.value = UiState.Success(remotePerson)
                }
            } catch (e: Exception) {
                _selectedPersonState.value = UiState.Error("Loading error")
            }
        }
    }

    fun onSearchQueryChange(newQuery: String) {
        _searchQuery.value = newQuery
    }

    fun loadCategories() {
        viewModelScope.launch {
            _categoriesState.value = UiState.Loading
            try {
                val list = getCategoriesUseCase.execute()
                _categoriesState.value =
                    if (list.isEmpty()) UiState.Empty else UiState.Success(list)
            } catch (e: Exception) {
                _categoriesState.value = UiState.Error("Error")
            }
        }
    }

    fun loadPeople() {
        if (_peopleState.value is UiState.Success) return
        _searchQuery.value = ""
        viewModelScope.launch {
            _peopleState.value = UiState.Loading
            try {
                val list = getPeopleUseCase.execute()
                _peopleState.value = if (list.isEmpty()) UiState.Empty else UiState.Success(list)
            } catch (e: Exception) {
                _peopleState.value = UiState.Error("Error characters loading")
            }
        }
    }

    fun loadFilms() {
        if (_filmsState.value is UiState.Success) return
        _searchQuery.value = ""
        viewModelScope.launch {
            _filmsState.value = UiState.Loading
            try {
                val list = getFilmsUseCase.execute()
                _filmsState.value = if (list.isEmpty()) UiState.Empty else UiState.Success(list)
            } catch (e: Exception) {
                _filmsState.value = UiState.Error("Error films loading")
            }
        }
    }

    fun loadPlanets() {
        if (_planetState.value is UiState.Success) return
        _searchQuery.value = ""
        viewModelScope.launch {
            _planetState.value = UiState.Loading
            try {
                val list = getPlanetUseCase.execute()
                _planetState.value = if (list.isEmpty()) UiState.Empty else UiState.Success(list)
            } catch (e: Exception) {
                _planetState.value = UiState.Error("Error planet loading")
            }
        }
    }

    fun getFilmNamesForPerson(person: Person): List<Pair<String, String>> {
        val allFilms = (filmsState.value as? UiState.Success)?.data ?: emptyList()
        return person.films.map { url ->
            val filmTitle = allFilms.find { it.url == url }?.title ?: "Film(_loading_...)"
            filmTitle to url
        }
    }
}

