package db

import org.jetbrains.exposed.sql.Table

object People : Table("people") {
    val id = integer("id").autoIncrement()
    val name = varchar("name", 255)
    val height = varchar("height", 50)
    val mass = varchar("mass", 50)
    val hairColor = varchar("hair_color", 100)
    val birthYear = varchar("birth_year", 50)
    val gender = varchar("gender", 50)
    val homeworld = varchar("homeworld", 255)

    override val primaryKey = PrimaryKey(id)
}

object Planets : Table("planets") {
    val id = integer("id").autoIncrement()
    val name = varchar("name", 255)
    val climate = varchar("climate", 255)
    val terrain = varchar("terrain", 255)
    val population = varchar("population", 255)

    override val primaryKey = PrimaryKey(id)
}
