# kotlin-default-proj

A minimal Kotlin JVM starter I clone for take-home interviews. Ktor client, Koin DI,
Gson, JUnit 5 + MockK + Kotest + Turbine wired up and ready.

## Run

```sh
./gradlew run
```

## Test

```sh
./gradlew test
```

## Layout

```
src/main/kotlin/
  Main.kt              # entry point, starts Koin
  di/AppModule.kt      # Koin module — register singletons/factories here
  network/ApiClient.kt # Ktor HttpClient with JSON + logging
  data/model/          # @Serializable domain models
  data/repository/     # repository interfaces + impls
  util/Extensions.kt   # misc stdlib extensions
```

## Optional modules

Commented out in `build.gradle.kts` — uncomment to enable:

- **Database**: Exposed (core/dao/jdbc) + SQLite JDBC
- **Functional**: Arrow core
- **Serialization alt**: kotlinx-serialization (Gson is the default)

## Notes

- JDK 21 toolchain, Kotlin 2.1, Ktor 3.x.
- Versions are centralized in `gradle/libs.versions.toml`.
- If the interview is Android-flavored, swap to the (future) `android-starter` branch.

## My approach / design decisions

<!-- Fill in per interview -->
