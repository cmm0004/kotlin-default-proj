package data.repository

import data.model.Person
import data.model.Planet
import db.People
import db.Planets
import org.jetbrains.exposed.sql.insertIgnore
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction

class SwapiRepository {

    fun savePeople(people: List<Person>) {
        transaction {
            people.forEach { person ->
                People.insertIgnore {
                    it[name] = person.name
                    it[height] = person.height
                    it[mass] = person.mass
                    it[hairColor] = person.hairColor
                    it[birthYear] = person.birthYear
                    it[gender] = person.gender
                    it[homeworld] = person.homeworld
                }
            }
        }
    }

    fun savePlanets(planets: List<Planet>) {
        transaction {
            planets.forEach { planet ->
                Planets.insertIgnore {
                    it[name] = planet.name
                    it[climate] = planet.climate
                    it[terrain] = planet.terrain
                    it[population] = planet.population
                }
            }
        }
    }

    fun getAllPeople(): List<Person> = transaction {
        People.selectAll().map {
            Person(
                name = it[People.name],
                height = it[People.height],
                mass = it[People.mass],
                hairColor = it[People.hairColor],
                birthYear = it[People.birthYear],
                gender = it[People.gender],
                homeworld = it[People.homeworld],
                films = emptyList(),
            )
        }
    }

    fun getAllPlanets(): List<Planet> = transaction {
        Planets.selectAll().map {
            Planet(
                name = it[Planets.name],
                climate = it[Planets.climate],
                terrain = it[Planets.terrain],
                population = it[Planets.population],
            )
        }
    }

    fun peopleCount(): Long = transaction { People.selectAll().count() }

    fun planetsCount(): Long = transaction { Planets.selectAll().count() }
}
