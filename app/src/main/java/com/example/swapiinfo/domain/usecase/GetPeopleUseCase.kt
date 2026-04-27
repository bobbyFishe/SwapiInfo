package com.example.swapiinfo.domain.usecase

import com.example.swapiinfo.domain.Person
import com.example.swapiinfo.domain.StarWarsRepository

class GetPeopleUseCase(private val repository: StarWarsRepository) {
    suspend fun execute(): List<Person> {
        return repository.getPeople()
    }
}