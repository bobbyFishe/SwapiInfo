package com.example.swapiinfo.data

import com.example.swapiinfo.data.local.FilmEntity
import com.example.swapiinfo.data.local.PeopleEntity
import com.example.swapiinfo.data.local.PlanetEntity
import com.example.swapiinfo.domain.Film
import com.example.swapiinfo.domain.Person
import com.example.swapiinfo.domain.Planet

fun FilmsDTO.toEntity(): FilmEntity {
    return FilmEntity(
        url = this.url,
        title = this.title,
        episodeId = this.episodeId,
        openingCrawl = this.openingCrawl,
        director = this.director,
        producer = this.producer,
        releaseDate = this.releaseDate,
        characters = this.characters,
        planets = this.planets,
        starships = this.starships,
        vehicles = this.vehicles,
        species = this.species,
        created = this.created,
        edited = this.edited
    )
}

fun PeopleDTO.toEntity(): PeopleEntity {
    return PeopleEntity(
        url = this.url,
        name = this.name,
        height = this.height,
        mass = this.mass,
        hairColor = this.hairColor,
        skinColor = this.skinColor,
        eyeColor = this.eyeColor,
        birthYear = this.birthYear,
        gender = this.gender,
        homeworld = this.homeworld,
        films = this.films,
        species = this.species,
        vehicles = this.vehicles,
        starships = this.starships,
        created = this.created,
        edited = this.edited
    )
}

fun PlanetDTO.toEntity(): PlanetEntity {
    return PlanetEntity(
        url = this.url,
        name = this.name,
        rotationPeriod = this.rotationPeriod,
        orbitalPeriod = this.orbitalPeriod,
        diameter = this.diameter,
        gravity = this.gravity,
        climate = this.gravity,
        terrain = this.terrain,
        surfaceWater = this.surfaceWater,
        population = this.population,
        residents = this.residents,
        films = this.films,
        created = this.created,
        edited = this.edited
    )
}

fun PeopleDTO.toDomain(): Person {
    return Person(
        name = this.name,
        height = this.height,
        mass = this.mass,
        hairColor = this.hairColor,
        skinColor = this.skinColor,
        eyeColor = this.eyeColor,
        birthYear = this.birthYear,
        gender = this.gender,
        homeworld = this.homeworld,
        films = this.films,
        species = this.species,
        vehicles = this.vehicles,
        starships = this.starships,
        created = this.created,
        edited = this.edited,
        url = this.url
    )
}

fun PeopleEntity.toDomain(): Person {
    return Person(
        name = this.name,
        height = this.height,
        mass = this.mass,
        hairColor = this.hairColor,
        skinColor = this.skinColor,
        eyeColor = this.eyeColor,
        birthYear = this.birthYear,
        gender = this.gender,
        homeworld = this.homeworld,
        films = this.films,
        species = this.species,
        vehicles = this.vehicles,
        starships = this.starships,
        created = this.created,
        edited = this.edited,
        url = this.url
    )
}

fun PlanetDTO.toDomain(): Planet {
    return Planet(
        url = this.url,
        name = this.name,
        rotationPeriod = this.rotationPeriod,
        orbitalPeriod = this.orbitalPeriod,
        diameter = this.diameter,
        climate = this.gravity,
        gravity = this.gravity,
        terrain = this.terrain,
        surfaceWater = this.surfaceWater,
        population = this.population,
        residents = this.residents,
        films = this.films,
        created = this.created,
        edited = this.edited
    )
}

fun PlanetEntity.toDomain(): Planet {
    return Planet(
        name = this.name,
        rotationPeriod = this.rotationPeriod,
        orbitalPeriod = this.orbitalPeriod,
        diameter = this.diameter,
        climate = this.gravity,
        gravity = this.gravity,
        terrain = this.terrain,
        surfaceWater = this.surfaceWater,
        population = this.population,
        residents = this.residents,
        films = this.films,
        created = this.created,
        edited = this.edited,
        url = this.url
    )
}

fun FilmsDTO.toDomain(): Film {
    return Film(
        title = this.title,
        episodeId = this.episodeId,
        openingCrawl = this.openingCrawl,
        director = this.director,
        producer = this.producer,
        releaseDate = this.releaseDate,
        characters = this.characters,
        planets = this.planets,
        starships = this.starships,
        vehicles = this.vehicles,
        species = this.species,
        created = this.created,
        edited = this.edited,
        url = this.url
    )
}

fun FilmEntity.toDomain(): Film {
    return Film(
        title = this.title,
        episodeId = this.episodeId,
        openingCrawl = this.openingCrawl,
        director = this.director,
        producer = this.producer,
        releaseDate = this.releaseDate,
        characters = this.characters,
        planets = this.planets,
        starships = this.starships,
        vehicles = this.vehicles,
        species = this.species,
        created = this.created,
        edited = this.edited,
        url = this.url
    )
}