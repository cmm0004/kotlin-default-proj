package db

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.flywaydb.core.Flyway
import org.jetbrains.exposed.sql.Database

object DatabaseFactory {

    fun init(
        url: String = "jdbc:postgresql://localhost:5432/swapi",
        user: String = "postgres",
        password: String = "password",
    ) {
        val dataSource = HikariDataSource(HikariConfig().apply {
            jdbcUrl = url
            username = user
            this.password = password
            maximumPoolSize = 5
        })

        val result = Flyway.configure()
            .dataSource(dataSource)
            .locations("classpath:db/migration")
            .load()
            .migrate()

        println("Flyway: ${result.migrationsExecuted} migration(s) executed, success=${result.success}")

        Database.connect(dataSource)
    }
}
