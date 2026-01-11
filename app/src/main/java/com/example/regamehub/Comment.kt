data class Comment(
    val username: String,
    val text: String,
    val rating: Float,
    val replies: MutableList<String> = mutableListOf()
)