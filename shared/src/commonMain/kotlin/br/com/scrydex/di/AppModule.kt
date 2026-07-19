package br.com.scrydex.di

import br.com.scrydex.data.AppDatabase
import br.com.scrydex.data.CardRepository
import br.com.scrydex.network.ScryfallApi
import br.com.scrydex.network.createHttpClient
import org.koin.dsl.module

val networkModule = module {
    single { createHttpClient(get()) }
    single { ScryfallApi(get()) }
}

val databaseModule = module {
    single { AppDatabase() }
}

val repositoryModule = module {
    single { CardRepository(get(), get()) }
}

val appModules = listOf(networkModule, databaseModule, repositoryModule)
