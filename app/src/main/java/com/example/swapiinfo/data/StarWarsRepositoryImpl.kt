package com.example.swapiinfo.data

import com.example.swapiinfo.data.local.CategoryDao
import com.example.swapiinfo.data.local.CategoryEntity
import com.example.swapiinfo.data.local.FilmDao
import com.example.swapiinfo.data.local.PeopleDao
import com.example.swapiinfo.data.local.PlanetDao
import com.example.swapiinfo.data.remote.SwapiApi
import com.example.swapiinfo.domain.Category
import com.example.swapiinfo.domain.Film
import com.example.swapiinfo.domain.Person
import com.example.swapiinfo.domain.Planet
import com.example.swapiinfo.domain.StarWarsRepository

class StarWarsRepositoryImpl(
    private val api: SwapiApi,
    private val dao: CategoryDao,
    private val peopleDao: PeopleDao,
    private val filmDao: FilmDao,
    private val planetDao: PlanetDao
) : StarWarsRepository {

    override suspend fun getCategories(): List<Category> {
        return try {
            val response = api.getRootCategories()
            val entities = response.map { CategoryEntity(name = it.key, url = it.value) }

            dao.insertCategories(entities)

            dao.getAllCategories().map { Category(name = it.name, url = it.url) }
        } catch (e: Exception) {
            dao.getAllCategories().map { Category(name = it.name, url = it.url) }
        }
    }

    override suspend fun getPeople(): List<Person> {
        return try {
            val response = api.getAllPeoples()
            peopleDao.insertPeople(response.map { it.toEntity() })
            response.map { it.toDomain() }
        } catch (e: Exception) {
            peopleDao.getAllPeople().map { it.toDomain() }
        }
    }

    override suspend fun getFilms(): List<Film> {
        return try {
            val response = api.getAllFilms()
            filmDao.insertFilms(response.map { it.toEntity() })
            response.map { it.toDomain() }
        } catch (e: Exception) {
            filmDao.getAllFilms().map { it.toDomain() }
        }
    }

    override suspend fun getPlanets(): List<Planet> {
        return try {
            val response = api.getAllPlanets()
            planetDao.insertPlanets(response.map { it.toEntity() })
            response.map { it.toDomain() }
        } catch (e: Exception) {
            println("ОШИБКА СЕТИ В РЕПОЗИТОРИИ: ${e.message}")
            planetDao.getAllPlanet().map { it.toDomain() }
        }
    }

    override suspend fun getFilmByUrl(url: String): Film {
        val local = filmDao.getFilmByUrl(url)
        if (local != null) return local.toDomain()

        val remote = api.getFilmDetails(url)
        filmDao.insertFilms(listOf(remote.toEntity()))
        return remote.toDomain()
    }

    override suspend fun getPersonByUrl(url: String): Person {
        val local = peopleDao.getPeopleByUrl(url)
        if (local != null) return local.toDomain()

        val remote = api.getPeopleDetails(url)
        peopleDao.insertPeople(listOf(remote.toEntity()))
        return remote.toDomain()
    }

    override suspend fun getPlanetByUrl(url: String): Planet {
        val local = planetDao.getPlanetByUrl(url)
        if (local != null) return local.toDomain()

        val remote = api.getPlanetDetails(url)
        planetDao.insertPlanets(listOf(remote.toEntity()))
        return remote.toDomain()
    }
}


