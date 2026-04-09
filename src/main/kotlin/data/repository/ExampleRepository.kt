package data.repository

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import data.model.ExampleItem

interface ExampleRepository {
    fun getItems(): List<ExampleItem>
}

class ExampleRepositoryImpl(
    private val gson: Gson,
    private val resourcePath: String = "example-items.json",
) : ExampleRepository {
    override fun getItems(): List<ExampleItem> {
        val stream = javaClass.classLoader.getResourceAsStream(resourcePath)
            ?: error("Resource not found: $resourcePath")
        return stream.bufferedReader().use { reader ->
            val type = object : TypeToken<List<ExampleItem>>() {}.type
            gson.fromJson(reader, type)
        }
    }
}
