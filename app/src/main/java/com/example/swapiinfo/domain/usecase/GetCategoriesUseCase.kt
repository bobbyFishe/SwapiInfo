package com.example.swapiinfo.domain.usecase

import com.example.swapiinfo.domain.Category
import com.example.swapiinfo.domain.StarWarsRepository

class GetCategoriesUseCase(private val repository: StarWarsRepository) {
    suspend fun execute(): List<Category> {
        return repository.getCategories()
    }
}