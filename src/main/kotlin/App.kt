import com.google.gson.Gson
import com.google.gson.GsonBuilder
import data.repository.ExampleRepository
import data.repository.ExampleRepositoryImpl
import data.repository.SwapiRepository
import db.DatabaseFactory
import io.ktor.client.HttpClient
import network.ApiClient
import network.SwapiClient

/**
 * Holds the application's wired-up dependencies. Construct once in [main].
 */
class AppContainer {
    val gson: Gson = GsonBuilder().serializeNulls().create()
    val exampleRepository: ExampleRepository = ExampleRepositoryImpl(gson)
    val swapiRepository: SwapiRepository = SwapiRepository()

    fun newHttpClient(): HttpClient = ApiClient.create()

    fun initDatabase() {
        DatabaseFactory.init()
    }
}

/**
 * Seeds the database from SWAPI if the relevant tables are empty.
 */
suspend fun seedSwapiIfEmpty(swapi: SwapiClient, repo: SwapiRepository) {
    if (repo.peopleCount() == 0L) {
        println("\n--- Fetching people from SWAPI ---")
        val people = swapi.getPeople().results
        repo.savePeople(people)
        println("Saved ${people.size} people to database")
    } else {
        println("\n--- People already in database, skipping fetch ---")
    }

    if (repo.planetsCount() == 0L) {
        println("\n--- Fetching planets from SWAPI ---")
        val planets = swapi.getPlanets().results
        repo.savePlanets(planets)
        println("Saved ${planets.size} planets to database")
    } else {
        println("\n--- Planets already in database, skipping fetch ---")
    }
}
