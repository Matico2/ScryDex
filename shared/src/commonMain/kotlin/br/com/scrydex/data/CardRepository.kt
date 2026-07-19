package br.com.scrydex.data

import br.com.scrydex.network.ScryfallApi

class AppDatabase {
    // Placeholder sem dependência para limpar erros do Koin por enquanto
}

class CardRepository(
    private val api: ScryfallApi,
    private val database: AppDatabase
) {
    // Lógica do repositório aqui
}
