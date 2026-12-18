package app.megatom.core

// Gerado pela IA MegaTom (Kaggle CPU) e revisto/validado.
// Sem fontes embutidas: a playlist é a fonte própria do utilizador.
data class PlaylistItem(val title: String, val url: String)

fun parseM3u(text: String): List<PlaylistItem> {
    val items = mutableListOf<PlaylistItem>()
    var title: String? = null
    for (raw in text.lineSequence()) {
        val line = raw.trim()
        when {
            line.startsWith("#EXTINF") -> title = line.substringAfter(',', "").trim().ifEmpty { null }
            line.isNotEmpty() && !line.startsWith("#") -> {
                items += PlaylistItem(title ?: line, line)
                title = null
            }
        }
    }
    return items
}
