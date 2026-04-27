package com.example.swapiinfo.domain

interface StarWarsRepository {
    suspend fun getCategories(): List<Category>
    suspend fun getPeople(): List<Person>
    suspend fun getFilms(): List<Film>
    suspend fun getPlanets(): List<Planet>
    suspend fun getFilmByUrl(url: String): Film
    suspend fun getPersonByUrl(url: String): Person
    suspend fun getPlanetByUrl(url: String): Planet
}
