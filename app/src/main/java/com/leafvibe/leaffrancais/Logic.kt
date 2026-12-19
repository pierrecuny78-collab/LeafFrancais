package com.leafvibe.leaffrancais

import org.json.JSONArray
import org.json.JSONObject
import java.text.Normalizer
import kotlin.random.Random

/** Un mot du dictionnaire intégré ou un mot personnel de Pierre. */
data class WordEntry(
    val id: String,
    val word: String,
    val nature: String,
    val category: String,
    val definition: String,
    val example: String = "",
    val synonyms: String = "",
    val antonyms: String = "",
    val collection: String = "",
    val mine: Boolean = false
) {
    val key: String get() = normalize(word)
}

data class NoteEntry(
    val id: Long,
    val title: String,
    val content: String,
    val category: String = "Langue",
    val updated: Long = 0L,
    val pinned: Boolean = false,
    val tags: String = ""
)

/** Minuscules, sans accents : « Éphémère » et « ephemere » deviennent identiques. */
fun normalize(text: String): String {
    val lowered = text.trim().lowercase()
        .replace("œ", "oe").replace("æ", "ae").replace("’", "'")
    val decomposed = Normalizer.normalize(lowered, Normalizer.Form.NFD)
    return decomposed.replace(Regex("\\p{Mn}+"), "").replace(Regex("\\s+"), " ")
}

/**
 * Recherche instantanée : début de mot d'abord, puis mot contenant la recherche,
 * puis définition / catégorie / synonymes. Insensible aux accents et à la casse.
 */
fun searchWords(words: List<WordEntry>, query: String, category: String?): List<WordEntry> {
    val q = normalize(query)
    val pool = if (category.isNullOrBlank()) words else words.filter { it.category == category }
    if (q.isEmpty()) return pool.sortedBy { normalize(it.word) }
    fun rank(w: WordEntry): Int? {
        val word = normalize(w.word)
        return when {
            word == q -> 0
            word.startsWith(q) -> 1
            word.contains(q) -> 2
            normalize(w.definition).contains(q) -> 3
            normalize(w.category).contains(q) || normalize(w.synonyms).contains(q) -> 4
            else -> null
        }
    }
    return pool.mapNotNull { w -> rank(w)?.let { it to w } }
        .sortedWith(compareBy({ it.first }, { normalize(it.second.word) }))
        .map { it.second }
}

fun categoriesWithCounts(words: List<WordEntry>): List<Pair<String, Int>> =
    words.groupingBy { it.category }.eachCount().entries
        .map { it.key to it.value }
        .sortedBy { normalize(it.first) }

/** Mot du jour stable : le même toute la journée, différent le lendemain. */
fun wordOfDay(words: List<WordEntry>, epochDay: Long): WordEntry? {
    if (words.isEmpty()) return null
    val sorted = words.sortedBy { normalize(it.word) }
    val index = ((epochDay % sorted.size) + sorted.size) % sorted.size
    return sorted[index.toInt()]
}

/** Choix du quiz : la bonne réponse + 3 autres mots distincts, ordre mélangé de façon stable. */
fun quizChoices(words: List<WordEntry>, correct: WordEntry, seed: Long): List<WordEntry> {
    val others = words.filter { it.key != correct.key }
        .distinctBy { it.key }
        .shuffled(Random(seed))
        .take(3)
    return (others + correct).shuffled(Random(seed + 1))
}

fun dedupeKey(word: String, definition: String): String =
    normalize(word).trim('.', ' ', ',', ';', ':') + "||" +
        normalize(definition).trim('.', ' ', ',', ';', ':')

/** Fusionne les mots personnels sans doublon (même mot + même définition). Renvoie la liste et le nombre ajouté. */
fun mergeMyWords(existing: List<WordEntry>, incoming: List<WordEntry>): Pair<List<WordEntry>, Int> {
    val seen = existing.map { dedupeKey(it.word, it.definition) }.toMutableSet()
    val result = existing.toMutableList()
    var added = 0
    for (w in incoming) {
        if (w.word.isBlank() || w.definition.isBlank()) continue
        if (seen.add(dedupeKey(w.word, w.definition))) {
            result.add(w.copy(mine = true)); added++
        }
    }
    return result to added
}

fun mergeNotes(existing: List<NoteEntry>, incoming: List<NoteEntry>): Pair<List<NoteEntry>, Int> {
    val seen = existing.map { normalize(it.title) + "||" + normalize(it.content) }.toMutableSet()
    val result = existing.toMutableList()
    var added = 0
    for (n in incoming) {
        if (n.title.isBlank() && n.content.isBlank()) continue
        if (seen.add(normalize(n.title) + "||" + normalize(n.content))) {
            result.add(n); added++
        }
    }
    return result to added
}

data class ExportData(
    val myWords: List<WordEntry>,
    val notes: List<NoteEntry>,
    val favorites: Set<String>,
    val wordNotes: Map<String, String>,
    val xp: Int = 0,
    val reviewBoxes: Map<String, Int> = emptyMap()
)

fun buildExportJson(data: ExportData): String {
    val root = JSONObject()
    root.put("app", "LeafFrancais")
    root.put("format", 2)
    val words = JSONArray()
    data.myWords.forEach { w ->
        words.put(JSONObject()
            .put("word", w.word).put("nature", w.nature).put("category", w.category)
            .put("definition", w.definition).put("example", w.example)
            .put("synonyms", w.synonyms).put("antonyms", w.antonyms)
            .put("collection", w.collection))
    }
    root.put("myWords", words)
    val notes = JSONArray()
    data.notes.forEach { n ->
        notes.put(JSONObject().put("title", n.title).put("content", n.content)
            .put("category", n.category).put("updated", n.updated)
            .put("pinned", n.pinned).put("tags", n.tags))
    }
    root.put("notes", notes)
    root.put("favorites", JSONArray(data.favorites.toList()))
    val wn = JSONObject()
    data.wordNotes.forEach { (k, v) -> wn.put(k, v) }
    root.put("wordNotes", wn)
    root.put("xp", data.xp)
    val rb = JSONObject()
    data.reviewBoxes.forEach { (k, v) -> rb.put(k, v) }
    root.put("reviewBoxes", rb)
    return root.toString(2)
}

/** Lit un export LeafFrançais. Renvoie null si le fichier n'est pas reconnu. */
fun parseExportJson(text: String, idSeed: Long): ExportData? = try {
    val root = JSONObject(text)
    val words = mutableListOf<WordEntry>()
    val wa = root.optJSONArray("myWords") ?: JSONArray()
    for (i in 0 until wa.length()) {
        val o = wa.optJSONObject(i) ?: continue
        val word = o.optString("word").trim()
        val definition = o.optString("definition").trim()
        if (word.isEmpty() || definition.isEmpty()) continue
        words.add(WordEntry(
            id = "mine-import-${idSeed + i}", word = word,
            nature = o.optString("nature", "mot").ifBlank { "mot" },
            category = o.optString("category", "Mes mots").ifBlank { "Mes mots" },
            definition = definition, example = o.optString("example"),
            synonyms = o.optString("synonyms"), antonyms = o.optString("antonyms"),
            collection = o.optString("collection", "Mes mots"), mine = true
        ))
    }
    val notes = mutableListOf<NoteEntry>()
    val na = root.optJSONArray("notes") ?: JSONArray()
    for (i in 0 until na.length()) {
        val o = na.optJSONObject(i) ?: continue
        notes.add(NoteEntry(
            id = idSeed + 100000 + i, title = o.optString("title"),
            content = o.optString("content"),
            category = o.optString("category", "Langue").ifBlank { "Langue" },
            updated = o.optLong("updated", 0L),
            pinned = o.optBoolean("pinned", false), tags = o.optString("tags")
        ))
    }
    val favorites = mutableSetOf<String>()
    val fa = root.optJSONArray("favorites") ?: JSONArray()
    for (i in 0 until fa.length()) fa.optString(i).takeIf { it.isNotBlank() }?.let { favorites.add(normalize(it)) }
    val wordNotes = mutableMapOf<String, String>()
    root.optJSONObject("wordNotes")?.let { wn ->
        wn.keys().forEach { k -> wn.optString(k).takeIf { it.isNotBlank() }?.let { wordNotes[normalize(k)] = it } }
    }
    val reviewBoxes = mutableMapOf<String, Int>()
    root.optJSONObject("reviewBoxes")?.let { rb ->
        rb.keys().forEach { k -> reviewBoxes[normalize(k)] = rb.optInt(k, 1).coerceIn(1, 5) }
    }
    val xp = root.optInt("xp", 0).coerceAtLeast(0)
    if (words.isEmpty() && notes.isEmpty() && favorites.isEmpty() && wordNotes.isEmpty() &&
        reviewBoxes.isEmpty() && xp == 0) null
    else ExportData(words, notes, favorites, wordNotes, xp, reviewBoxes)
} catch (_: Exception) { null }

/** Traits de caractère plutôt positifs / plutôt négatifs, pour filtrer la catégorie. */
val POSITIVE_TRAITS = setOf(
    "bienveillance", "perseverance", "tenacite", "resilience", "serein", "honnete", "genereux",
    "patient", "courageux", "prudent", "curieux", "modeste", "fidele", "doux", "ponctuel",
    "ordonne", "sensible", "optimiste", "loyal", "sincere", "travailleur", "creatif",
    "rigoureux", "soigneux", "meticuleux", "joyeux", "independant", "autonome", "responsable",
    "fiable", "ambitieux", "determine", "audacieux"
)
val NEGATIVE_TRAITS = setOf(
    "jaloux", "orgueilleux", "distrait", "pessimiste", "hypocrite", "paresseux", "negligent",
    "morose", "hesitant", "strict", "timide", "bavard", "taciturne"
)

/** "positif", "negatif" ou null si le mot n'est pas un trait classé. */
fun traitTone(word: WordEntry): String? = when (word.key) {
    in POSITIVE_TRAITS -> "positif"
    in NEGATIVE_TRAITS -> "negatif"
    else -> null
}

/** Recherche avancée 0.3.0 : texte + catégorie + nature + lettre + favoris seulement. */
fun advancedSearch(
    words: List<WordEntry>, query: String, category: String?,
    nature: String?, letter: String?, favoritesOnly: Boolean, favorites: Set<String>
): List<WordEntry> {
    var result = searchWords(words, query, category)
    if (!nature.isNullOrBlank()) {
        val n = normalize(nature)
        result = result.filter { normalize(it.nature).startsWith(n) }
    }
    if (!letter.isNullOrBlank()) {
        result = result.filter { normalize(it.word).startsWith(normalize(letter)) }
    }
    if (favoritesOnly) result = result.filter { it.key in favorites }
    return result
}

/** Natures présentes, regroupées simplement (nom, verbe, adjectif, adverbe, expression…). */
fun naturesWithCounts(words: List<WordEntry>): List<Pair<String, Int>> =
    words.groupingBy { it.nature.substringBefore(' ').trim().lowercase() }.eachCount()
        .entries.map { it.key to it.value }.sortedByDescending { it.second }

// --- Jeux de mots (logique pure, testée) ---

/** Lettres d'un mot pour le pendu / mot caché : sans accents, sans espaces ni apostrophes. */
fun gameLetters(word: String): String =
    normalize(word).filter { it in 'a'..'z' }

/** Affichage du pendu : lettres trouvées visibles, autres en tirets. */
fun hangmanMask(word: String, guessed: Set<Char>): String =
    gameLetters(word).map { if (it in guessed) it.uppercaseChar() else '_' }.joinToString(" ")

fun hangmanErrors(word: String, guessed: Set<Char>): Int =
    guessed.count { it !in gameLetters(word) }

fun hangmanWon(word: String, guessed: Set<Char>): Boolean =
    gameLetters(word).isNotEmpty() && gameLetters(word).all { it in guessed }

/** Anagramme mélangée de façon stable pour une graine donnée, différente du mot si possible. */
fun anagramOf(word: String, seed: Long): String {
    val letters = gameLetters(word)
    if (letters.length < 2) return letters.uppercase()
    var shuffled = letters.toList().shuffled(Random(seed)).joinToString("")
    var tries = 0
    while (shuffled == letters && tries < 12) {
        shuffled = letters.toList().shuffled(Random(seed + 100 + tries)).joinToString("")
        tries++
    }
    return shuffled.uppercase()
}

/** Mot caché : on montre la première lettre et la définition, le reste est à deviner. */
fun hiddenMask(word: String): String {
    val letters = gameLetters(word)
    if (letters.isEmpty()) return ""
    return letters.first().uppercaseChar() + " " + List(letters.length - 1) { "_" }.joinToString(" ")
}

fun isCorrectGuess(word: String, guess: String): Boolean =
    gameLetters(word).isNotEmpty() && gameLetters(word) == gameLetters(guess)

/** Mots adaptés aux jeux : un seul mot, 4 à 12 lettres, définition présente. */
fun gamePool(words: List<WordEntry>): List<WordEntry> =
    words.filter { gameLetters(it.word).length in 4..12 && it.definition.isNotBlank() &&
        !it.word.contains(' ') && !it.word.contains('/') }

fun pickGameWord(words: List<WordEntry>, seed: Long): WordEntry? {
    val pool = gamePool(words)
    if (pool.isEmpty()) return null
    return pool[Random(seed).nextInt(pool.size)]
}

// --- Défi quotidien et progression locale ---

data class DailyChallenge(val word: WordEntry, val kind: String, val prompt: String)

/** Défi du jour stable : même défi toute la journée, type qui tourne (quiz, anagramme, mot caché). */
fun dailyChallenge(words: List<WordEntry>, epochDay: Long): DailyChallenge? {
    val pool = gamePool(words)
    if (pool.isEmpty()) return null
    val sorted = pool.sortedBy { normalize(it.word) }
    val index = (((epochDay * 7919) % sorted.size) + sorted.size) % sorted.size
    val word = sorted[index.toInt()]
    return when (((epochDay % 3) + 3) % 3) {
        0L -> DailyChallenge(word, "definition", "Quel mot correspond à cette définition ? « ${word.definition} »")
        1L -> DailyChallenge(word, "anagramme", "Remets les lettres dans l'ordre : ${anagramOf(word.word, epochDay)} — indice : ${word.definition}")
        else -> DailyChallenge(word, "cache", "Mot caché ${hiddenMask(word.word)} — indice : ${word.definition}")
    }
}

/** Niveau à partir des points d'expérience : niveau 1 à 0 XP, seuils croissants. */
fun levelForXp(xp: Int): Int {
    var level = 1
    var threshold = 50
    var remaining = xp
    while (remaining >= threshold) {
        remaining -= threshold
        level++
        threshold += 50
    }
    return level
}

/** XP déjà gagnés dans le niveau actuel et XP nécessaires pour le niveau suivant. */
fun xpProgress(xp: Int): Pair<Int, Int> {
    var threshold = 50
    var remaining = xp
    while (remaining >= threshold) {
        remaining -= threshold
        threshold += 50
    }
    return remaining to threshold
}

data class Badge(val id: String, val title: String, val description: String, val earned: Boolean)

/** Badges locaux, calculés depuis les compteurs réels de l'application. */
fun badgesFor(
    xp: Int, favorites: Int, myWords: Int, notes: Int,
    quizScore: Int, gamesWon: Int, dailyDone: Int, cardsKnown: Int
): List<Badge> = listOf(
    Badge("premier-mot", "Premier mot", "Ajouter un mot personnel", myWords >= 1),
    Badge("collectionneur", "Collectionneur", "10 mots personnels", myWords >= 10),
    Badge("etoile", "Étoile", "10 favoris", favorites >= 10),
    Badge("carnet", "Carnet vivant", "5 notes de langue", notes >= 5),
    Badge("quiz", "Esprit vif", "20 bonnes réponses au quiz", quizScore >= 20),
    Badge("joueur", "Joueur de mots", "10 parties gagnées", gamesWon >= 10),
    Badge("quotidien", "Rendez-vous du jour", "7 défis quotidiens réussis", dailyDone >= 7),
    Badge("memoire", "Mémoire d'éléphant", "50 cartes sues", cardsKnown >= 50),
    Badge("niveau5", "Niveau 5", "Atteindre le niveau 5", levelForXp(xp) >= 5),
    Badge("niveau10", "Niveau 10", "Atteindre le niveau 10", levelForXp(xp) >= 10)
)
