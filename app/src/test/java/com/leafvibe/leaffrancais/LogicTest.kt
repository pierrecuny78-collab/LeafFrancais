package com.leafvibe.leaffrancais

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LogicTest {

    @Test fun normalizeRemovesAccentsAndCase() {
        assertEquals("ephemere", normalize(" Éphémère "))
        assertEquals("oeuvre", normalize("Œuvre"))
        assertEquals("ca va", normalize("Ça   va"))
    }

    @Test fun searchIgnoresAccents() {
        val results = searchWords(BUILTIN_WORDS, "ephemere", null)
        assertTrue(results.any { it.word == "éphémère" })
        assertEquals("éphémère", results.first().word)
    }

    @Test fun searchRanksStartOfWordFirst() {
        val results = searchWords(BUILTIN_WORDS, "chat", null)
        assertTrue(results.isNotEmpty())
        // Le premier résultat commence par la recherche ou la contient dans le mot.
        assertTrue(normalize(results.first().word).contains("chat"))
    }

    @Test fun searchFiltersByCategory() {
        val results = searchWords(BUILTIN_WORDS, "", "Verbes")
        assertTrue(results.isNotEmpty())
        assertTrue(results.all { it.category == "Verbes" })
    }

    @Test fun dictionaryIsSubstantialAndComplete() {
        assertTrue("au moins 500 mots, trouvé ${BUILTIN_WORDS.size}", BUILTIN_WORDS.size >= 500)
        assertTrue(BUILTIN_WORDS.all { it.word.isNotBlank() && it.definition.isNotBlank() && it.category.isNotBlank() })
        val categories = categoriesWithCounts(BUILTIN_WORDS).map { it.first }
        listOf(
            "Traits de caractère", "Verbes", "Adjectifs", "Émotions", "Nature", "Métiers",
            "Expressions", "Homophones", "Mots rares"
        ).forEach { assertTrue("catégorie manquante : $it", it in categories) }
        // Les dix mots d'exemple de l'ancienne version sont toujours là.
        listOf(
            "abécédaire", "bienveillance", "concision", "éphémère", "équivoque",
            "persévérance", "nuance", "résilience", "serein", "ténacité"
        ).forEach { word ->
            assertTrue("mot d'origine manquant : $word", BUILTIN_WORDS.any { normalize(it.word) == normalize(word) })
        }
    }

    @Test fun wordOfDayIsStableForADay() {
        val a = wordOfDay(BUILTIN_WORDS, 20_000L)
        val b = wordOfDay(BUILTIN_WORDS, 20_000L)
        val c = wordOfDay(BUILTIN_WORDS, 20_001L)
        assertNotNull(a)
        assertEquals(a, b)
        assertTrue(a != c)
    }

    @Test fun quizChoicesContainCorrectAndDistinct() {
        val correct = BUILTIN_WORDS.first { it.word == "bienveillance" }
        val choices = quizChoices(BUILTIN_WORDS, correct, 42L)
        assertEquals(4, choices.size)
        assertEquals(4, choices.map { it.key }.distinct().size)
        assertTrue(choices.any { it.key == correct.key })
    }

    @Test fun mergeMyWordsDeduplicates() {
        val mine = WordEntry("mine-1", "MotTest", "nom", "Mes mots", "Une définition.", mine = true)
        val duplicate = WordEntry("mine-2", "mottest", "nom", "Mes mots", "une definition", mine = true)
        val other = WordEntry("mine-3", "AutreMot", "nom", "Mes mots", "Autre définition.", mine = true)
        val (merged, added) = mergeMyWords(listOf(mine), listOf(duplicate, other))
        assertEquals(1, added)
        assertEquals(2, merged.size)
    }

    @Test fun mergeNotesDeduplicates() {
        val note = NoteEntry(1L, "Règle", "Contenu", "Langue", 1L)
        val duplicate = NoteEntry(2L, "regle", "contenu", "Langue", 2L)
        val (merged, added) = mergeNotes(listOf(note), listOf(duplicate))
        assertEquals(0, added)
        assertEquals(1, merged.size)
    }

    @Test fun exportImportRoundTrip() {
        val data = ExportData(
            myWords = listOf(WordEntry("mine-9", "Éclat", "nom masculin", "Mes mots",
                "Lumière vive et brève.", "Un éclat de rire.", "brillance", "", "Mes mots", mine = true)),
            notes = listOf(NoteEntry(5L, "Homophones", "verre, vert, vers", "Langue", 123L)),
            favorites = setOf("bienveillance"),
            wordNotes = mapOf("ephemere" to "À retenir pour un poème")
        )
        val parsed = parseExportJson(buildExportJson(data), 1_000L)
        assertNotNull(parsed)
        assertEquals(1, parsed!!.myWords.size)
        assertEquals("Éclat", parsed.myWords.first().word)
        assertEquals("Lumière vive et brève.", parsed.myWords.first().definition)
        assertEquals(1, parsed.notes.size)
        assertTrue("bienveillance" in parsed.favorites)
        assertEquals("À retenir pour un poème", parsed.wordNotes["ephemere"])
    }

    @Test fun traitTonesAreClassified() {
        val positive = BUILTIN_WORDS.first { it.word == "bienveillance" }
        val negative = BUILTIN_WORDS.first { it.word == "jaloux" }
        assertEquals("positif", traitTone(positive))
        assertEquals("negatif", traitTone(negative))
    }

    @Test fun commonVerbsHaveConjugations() {
        assertTrue(conjugationCount() >= 20)
        val apprendre = BUILTIN_WORDS.first { it.word == "apprendre" }
        val conj = conjugationFor(apprendre)
        assertNotNull(conj)
        assertTrue(conj!!.present.contains("j'apprends"))
        assertTrue(conj.futur.contains("j'apprendrai"))
    }

    @Test fun parseExportRejectsForeignJson() {
        assertNull(parseExportJson("{\"autre\": true}", 0L))
        assertNull(parseExportJson("pas du json", 0L))
    }

    @Test fun dictionary030IsBiggerAndUnique() {
        assertTrue("au moins 750 mots avec définitions, trouvé ${BUILTIN_WORDS.size}", BUILTIN_WORDS.size >= 750)
        val keys = BUILTIN_WORDS.map { it.key }
        // Quelques homographes historiques peuvent partager une clé, mais pas de doublon massif.
        assertTrue(keys.distinct().size >= BUILTIN_WORDS.size - 3)
        listOf("être", "avoir", "grammaire", "étymologie", "application", "bogue", "doucement")
            .forEach { word -> assertTrue("mot 0.3.0 manquant : $word",
                BUILTIN_WORDS.any { normalize(it.word) == normalize(word) }) }
        val categories = categoriesWithCounts(BUILTIN_WORDS).map { it.first }
        assertTrue("Langue et grammaire" in categories)
        assertTrue("Technologie et numérique" in categories)
    }

    @Test fun conjugationsExtendedBeyond25() {
        assertTrue("au moins 90 verbes conjugués, trouvé ${conjugationCount()}", conjugationCount() >= 90)
        val ouvrir = BUILTIN_WORDS.first { it.word == "ouvrir" }
        assertTrue(conjugationFor(ouvrir)!!.present.contains("j'ouvre"))
        assertTrue(conjugationFor(ouvrir)!!.conditionnel.contains("j'ouvrirais"))
        val arriver = BUILTIN_WORDS.first { it.word == "arriver" }
        assertTrue(conjugationFor(arriver)!!.passeCompose.contains("je suis arrivé"))
        val finir = BUILTIN_WORDS.first { it.word == "finir" }
        assertTrue(conjugationFor(finir)!!.present.contains("nous finissons"))
        val attendre = BUILTIN_WORDS.first { it.word == "attendre" }
        assertTrue(conjugationFor(attendre)!!.present.contains("j'attends"))
        val changer = BUILTIN_WORDS.first { it.word == "changer" }
        assertTrue(conjugationFor(changer)!!.present.contains("nous changeons"))
    }

    @Test fun expressionsCitationsEtymologiesPresent() {
        assertTrue(EXPRESSIONS.size >= 35)
        assertTrue(EXPRESSIONS.all { it.text.isNotBlank() && it.meaning.isNotBlank() && it.example.isNotBlank() })
        assertTrue(CITATIONS_LEAF.size >= 15)
        assertTrue(ETYMOLOGIES.size >= 15)
        val telephone = WordEntry("x", "téléphone", "nom masculin", "Noms du quotidien", "Appareil.")
        assertNotNull(etymologyFor(telephone))
        assertTrue(etymologyFor(telephone)!!.origin.contains("grec"))
    }

    @Test fun gamesLogicWorks() {
        assertEquals("B _ _ _ _ _ _ _ _ _ _ _ _", hangmanMask("bienveillance", setOf('b')))
        assertTrue(hangmanWon("chat", setOf('c', 'h', 'a', 't')))
        assertEquals(2, hangmanErrors("chat", setOf('c', 'x', 'z')))
        val anagram = anagramOf("maison", 42L)
        assertEquals(gameLetters("maison").toList().sorted(), anagram.lowercase().toList().sorted())
        assertTrue(hiddenMask("maison").startsWith("M"))
        assertTrue(isCorrectGuess("Éphémère", "ephemere"))
        assertNotNull(pickGameWord(BUILTIN_WORDS, 7L))
    }

    @Test fun dailyChallengeStableAndProgression() {
        val a = dailyChallenge(BUILTIN_WORDS, 20_000L)
        val b = dailyChallenge(BUILTIN_WORDS, 20_000L)
        assertNotNull(a); assertEquals(a, b)
        assertEquals(1, levelForXp(0))
        assertTrue(levelForXp(500) > levelForXp(100))
        val badges = badgesFor(xp = 600, favorites = 12, myWords = 3, notes = 6,
            quizScore = 25, gamesWon = 11, dailyDone = 8, cardsKnown = 55)
        assertTrue(badges.count { it.earned } >= 7)
    }

    @Test fun advancedSearchFilters() {
        val verbs = advancedSearch(BUILTIN_WORDS, "", null, "verbe", null, false, emptySet())
        assertTrue(verbs.isNotEmpty() && verbs.all { it.nature.startsWith("verbe") })
        val favs = advancedSearch(BUILTIN_WORDS, "", null, null, "b", true, setOf("bienveillance"))
        assertEquals(listOf("bienveillance"), favs.map { it.word })
    }

    @Test fun exportV2KeepsPinnedTagsXpAndBoxes() {
        val data = ExportData(
            myWords = emptyList(),
            notes = listOf(NoteEntry(9L, "Règle", "Contenu", "Langue", 5L, pinned = true, tags = "accord, verbe")),
            favorites = emptySet(), wordNotes = emptyMap(), xp = 320,
            reviewBoxes = mapOf("bienveillance" to 4)
        )
        val parsed = parseExportJson(buildExportJson(data), 2_000L)
        assertNotNull(parsed)
        assertTrue(parsed!!.notes.first().pinned)
        assertEquals("accord, verbe", parsed.notes.first().tags)
        assertEquals(320, parsed.xp)
        assertEquals(4, parsed.reviewBoxes["bienveillance"])
        // Ancien format v1 toujours lisible.
        val v1 = "{\"app\":\"LeafFrancais\",\"format\":1,\"myWords\":[],\"notes\":[{\"title\":\"A\",\"content\":\"B\"}],\"favorites\":[],\"wordNotes\":{}}"
        assertNotNull(parseExportJson(v1, 3_000L))
    }

    @Test fun toutesLesFormesSontRangeesDansLesCategories() {
        // Aucun mot perdu : la somme des formes rangées vaut le total embarqué.
        assertEquals(LexiqueFrancais.FORMES, LexiqueFrancais.FORM_COUNTS.values.sum())
        assertEquals(LexiqueFrancais.FORMES, LexiqueFrancais.NATURE_FORM_COUNTS.values.sum())
        // 22 catégories au total, compteurs réels définitions + formes.
        assertEquals(22, LexiqueFrancais.totalCategories)
        val counts = LexiqueFrancais.allCategoryCounts(BUILTIN_WORDS).toMap()
        assertEquals(22, counts.size)
        assertEquals(BUILTIN_WORDS.size + LexiqueFrancais.FORMES, counts.values.sum())
        assertEquals(65_107, counts["Verbes"])
        assertEquals(47_229, counts["Noms"])
        assertEquals(26_761, counts["Adjectifs"])
        assertEquals(271, counts["Traits de caractère"])
        assertEquals(40, counts["Expressions"])
        assertTrue("Lexique géant" !in counts)
    }

    @Test fun rangementParCategorieThematiqueOuNature() {
        // Lemme déjà défini : la forme rejoint sa catégorie thématique.
        assertEquals("Traits de caractère", LexiqueFrancais.categoryFor("bienveillance", "NOM"))
        assertEquals("Nature", LexiqueFrancais.categoryFor("vallée", "NOM"))
        // Lemme non défini : rangement par nature grammaticale.
        assertEquals("Noms", LexiqueFrancais.categoryFor("xylophone", "NOM"))
        assertEquals("Verbes", LexiqueFrancais.categoryFor("zigzaguer", "VER"))
        assertEquals("Adjectifs", LexiqueFrancais.categoryFor("zébré", "ADJ"))
        assertEquals("Adverbes", LexiqueFrancais.categoryFor("doucettement", "ADV"))
        assertEquals("Langue et grammaire", LexiqueFrancais.categoryFor("doucement", "ADV"))
        assertEquals("Mots-outils", LexiqueFrancais.categoryFor("chez", "PRE"))
        assertEquals("Autres formes", LexiqueFrancais.categoryFor("miaou", "ONO"))
        // La fiche d'une forme porte sa catégorie de rangement, pas un écran séparé.
        val entry = LexiqueFrancais.Entry(
            "vallées", "vallée", "NOM", "f", "p", "", "val-lées", "", "12.5"
        ).toWordEntry()
        assertEquals("Nature", entry.category)
        assertEquals("vallée", entry.synonyms)
    }
}
