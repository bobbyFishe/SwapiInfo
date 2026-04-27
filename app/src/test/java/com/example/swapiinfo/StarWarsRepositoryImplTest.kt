import com.example.swapiinfo.data.PeopleDTO
import com.example.swapiinfo.data.StarWarsRepositoryImpl
import com.example.swapiinfo.data.local.CategoryDao
import com.example.swapiinfo.data.local.FilmDao
import com.example.swapiinfo.data.local.PeopleDao
import com.example.swapiinfo.data.remote.SwapiApi
import com.example.swapiinfo.data.toEntity
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Test

class StarWarsRepositoryImplTest {
    private val api = mockk<SwapiApi>()
    private val categoryDao = mockk<CategoryDao>(relaxed = true)
    private val peopleDao = mockk<PeopleDao>(relaxed = true)
    private val filmDao = mockk<FilmDao>(relaxed = true)
    private val repository = StarWarsRepositoryImpl(api, categoryDao, peopleDao, filmDao)

    @Test
    fun `should fetch people from network and save to database`() = runBlocking {
        val fakePeople = listOf(createFakePerson("Luke", "url1"))

        coEvery { api.getAllPeoples() } returns fakePeople

        val result = repository.getPeople()

        assert(result[0].name == "Luke")

        coVerify { peopleDao.insertPeople(any()) }
    }

    @Test
    fun `should fetch people from database when network fails`() = runBlocking {
        coEvery { api.getAllPeoples() } throws Exception("No internet")

        val cachedPeople = listOf(createFakePerson("Luke", "url1")).map { it.toEntity() }
        coEvery { peopleDao.getAllPeople() } returns cachedPeople

        val result = repository.getPeople()
        println(result)
        assert(result[0].name == "Luke")
    }
}

private fun createFakePerson(name: String, url: String) = PeopleDTO(
    name = name,
    url = url,
    height = "170",
    mass = "70",
    hairColor = "none",
    skinColor = "none",
    eyeColor = "none",
    birthYear = "unknown",
    gender = "n/a",
    homeworld = "",
    films = listOf("https://swapi.info", "https://swapi.info"),
    species = emptyList(),
    vehicles = emptyList(),
    starships = emptyList(),
    created = "",
    edited = ""
)

