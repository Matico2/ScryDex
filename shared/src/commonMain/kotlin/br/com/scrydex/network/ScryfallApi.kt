package br.com.scrydex.network

import io.ktor.client.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

fun createHttpClient(httpClientEngine: io.ktor.client.engine.HttpClientEngine): HttpClient {
    return HttpClient(httpClientEngine) {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                prettyPrint = true
            })
        }
    }
}

class ScryfallApi(private val client: HttpClient) {
    // Adicione suas chamadas de API aqui
}
