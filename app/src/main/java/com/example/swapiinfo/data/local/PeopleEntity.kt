package com.example.swapiinfo.data.local

import androidx.room.Dao
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import com.google.gson.annotations.SerializedName

@Entity(tableName = "people")
data class PeopleEntity(
    @PrimaryKey val url: String,
    val name: String,
    val height: String,
    val mass: String,
    val hairColor: String,
    val skinColor: String,
    val eyeColor: String,
    val birthYear: String,
    val gender: String,
    val homeworld: String,
    val films: List<String>,
    val species: List<String>,
    val vehicles: List<String>,
    val starships: List<String>,
    val created: String,
    val edited: String
)
@Dao
interface PeopleDao {
    @Query("SELECT * FROM people")
    suspend fun getAllPeople(): List<PeopleEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPeople(people: List<PeopleEntity>)

    @Query("SELECT * FROM people WHERE url = :url")
    suspend fun getPeopleByUrl(url: String): PeopleEntity?
}
