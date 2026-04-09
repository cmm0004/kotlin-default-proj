package data.repository

import data.model.ExampleItem
import io.ktor.client.HttpClient

interface ExampleRepository {
    suspend fun getItems(): List<ExampleItem>
}

class ExampleRepositoryImpl(
    private val client: HttpClient,
) : ExampleRepository {
    override suspend fun getItems(): List<ExampleItem> {
        // TODO: replace with real endpoint
        return emptyList()
    }
}
