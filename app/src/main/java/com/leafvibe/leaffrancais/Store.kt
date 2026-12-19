package com.leafvibe.leaffrancais

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import org.json.JSONArray
import org.json.JSONObject
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

/**
 * Stockage local de LeafFrançais.
 *
 * Ancien format (0.1.0), relu exactement pour ne perdre aucun mot :
 * SharedPreferences "leaffrancais", clé "records" = tableau JSON
 * [{id, name, secret, category, collection}] où "secret" est la définition
 * chiffrée AES-GCM (alias AndroidKeyStore "leaffrancais_aes",
 * Base64 de IV 12 octets + texte chiffré).
 *
 * Migration : les mots lisibles sont copiés dans "user_words_v2", l'écriture
 * est relue et vérifiée, et l'ancien "records" est conservé intact comme
 * sauvegarde. Il n'est jamais effacé ni réécrit par cette version.
 */
class AppStore(context: Context) {
    private val prefs = context.getSharedPreferences("leaffrancais", Context.MODE_PRIVATE)

    companion object { private const val ALIAS = "leaffrancais_aes" }

    private fun keyOrNull(create: Boolean): SecretKey? {
        val ks = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        (ks.getKey(ALIAS, null) as? SecretKey)?.let { return it }
        if (!create) return null
        val gen = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore")
        gen.init(
            KeyGenParameterSpec.Builder(ALIAS, KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT)
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .setRandomizedEncryptionRequired(true)
                .build()
        )
        return gen.generateKey()
    }

    fun encrypt(text: String): String {
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, keyOrNull(create = true))
        val data = cipher.doFinal(text.toByteArray(Charsets.UTF_8))
        return Base64.encodeToString(cipher.iv + data, Base64.NO_WRAP)
    }

    /** Déchiffre sans jamais créer de nouvelle clé à la place de l'ancienne. */
    fun decrypt(text: String): String {
        val key = keyOrNull(create = false) ?: throw IllegalStateException("Clé absente")
        val all = Base64.decode(text, Base64.NO_WRAP)
        require(all.size > 12) { "Texte chiffré trop court" }
        val iv = all.copyOfRange(0, 12)
        val data = all.copyOfRange(12, all.size)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.DECRYPT_MODE, key, GCMParameterSpec(128, iv))
        return String(cipher.doFinal(data), Charsets.UTF_8)
    }

    data class LoadResult(val words: List<WordEntry>, val unreadableOld: Int)

    fun loadMyWords(): LoadResult {
        prefs.getString("user_words_v2", null)?.let { saved ->
            val words = parseV2(saved)
            return LoadResult(words, prefs.getInt("migration_unreadable", 0))
        }
        // Première ouverture de la nouvelle version : migration depuis l'ancien format.
        val raw = try { JSONArray(prefs.getString("records", "[]") ?: "[]") } catch (_: Exception) { JSONArray() }
        if (raw.length() == 0) return LoadResult(emptyList(), 0)
        val migrated = mutableListOf<WordEntry>()
        var unreadable = 0
        for (i in 0 until raw.length()) {
            val o = raw.optJSONObject(i)
            if (o == null) { unreadable++; continue }
            val name = o.optString("name").trim()
            val definition = try { decrypt(o.optString("secret")) } catch (_: Exception) { null }
            if (name.isEmpty() || definition.isNullOrBlank()) { unreadable++; continue }
            migrated.add(WordEntry(
                id = "mine-${o.optLong("id", i.toLong())}",
                word = name, nature = "mot",
                category = o.optString("category", "Mes mots").ifBlank { "Mes mots" },
                definition = definition,
                collection = o.optString("collection", "Mes mots").ifBlank { "Mes mots" },
                mine = true
            ))
        }
        // Écriture contrôlée : on relit et on compare avant de considérer la migration faite.
        // L'ancien "records" reste intact dans tous les cas.
        saveMyWords(migrated)
        val verified = parseV2(prefs.getString("user_words_v2", "[]") ?: "[]")
        if (verified.size == migrated.size && verified.map { it.id } == migrated.map { it.id }) {
            prefs.edit().putInt("migration_unreadable", unreadable)
                .putBoolean("migration_done", true).apply()
        }
        return LoadResult(migrated, unreadable)
    }

    private fun parseV2(text: String): List<WordEntry> {
        val array = try { JSONArray(text) } catch (_: Exception) { return emptyList() }
        val result = mutableListOf<WordEntry>()
        for (i in 0 until array.length()) {
            val o = array.optJSONObject(i) ?: continue
            val definition = try { decrypt(o.optString("secret")) } catch (_: Exception) { null }
            val word = o.optString("name").trim()
            if (word.isEmpty() || definition.isNullOrBlank()) continue
            result.add(WordEntry(
                id = o.optString("id", "mine-$i"), word = word,
                nature = o.optString("nature", "mot").ifBlank { "mot" },
                category = o.optString("category", "Mes mots").ifBlank { "Mes mots" },
                definition = definition, example = o.optString("example"),
                synonyms = o.optString("synonyms"), antonyms = o.optString("antonyms"),
                collection = o.optString("collection", "Mes mots"), mine = true
            ))
        }
        return result
    }

    fun saveMyWords(words: List<WordEntry>) {
        val array = JSONArray()
        words.forEach { w ->
            array.put(JSONObject()
                .put("id", w.id).put("name", w.word).put("secret", encrypt(w.definition))
                .put("nature", w.nature).put("category", w.category)
                .put("example", w.example).put("synonyms", w.synonyms)
                .put("antonyms", w.antonyms).put("collection", w.collection))
        }
        prefs.edit().putString("user_words_v2", array.toString()).apply()
    }

    fun loadFavorites(): MutableSet<String> =
        (prefs.getStringSet("favorites_v2", emptySet()) ?: emptySet()).toMutableSet()

    fun saveFavorites(favorites: Set<String>) {
        prefs.edit().putStringSet("favorites_v2", favorites).apply()
    }

    fun loadHistory(): MutableList<String> {
        val array = try { JSONArray(prefs.getString("history_v2", "[]") ?: "[]") } catch (_: Exception) { JSONArray() }
        return (0 until array.length()).mapNotNull { array.optString(it).takeIf { s -> s.isNotBlank() } }.toMutableList()
    }

    fun saveHistory(history: List<String>) {
        prefs.edit().putString("history_v2", JSONArray(history.take(50)).toString()).apply()
    }

    fun loadWordNotes(): MutableMap<String, String> {
        val obj = try { JSONObject(prefs.getString("word_notes_v2", "{}") ?: "{}") } catch (_: Exception) { JSONObject() }
        val result = mutableMapOf<String, String>()
        obj.keys().forEach { k ->
            try { result[k] = decrypt(obj.optString(k)) } catch (_: Exception) { /* note illisible : ignorée, rien effacé */ }
        }
        return result
    }

    fun saveWordNotes(notes: Map<String, String>) {
        val obj = JSONObject()
        notes.forEach { (k, v) -> if (v.isNotBlank()) obj.put(k, encrypt(v)) }
        prefs.edit().putString("word_notes_v2", obj.toString()).apply()
    }

    fun loadNotes(): MutableList<NoteEntry> {
        val array = try { JSONArray(prefs.getString("notes_v2", "[]") ?: "[]") } catch (_: Exception) { JSONArray() }
        val result = mutableListOf<NoteEntry>()
        for (i in 0 until array.length()) {
            val o = array.optJSONObject(i) ?: continue
            val content = try { decrypt(o.optString("secret")) } catch (_: Exception) { "" }
            result.add(NoteEntry(
                id = o.optLong("id", i.toLong()), title = o.optString("title"),
                content = content, category = o.optString("category", "Langue").ifBlank { "Langue" },
                updated = o.optLong("updated", 0L),
                pinned = o.optBoolean("pinned", false), tags = o.optString("tags")
            ))
        }
        return result
    }

    fun saveNotes(notes: List<NoteEntry>) {
        val array = JSONArray()
        notes.forEach { n ->
            array.put(JSONObject().put("id", n.id).put("title", n.title)
                .put("secret", encrypt(n.content)).put("category", n.category)
                .put("updated", n.updated).put("pinned", n.pinned).put("tags", n.tags))
        }
        prefs.edit().putString("notes_v2", array.toString()).apply()
    }

    fun saveCrash(text: String) { prefs.edit().putString("last_crash", text).commit() }
    fun loadCrash(): String? = prefs.getString("last_crash", null)
    fun clearCrash() { prefs.edit().remove("last_crash").apply() }

    // --- Corbeille : les suppressions sont récupérables, rien n'est perdu d'un toucher. ---
    fun loadTrashWords(): MutableList<WordEntry> =
        parseV2(prefs.getString("trash_words_v2", "[]") ?: "[]").toMutableList()

    fun saveTrashWords(words: List<WordEntry>) {
        val array = JSONArray()
        words.forEach { w ->
            array.put(JSONObject()
                .put("id", w.id).put("name", w.word).put("secret", encrypt(w.definition))
                .put("nature", w.nature).put("category", w.category)
                .put("example", w.example).put("synonyms", w.synonyms)
                .put("antonyms", w.antonyms).put("collection", w.collection))
        }
        prefs.edit().putString("trash_words_v2", array.toString()).apply()
    }

    fun loadTrashNotes(): MutableList<NoteEntry> {
        val array = try { JSONArray(prefs.getString("trash_notes_v2", "[]") ?: "[]") } catch (_: Exception) { JSONArray() }
        val result = mutableListOf<NoteEntry>()
        for (i in 0 until array.length()) {
            val o = array.optJSONObject(i) ?: continue
            val content = try { decrypt(o.optString("secret")) } catch (_: Exception) { "" }
            result.add(NoteEntry(o.optLong("id", i.toLong()), o.optString("title"), content,
                o.optString("category", "Langue"), o.optLong("updated", 0L),
                o.optBoolean("pinned", false), o.optString("tags")))
        }
        return result
    }

    fun saveTrashNotes(notes: List<NoteEntry>) {
        val array = JSONArray()
        notes.forEach { n ->
            array.put(JSONObject().put("id", n.id).put("title", n.title)
                .put("secret", encrypt(n.content)).put("category", n.category)
                .put("updated", n.updated).put("pinned", n.pinned).put("tags", n.tags))
        }
        prefs.edit().putString("trash_notes_v2", array.toString()).apply()
    }

    // --- Révision espacée simple (boîtes de Leitner 1 à 5) ---
    fun loadReviewBoxes(): MutableMap<String, Int> {
        val obj = try { JSONObject(prefs.getString("review_boxes_v2", "{}") ?: "{}") } catch (_: Exception) { JSONObject() }
        val result = mutableMapOf<String, Int>()
        obj.keys().forEach { k -> result[k] = obj.optInt(k, 1).coerceIn(1, 5) }
        return result
    }

    fun saveReviewBoxes(boxes: Map<String, Int>) {
        val obj = JSONObject()
        boxes.forEach { (k, v) -> obj.put(k, v.coerceIn(1, 5)) }
        prefs.edit().putString("review_boxes_v2", obj.toString()).apply()
    }

    // --- Réglages d'interface propres à LeafFrançais ---
    fun uiString(key: String, default: String): String = prefs.getString("ui_$key", default) ?: default
    fun uiBoolean(key: String, default: Boolean): Boolean = prefs.getBoolean("ui_$key", default)
    fun uiInt(key: String, default: Int): Int = prefs.getInt("ui_$key", default)
    fun saveUi(key: String, value: String) { prefs.edit().putString("ui_$key", value).apply() }
    fun saveUi(key: String, value: Boolean) { prefs.edit().putBoolean("ui_$key", value).apply() }
    fun saveUi(key: String, value: Int) { prefs.edit().putInt("ui_$key", value).apply() }

    // --- Statistiques simples ---
    fun addStat(key: String, delta: Int = 1) {
        prefs.edit().putInt("stat_$key", prefs.getInt("stat_$key", 0) + delta).apply()
    }
    fun stat(key: String): Int = prefs.getInt("stat_$key", 0)
    fun setStatAtLeast(key: String, value: Int) {
        if (value > stat(key)) prefs.edit().putInt("stat_$key", value).apply()
    }
}
