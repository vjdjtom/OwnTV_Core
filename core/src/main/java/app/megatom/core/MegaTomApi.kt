package app.megatom.core

import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

// Gerado pela IA MegaTom (Kaggle CPU) e revisto. Sem credenciais embutidas.
// Player usa fonte própria do utilizador / mídia licenciada.
class MegaTomApi(private val token: String? = null, private val base: String = "https://megatom.app") {
    fun get(path: String): String = request("GET", path, null)
    fun post(path: String, json: String): String = request("POST", path, json)
    fun catalogo() = get("/api/tmdb/discover")
    fun emAlta() = get("/api/tmdb/trending")
    fun login(email: String, senha: String) = post("/api/auth/login", "{\"email\":\"$email\",\"password\":\"$senha\"}")
    fun perfis() = get("/api/perfis")
    fun minhaLista() = get("/api/minha-lista")
    fun continuar() = get("/api/progresso")
    fun premium() = get("/api/premium")
    fun canais() = get("/api/canais")
    fun downloads() = get("/api/downloads")
    private fun request(method: String, path: String, body: String?): String {
        val conn = URL(base + path).openConnection() as HttpURLConnection
        conn.requestMethod = method; conn.connectTimeout = 15000; conn.readTimeout = 30000
        conn.setRequestProperty("Accept", "application/json")
        if (!token.isNullOrBlank()) conn.setRequestProperty("Authorization", "Bearer $token")
        if (body != null) { conn.doOutput = true; conn.setRequestProperty("Content-Type", "application/json"); OutputStreamWriter(conn.outputStream).use { it.write(body) } }
        val stream = if (conn.responseCode in 200..299) conn.inputStream else conn.errorStream
        return BufferedReader(InputStreamReader(stream)).use { it.readText() }
    }
}
