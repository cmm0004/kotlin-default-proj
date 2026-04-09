import kotlinx.coroutines.runBlocking
import network.SwapiClient

fun main() {
    println("kotlin-default-proj is running.")

    val app = AppContainer()

    // Local JSON example
    val items = app.exampleRepository.getItems()
    println("Loaded ${items.size} items from example-items.json:")
    items.forEach { println(" - ${it.id}: ${it.name}") }

    // Database setup (runs Flyway migrations)
    app.initDatabase()

    // Fetch from SWAPI and persist if the DB is empty
    app.newHttpClient().use { client ->
        runBlocking {
            seedSwapiIfEmpty(SwapiClient(client), app.swapiRepository)
        }
    }

    // Read back from DB
    println("\n--- People in DB ---")
    app.swapiRepository.getAllPeople().forEach { println(" - ${it.name} (born ${it.birthYear})") }

    println("\n--- Planets in DB ---")
    app.swapiRepository.getAllPlanets().forEach { println(" - ${it.name}: ${it.climate}, ${it.terrain}") }
}
