package core

import data.model.Person
import data.repository.SwapiRepository
import io.kotest.matchers.shouldBe
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.Test

class PeopleAnalyticsTest {

    private fun person(name: String, hairColor: String): Person = Person(
        name = name,
        height = "0",
        mass = "0",
        hairColor = hairColor,
        birthYear = "unknown",
        gender = "unknown",
        homeworld = "unknown",
        films = emptyList(),
    )

    @Test
    fun `countByHairColor groups people and sorts by frequency`() {
        val repo = mockk<SwapiRepository>()
        every { repo.getAllPeople() } returns listOf(
            person("Luke", "blond"),
            person("Leia", "brown"),
            person("Han", "brown"),
            person("Obi-Wan", "auburn, white"),
            person("Yoda", "white"),
            person("Rey", "brown"),
        )

        val result = PeopleAnalytics(repo).countByHairColor()

        result shouldBe mapOf(
            "brown" to 3,
            "blond" to 1,
            "auburn, white" to 1,
            "white" to 1,
        )
        verify(exactly = 1) { repo.getAllPeople() }
    }

    @Test
    fun `countByHairColor normalizes case and whitespace`() {
        val repo = mockk<SwapiRepository>()
        every { repo.getAllPeople() } returns listOf(
            person("A", "Brown"),
            person("B", " brown "),
            person("C", "BROWN"),
        )

        PeopleAnalytics(repo).countByHairColor() shouldBe mapOf("brown" to 3)
    }

    @Test
    fun `countByHairColor excludes none and n slash a`() {
        val repo = mockk<SwapiRepository>()
        every { repo.getAllPeople() } returns listOf(
            person("Droid1", "n/a"),
            person("Droid2", "none"),
            person("Vader", "black"),
        )

        PeopleAnalytics(repo).countByHairColor() shouldBe mapOf("black" to 1)
    }

    @Test
    fun `mostCommonHairColor returns the top entry`() {
        val repo = mockk<SwapiRepository>()
        every { repo.getAllPeople() } returns listOf(
            person("A", "brown"),
            person("B", "brown"),
            person("C", "blond"),
        )

        PeopleAnalytics(repo).mostCommonHairColor() shouldBe "brown"
    }

    @Test
    fun `mostCommonHairColor returns null when nobody has a hair color`() {
        val repo = mockk<SwapiRepository>()
        every { repo.getAllPeople() } returns listOf(
            person("Droid1", "none"),
            person("Droid2", "n/a"),
        )

        PeopleAnalytics(repo).mostCommonHairColor() shouldBe null
    }
}
