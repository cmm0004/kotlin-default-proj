package network

import com.google.gson.reflect.TypeToken
import data.model.Person
import data.model.Planet
import data.model.SwapiPage
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class SwapiClient(private val client: HttpClient) {

    private val baseUrl = "https://swapi.dev/api"

    suspend fun getPeople(page: Int = 1): SwapiPage<Person> =
        client.get("$baseUrl/people/?page=$page").body()

    suspend fun getPerson(id: Int): Person =
        client.get("$baseUrl/people/$id/").body()

    suspend fun getPlanets(page: Int = 1): SwapiPage<Planet> =
        client.get("$baseUrl/planets/?page=$page").body()

    suspend fun getPlanet(id: Int): Planet =
        client.get("$baseUrl/planets/$id/").body()
}
