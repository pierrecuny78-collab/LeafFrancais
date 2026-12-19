package com.leafvibe.leaffrancais

import android.content.Context

/**
 * Lexique géant hors ligne (0.3.0) : adaptation de Lexique 3.83
 * (Boris New, Christophe Pallier et contributeurs, lexique.org),
 * distribuée sous licence CC BY-SA 4.0. Voir LICENCE-LEXIQUE.md.
 *
 * Compteur honnête, vérifié sur le fichier embarqué :
 * 142 694 formes (graphie + lemme + catégorie), 125 653 graphies distinctes,
 * 46 947 lemmes. Le français compte quelques centaines de milliers de mots
 * selon ce que l'on compte (lemmes, formes fléchies, noms propres…) :
 * pas des centaines de millions. Aucun doublon n'est gonflé pour faire joli.
 *
 * Chargement paresseux : rien n'est lu au démarrage. Le fichier compressé
 * dans l'APK (~1,8 Mo) n'est ouvert que lorsque Pierre cherche dans le
 * lexique géant, sur un fil d'arrière-plan. Les lignes sont triées par
 * graphie normalisée : la recherche par début de mot utilise une recherche
 * dichotomique (index), pas un balayage complet.
 */
object LexiqueGeant {
    const val FORMES = 142_694
    const val GRAPHIES = 125_653
    const val LEMMES = 46_947
    val ASSETS = (1..6).map { "lexique383-$it.tsv" }

    @Volatile private var lines: List<String>? = null
    @Volatile private var keys: List<String>? = null
    @Volatile private var lemmaIndex: Map<String, List<Int>>? = null

    val isLoaded: Boolean get() = lines != null

    /** À appeler hors du fil d'affichage. Idempotent et protégé contre les doubles appels. */
    @Synchronized
    fun ensureLoaded(context: Context): Boolean {
        if (lines != null) return true
        return try {
            // Fichier découpé en 6 parties pour le dépôt GitHub ; relu dans l'ordre, toujours trié.
            val loaded = ASSETS.flatMap { name ->
                context.applicationContext.assets.open(name)
                    .bufferedReader(Charsets.UTF_8).use { it.readLines() }
            }.filter { it.isNotBlank() }
            val loadedKeys = loaded.map { normalize(it.substringBefore('\t')) }
            val index = HashMap<String, MutableList<Int>>()
            loaded.forEachIndexed { i, line ->
                val f = line.split('\t')
                if (f.size >= 3 && (f[2] == "VER" || f[2] == "AUX")) {
                    index.getOrPut(normalize(f[1])) { mutableListOf() }.add(i)
                }
            }
            keys = loadedKeys
            lemmaIndex = index
            lines = loaded
            true
        } catch (_: Exception) {
            false
        }
    }

    data class Entry(
        val ortho: String, val lemme: String, val cgram: String,
        val genre: String, val nombre: String, val phon: String,
        val syllabes: String, val infover: String, val frequence: String
    ) {
        fun toWordEntry(): WordEntry = WordEntry(
            id = "lexique-${normalize(ortho)}-${normalize(lemme)}-$cgram",
            word = ortho,
            nature = natureLabel(cgram, genre, nombre),
            category = "Lexique géant",
            definition = buildString {
                if (normalize(ortho) != normalize(lemme)) {
                    append("Forme de « $lemme »")
                    decodeInfover(infover).takeIf { it.isNotBlank() }?.let { append(" — $it") }
                    append(". ")
                } else {
                    append("Mot du lexique géant (lemme). ")
                }
                append("Catégorie : ${natureLabel(cgram, genre, nombre)}.")
                if (syllabes.isNotBlank()) append(" Syllabes : $syllabes.")
                val freq = frequence.toDoubleOrNull() ?: 0.0
                if (freq > 0) append(" Fréquence d'usage : environ ${"%.1f".format(freq)} par million de mots.")
                append(" Définition rédigée : cherche aussi ce mot dans le dictionnaire LeafFrançais, " +
                    "qui contient les définitions écrites pour l'application.")
            },
            example = "",
            synonyms = if (normalize(ortho) != normalize(lemme)) lemme else "",
            collection = "Lexique 3.83 (CC BY-SA 4.0)"
        )
    }

    private fun parse(line: String): Entry {
        val f = line.split('\t')
        fun at(i: Int) = f.getOrNull(i).orEmpty()
        return Entry(at(0), at(1), at(2), at(3), at(4), at(5), at(6), at(7), at(8))
    }

    /**
     * Recherche rapide : d'abord les formes qui commencent par la recherche
     * (recherche dichotomique sur l'index trié), puis, si besoin, celles qui
     * la contiennent. Résultats limités pour garder l'affichage fluide.
     */
    fun search(query: String, limit: Int = 80): List<Entry> {
        val allLines = lines ?: return emptyList()
        val allKeys = keys ?: return emptyList()
        val q = normalize(query)
        if (q.isEmpty()) return emptyList()
        val result = mutableListOf<Entry>()
        val seen = mutableSetOf<String>()
        // Borne basse dichotomique : premier index dont la clé >= q.
        var lo = 0
        var hi = allKeys.size
        while (lo < hi) {
            val mid = (lo + hi) / 2
            if (allKeys[mid] < q) lo = mid + 1 else hi = mid
        }
        var i = lo
        while (i < allKeys.size && allKeys[i].startsWith(q) && result.size < limit) {
            val entry = parse(allLines[i])
            if (seen.add(entry.ortho + "|" + entry.lemme + "|" + entry.cgram)) result.add(entry)
            i++
        }
        if (result.size < limit && q.length >= 3) {
            var j = 0
            while (j < allKeys.size && result.size < limit) {
                if (allKeys[j].contains(q) && !allKeys[j].startsWith(q)) {
                    val entry = parse(allLines[j])
                    if (seen.add(entry.ortho + "|" + entry.lemme + "|" + entry.cgram)) result.add(entry)
                }
                j++
            }
        }
        return result
    }

    /** Toutes les formes fléchies attestées d'un verbe (lemme), triées par mode et temps. */
    fun formsForLemma(lemma: String): List<Entry> {
        val allLines = lines ?: return emptyList()
        val indices = lemmaIndex?.get(normalize(lemma)) ?: return emptyList()
        return indices.map { parse(allLines[it]) }
            .sortedWith(compareBy({ it.infover }, { normalize(it.ortho) }))
    }

    fun natureLabel(cgram: String, genre: String, nombre: String): String {
        val base = when {
            cgram == "NOM" -> "nom"
            cgram == "VER" -> "verbe"
            cgram == "AUX" -> "verbe auxiliaire"
            cgram.startsWith("ADJ") -> "adjectif"
            cgram == "ADV" -> "adverbe"
            cgram == "PRE" -> "préposition"
            cgram == "CON" -> "conjonction"
            cgram.startsWith("PRO") -> "pronom"
            cgram.startsWith("ART") -> "article"
            cgram == "ONO" -> "onomatopée"
            cgram == "LIA" -> "liaison"
            else -> cgram.lowercase().ifBlank { "mot" }
        }
        val g = when (genre) { "m" -> "masculin"; "f" -> "féminin"; else -> "" }
        val n = when (nombre) { "s" -> "singulier"; "p" -> "pluriel"; else -> "" }
        return listOf(base, g, n).filter { it.isNotBlank() }.joinToString(" ")
    }

    /** Décode les codes verbaux de Lexique (ind:pre:1s…) en français lisible. */
    fun decodeInfover(infover: String): String {
        if (infover.isBlank()) return ""
        val modes = mapOf("ind" to "indicatif", "sub" to "subjonctif", "cnd" to "conditionnel",
            "imp" to "impératif", "inf" to "infinitif", "par" to "participe")
        val temps = mapOf("pre" to "présent", "imp" to "imparfait", "fut" to "futur", "pas" to "passé")
        val personnes = mapOf("1s" to "je", "2s" to "tu", "3s" to "il/elle",
            "1p" to "nous", "2p" to "vous", "3p" to "ils/elles")
        return infover.split(';').filter { it.isNotBlank() }.joinToString(" ; ") { code ->
            val parts = code.split(':')
            when {
                parts.size == 1 -> modes[parts[0]] ?: code
                parts.size == 2 -> "${modes[parts[0]] ?: parts[0]} ${temps[parts[1]] ?: parts[1]}"
                else -> "${modes[parts[0]] ?: parts[0]} ${temps[parts[1]] ?: parts[1]}, ${personnes[parts[2]] ?: parts[2]}"
            }
        }
    }
}
