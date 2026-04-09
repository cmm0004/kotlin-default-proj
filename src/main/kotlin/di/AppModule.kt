package di

import network.ApiClient
import org.koin.dsl.module

val appModule = module {
    single { ApiClient.create() }
    // single<ExampleRepository> { ExampleRepositoryImpl(get()) }
}
