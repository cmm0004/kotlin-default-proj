package data.model

import com.google.gson.annotations.SerializedName

data class SwapiPage<T>(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<T>,
)

data class Person(
    val name: String,
    val height: String,
    val mass: String,
    @SerializedName("hair_color") val hairColor: String,
    @SerializedName("birth_year") val birthYear: String,
    val gender: String,
    val homeworld: String,
    val films: List<String>,
)

data class Planet(
    val name: String,
    val climate: String,
    val terrain: String,
    val population: String,
)
