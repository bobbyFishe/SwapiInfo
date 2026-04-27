package com.example.swapiinfo.data

import com.google.gson.annotations.SerializedName

data class FilmsDTO (
    val title: String,
    @SerializedName("episode_id") val episodeId: Int,
    @SerializedName("opening_crawl") val openingCrawl: String,
    val director: String,
    val producer: String,
    @SerializedName("release_date") val releaseDate: String,
    val characters: List<String>,
    val planets: List<String>,
    val starships: List<String>,
    val vehicles: List<String>,
    val species: List<String>,
    val created: String,
    val edited: String,
    val url: String
)
