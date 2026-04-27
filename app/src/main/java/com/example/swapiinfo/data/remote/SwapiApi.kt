package com.example.swapiinfo.data.remote
import com.example.swapiinfo.data.FilmsDTO
import com.example.swapiinfo.data.PeopleDTO
import com.example.swapiinfo.data.PlanetDTO
import retrofit2.http.GET
import retrofit2.http.Url

interface SwapiApi {
    @GET("api/")
    suspend fun getRootCategories(): Map<String, String>

    @GET("api/people")
    suspend fun getAllPeoples(): List<PeopleDTO>

    @GET("api/films")
    suspend fun getAllFilms(): List<FilmsDTO>

    @GET("api/planets")
    suspend fun getAllPlanets(): List<PlanetDTO>

    @GET
    suspend fun getPeopleDetails(@Url url: String): PeopleDTO
    @GET
    suspend fun getFilmDetails(@Url url: String): FilmsDTO

    @GET
    suspend fun getPlanetDetails(@Url url: String): PlanetDTO
}