package core

import data.repository.SwapiRepository

/**
 * Business logic for analyzing the SWAPI people dataset.
 */
class PeopleAnalytics(private val repository: SwapiRepository) {

    /**
     * Returns a map of hair color -> number of people with that hair color,
     * sorted from most to least common. Hair colors are normalized to lowercase
     * and trimmed; "none" and "n/a" are excluded.
     */
    fun countByHairColor(): Map<String, Int> {
        return repository.getAllPeople()
            .map { it.hairColor.trim().lowercase() }
            .filter { it.isNotEmpty() && it != "none" && it != "n/a" }
            .groupingBy { it }
            .eachCount()
            .toList()
            .sortedByDescending { (_, count) -> count }
            .toMap()
    }

    /**
     * Returns the most common hair color in the dataset, or null if there are
     * no people with a recognizable hair color.
     */
    fun mostCommonHairColor(): String? = countByHairColor().keys.firstOrNull()
}
