package com.example.swapiinfo

import com.example.swapiinfo.data.FilmsDTO
import com.example.swapiinfo.data.PeopleDTO
import com.example.swapiinfo.data.remote.SwapiApi
import com.google.gson.Gson
import kotlinx.coroutines.runBlocking
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class LiveNetworkTest {
    @Test
    fun testRealApi() = runBlocking {
        // Создаем Retrofit вручную (как в AppModule)
        val api = Retrofit.Builder()
            .baseUrl("https://swapi.info")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SwapiApi::class.java)

        val categories = api.getRootCategories()
        val peopleUrl = categories["people"] ?: ""
        val allFilms = api.getAllFilms()

        val lukeUrl = "${peopleUrl}/1"
        val luke: PeopleDTO = api.getPeopleDetails(lukeUrl)
        println("Герой: $luke")
        println(allFilms.map { it.title })

        val gson = Gson()
        val g = gson.toJson(allFilms.map { it.title })
        println(g)
    }
}
