package com.leafvibe.leaffrancais

import android.content.Context

/**
 * Toutes les formes françaises de LeafFrançais, rangées dans les catégories
 * de l'application (0.3.1) : il n'y a plus d'écran ni d'entrée séparée.
 *
 * Adaptation de Lexique 3.83 (Boris New, Christophe Pallier et
 * contributeurs, lexique.org), distribuée sous licence CC BY-SA 4.0.
 * Voir LICENCE-LEXIQUE.md.
 *
 * Compteurs honnêtes, vérifiés sur le fichier embarqué :
 * 142 694 formes (graphie + lemme + catégorie grammaticale),
 * 125 653 graphies distinctes, 46 947 lemmes. Le français compte quelques
 * centaines de milliers de mots selon ce que l'on compte (lemmes, formes
 * fléchies, noms propres…) : pas des centaines de millions. Aucun doublon
 * n'est gonflé pour faire joli.
 *
 * Rangement : chaque forme appartient à exactement une catégorie.
 * Si son lemme a déjà une fiche avec définition dans LeafFrançais, la forme
 * rejoint la catégorie thématique de cette fiche (Traits de caractère,
 * Nature, Métiers…). Sinon, elle est rangée par nature grammaticale :
 * Noms, Verbes, Adjectifs, Adverbes, Mots-outils (pronoms, articles,
 * prépositions, conjonctions) ou Autres formes (onomatopées, liaisons…).
 * Les compteurs par catégorie ci-dessous sont précalculés et vérifiés sur
 * le fichier embarqué : leur somme vaut exactement 142 694, aucun mot perdu.
 *
 * Chargement paresseux : rien n'est lu au démarrage, l'ouverture reste
 * rapide et les compteurs sont visibles dès l'entrée. Le fichier compressé
 * dans l'APK (~1,8 Mo) n'est ouvert, sur un fil d'arrière-plan, que lorsque
 * Pierre ouvre une catégorie, filtre par lettre ou cherche un mot. Les
 * formes d'une catégorie sont alors affichées par pages.
 */
object LexiqueFrancais {
    const val FORMES = 142_694
    const val GRAPHIES = 125_653
    const val LEMMES = 46_947
    val ASSETS = (1..6).map { "lexique383-$it.tsv" }

    /**
     * Nombre réel de formes rangées dans chaque catégorie.
     * Vérifié par script sur les 6 fichiers embarqués et par le test
     * unitaire (somme = 142 694). Les catégories « Expressions » et
     * « Homophones » n'ont que des fiches avec définitions, aucune forme.
     */
    val FORM_COUNTS: Map<String, Int> = mapOf(
        "Verbes" to 64_993,
        "Noms" to 47_229,
        "Adjectifs" to 26_714,
        "Adverbes" to 1_811,
        "Mots-outils" to 297,
        "Traits de caractère" to 217,
        "Autres formes" to 242,
        "Mots rares" to 138,
        "Langue et grammaire" to 130,
        "Nature" to 122,
        "Métiers" to 134,
        "Émotions" to 119,
        "Noms du quotidien" to 100,
        "Cuisine" to 83,
        "Corps et santé" to 73,
        "Société" to 72,
        "Arts et culture" to 69,
        "Voyage et lieux" to 67,
        "Sport" to 51,
        "Technologie et numérique" to 33
    )

    /** Nombre réel de formes par nature grammaticale (somme = 142 694). */
    val NATURE_FORM_COUNTS: Map<String, Int> = mapOf(
        "verbe" to 65_017,
        "nom" to 48_287,
        "adjectif" to 27_004,
        "adverbe" to 1_841,
        "onomatopée" to 236,
        "pronom" to 171,
        "préposition" to 80,
        "conjonction" to 35,
        "article" to 14,
        "autre" to 9
    )

    /** Catégorie thématique de chaque lemme déjà défini dans LeafFrançais. */
    private val builtinCategoryByLemma: Map<String, String> by lazy {
        val map = LinkedHashMap<String, String>()
        for (word in BUILTIN_WORDS) map.putIfAbsent(normalize(word.word), word.category)
        map
    }

    /** Catégorie de rangement par nature grammaticale, quand le lemme n'est pas défini. */
    fun natureCategory(cgram: String): String = when {
        cgram == "NOM" -> "Noms"
        cgram == "VER" || cgram == "AUX" -> "Verbes"
        cgram.startsWith("ADJ") -> "Adjectifs"
        cgram == "ADV" -> "Adverbes"
        cgram == "PRE" || cgram == "CON" ||
            cgram.startsWith("PRO") || cgram.startsWith("ART") -> "Mots-outils"
        else -> "Autres formes"
    }

    /** L'unique catégorie d'une forme : thématique si le lemme est défini, sinon grammaticale. */
    fun categoryFor(lemme: String, cgram: String): String =
        builtinCategoryByLemma[normalize(lemme)] ?: natureCategory(cgram)

    /** Nombre total de catégories de l'application (définitions + formes). */
    val totalCategories: Int
        get() = (FORM_COUNTS.keys + BUILTIN_WORDS.map { it.category }).toSet().size

    /**
     * Toutes les catégories avec leurs compteurs réels : fiches avec
     * définitions (dictionnaire + mots personnels) + formes rangées.
     */
    fun allCategoryCounts(words: List<WordEntry>): List<Pair<String, Int>> {
        val counts = categoriesWithCounts(words).toMap().toMutableMap()
        for ((category, forms) in FORM_COUNTS) {
            counts[category] = (counts[category] ?: 0) + forms
        }
        return counts.entries.map { it.key to it.value }.sortedBy { normalize(it.first) }
    }

    /** Natures avec compteurs réels : fiches avec définitions + formes. */
    fun allNatureCounts(words: List<WordEntry>): List<Pair<String, Int>> {
        val counts = NATURE_FORM_COUNTS.toMutableMap()
        for ((nature, count) in naturesWithCounts(words)) {
            // « expression » et autres natures de fiches restent affichées telles quelles.
            counts[nature] = (counts[nature] ?: 0) + count
        }
        return counts.entries.map { it.key to it.value }.sortedByDescending { it.second }
    }

    @Volatile private var lines: List<String>? = null
    @Volatile private var keys: List<String>? = null
    @Volatile private var lemmaIndex: Map<String, List<Int>>? = null
    @Volatile private var categoryIndex: Map<String, List<Int>>? = null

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
            val loadedKeys = ArrayList<String>(loaded.size)
            val verbs = HashMap<String, MutableList<Int>>()
            val categories = HashMap<String, MutableList<Int>>()
            loaded.forEachIndexed { i, line ->
                val f = line.split('\t')
                loadedKeys.add(normalize(f.getOrElse(0) { "" }))
                val lemme = f.getOrElse(1) { "" }
                val cgram = f.getOrElse(2) { "" }
                categories.getOrPut(categoryFor(lemme, cgram)) { mutableListOf() }.add(i)
                if (cgram == "VER" || cgram == "AUX") {
                    verbs.getOrPut(normalize(lemme)) { mutableListOf() }.add(i)
                }
            }
            keys = loadedKeys
            lemmaIndex = verbs
            categoryIndex = categories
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
        val category: String get() = categoryFor(lemme, cgram)

        fun toWordEntry(): WordEntry = WordEntry(
            // Identifiant unique par forme (genre, nombre et code verbal inclus) :
            // vérifié sans doublon sur les 142 694 formes embarquées.
            id = "lexique-$ortho-$lemme-$cgram-$genre-$nombre-$infover",
            word = ortho,
            nature = natureLabel(cgram, genre, nombre),
            category = category,
            definition = buildString {
                if (normalize(ortho) != normalize(lemme)) {
                    append("Forme de « $lemme »")
                    decodeInfover(infover).takeIf { it.isNotBlank() }?.let { append(" — $it") }
                    append(". ")
                } else {
                    append("Mot de la catégorie « $category » (forme de base, lemme). ")
                }
                append("Nature : ${natureLabel(cgram, genre, nombre)}.")
                if (syllabes.isNotBlank()) append(" Syllabes : $syllabes.")
                val freq = frequence.toDoubleOrNull() ?: 0.0
                if (freq > 0) append(" Fréquence d'usage : environ ${"%.1f".format(freq)} par million de mots.")
                append(" Rangé dans la catégorie « $category » de LeafFrançais, avec toutes les autres formes.")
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
     * Formes d'une catégorie (ou de toutes les catégories si [category] est
     * null), filtrées par recherche, lettre et nature, affichées par page.
     * Renvoie la page demandée et le nombre total réel de formes qui
     * correspondent aux filtres. À appeler hors du fil d'affichage.
     */
    fun browse(
        category: String?, query: String, letter: String?, nature: String?,
        offset: Int, limit: Int, accept: (Entry) -> Boolean = { true }
    ): Pair<List<Entry>, Int> {
        val allLines = lines ?: return emptyList<Entry>() to 0
        val allKeys = keys ?: return emptyList<Entry>() to 0
        val indices: List<Int> = if (category == null) allLines.indices.toList()
            else categoryIndex?.get(category) ?: return emptyList<Entry>() to 0
        val q = normalize(query)
        val wantedLetter = letter?.let { normalize(it) }
        val wantedNature = nature?.let { normalize(it) }
        fun matches(i: Int, entry: Entry): Boolean {
            if (wantedLetter != null && !allKeys[i].startsWith(wantedLetter)) return false
            if (wantedNature != null &&
                !normalize(natureLabel(entry.cgram, entry.genre, entry.nombre)).startsWith(wantedNature)
            ) return false
            return accept(entry)
        }
        val starts = mutableListOf<Entry>()
        val contains = mutableListOf<Entry>()
        var total = 0
        for (i in indices) {
            if (q.isNotEmpty() && !allKeys[i].contains(q)) continue
            val entry = parse(allLines[i])
            if (!matches(i, entry)) continue
            total++
            // On ne garde en mémoire que la page affichée, pas toute la catégorie :
            // les formes qui commencent par la recherche d'abord, puis celles qui la contiennent.
            val bucket = if (q.isEmpty() || allKeys[i].startsWith(q)) starts else contains
            if (bucket.size < offset + limit) bucket.add(entry)
        }
        val page = (starts + contains).drop(offset).take(limit)
        return page to total
    }

    /** Toutes les formes dont la graphie est exactement [key] (favoris, récents). */
    fun exactForms(key: String): List<Entry> {
        val allLines = lines ?: return emptyList()
        val allKeys = keys ?: return emptyList()
        val wanted = normalize(key)
        var lo = 0
        var hi = allKeys.size
        while (lo < hi) {
            val mid = (lo + hi) / 2
            if (allKeys[mid] < wanted) lo = mid + 1 else hi = mid
        }
        val result = mutableListOf<Entry>()
        var i = lo
        while (i < allKeys.size && allKeys[i] == wanted) {
            result.add(parse(allLines[i]))
            i++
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
