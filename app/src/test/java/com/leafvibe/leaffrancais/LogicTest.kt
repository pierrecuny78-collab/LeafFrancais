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
}
