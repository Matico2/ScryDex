@Serializable
data class ScryfallSearchResponse(
    val data: List<ScryfallCardDto>,
    @SerialName("has_more")
    val hasMore: Boolean = false
)