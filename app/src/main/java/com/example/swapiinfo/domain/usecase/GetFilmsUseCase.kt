package com.example.swapiinfo.domain.usecase

import com.example.swapiinfo.domain.Film
import com.example.swapiinfo.domain.StarWarsRepository

class GetFilmsUseCase(private val repository: StarWarsRepository) {
    suspend fun execute(): List<Film> {
        return repository.getFilms()
    }
}