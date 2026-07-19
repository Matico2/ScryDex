@Serializable
data class ScryfallCardDto(
    val id: String,
    val name: String,
    @SerialName("mana_cost")
    val manaCost: String? = null,
    @SerialName("type_line")
    val tyoeLine: String? = null,
    @SerialName("oracle_text")
    val oracleText: String? = null,
    val colors: List<String>? = null,
    val rarity: String? = null,
    @SerialName("set")
    val setCode: String? = null,
    @SerialName("set_name")
    val setName: String? = null,
    @Serial("collector_number")
    val collectorNumber: String? = null,
    @SerialName("image_uris")
    val imageUris: ImageUrisDto? = null,
    val prices: PricesDto? = null
)