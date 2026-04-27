package com.example.swapiinfo.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [
        CategoryEntity::class,
        FilmEntity::class,
        PeopleEntity::class,
        PlanetEntity::class
    ],
    version = 1
)

@TypeConverters(RoomConverters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun categoryDao(): CategoryDao
    abstract fun filmDao(): FilmDao
    abstract fun peopleDao(): PeopleDao
    abstract fun planetDao(): PlanetDao
}

