class ScryfallApi(private val client: HttpClient) {
    
    suspend fun searchByName(query: String): List<ScryfallCardDto> {
        val respose: ScryfallSearchResponse = client
            .get("https://api.scryfall.com/cards/search") {
                .parameter("q", query)
            }.body()
        return response.data
    }
    
    suspend fun fuzzyFind(name: String): List<ScryfallCardDto {
        return client.get("https://api.scryfall.com/cards/named") {
            parameter("fuzzy", name)
        }.body()
    }
    
    suspend fun cardById(id: String): ScryfallCardDto {
        return client.get("https://api.scryfall.com/cards/$id").body()
    }
    
    suspend fun cardBySetAndNumber(setCode: String, collectorNumber: String): ScryfallCardDto {
        return client.get("https://api.scryfall.com/cards/$setCode/$collectorNumber").body()
    }
    
    suspend fun allPrintings(exactName: String): List<ScryfallCardDto> {
        val response: ScryfallSearchResponse = client
            .get("https://api.scryfall.com/cards/search") {
                parameter("q", "!\"$exactName\"")
                parameter("unique", "prints")
            }.body()
        return response.data
    }
})