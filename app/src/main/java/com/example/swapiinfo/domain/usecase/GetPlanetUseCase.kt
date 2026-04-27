package com.example.swapiinfo.domain.usecase

import com.example.swapiinfo.domain.Planet
import com.example.swapiinfo.domain.StarWarsRepository

class GetPlanetUseCase(private val repository: StarWarsRepository) {
    suspend fun execute(): List<Planet> {
        return repository.getPlanets()
    }
}