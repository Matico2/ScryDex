@Seriazable
data class ImageUrisDto(
    val small: String? = null,
    val normal: String? = null,
    val large: String? = null,
    @SerialName("art_crop")
    val artCrop: String? = null,
)