package com.leafvibe.leaffrancais

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items as gridItems
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val store = AppStore(this)
        val previous = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, error ->
            try {
                store.saveCrash(
                    "LeafFrançais s'est fermée le ${java.util.Date()}\n" +
                        "${error.javaClass.simpleName} : ${error.message}\n" +
                        error.stackTrace.take(8).joinToString("\n") { "  at $it" }
                )
            } catch (_: Exception) { }
            previous?.uncaughtException(thread, error)
        }
        setContent { LeafFrancaisApp(store) }
    }
}

private enum class Screen(val label: String, val symbol: String) {
    DICO("Dictionnaire", "Aa"), CATEGORIES("Catégories", "▦"),
    REVISION("Révision", "↻"), NOTES("Notes", "✎"), REGLAGES("Réglages", "⚙")
}

private enum class FilterMode(val label: String) {
    TOUS("Tous"), FAVORIS("Favoris"), RECENTS("Récents"), MES_MOTS("Mes mots")
}

@Composable
private fun LeafFrancaisApp(store: AppStore) {
    val context = LocalContext.current
    val themeStore = remember { ThemeStore(context) }
    var theme by remember { mutableStateOf(themeStore.load()) }
    val loadResult = remember { store.loadMyWords() }
    val myWords = remember { mutableStateListOf<WordEntry>().apply { addAll(loadResult.words) } }
    val favorites = remember { mutableStateListOf<String>().apply { addAll(store.loadFavorites()) } }
    val history = remember { mutableStateListOf<String>().apply { addAll(store.loadHistory()) } }
    val wordNotes = remember { mutableStateMapOf<String, String>().apply { putAll(store.loadWordNotes()) } }
    val notes = remember { mutableStateListOf<NoteEntry>().apply { addAll(store.loadNotes()) } }

    var screen by remember { mutableStateOf(Screen.DICO) }
    var query by remember { mutableStateOf("") }
    var category by remember { mutableStateOf<String?>(null) }
    var filterMode by remember { mutableStateOf(FilterMode.TOUS) }
    var selectedWord by remember { mutableStateOf<WordEntry?>(null) }
    var editingWord by remember { mutableStateOf<WordEntry?>(null) }
    var addingWord by remember { mutableStateOf(false) }
    var editingNote by remember { mutableStateOf<NoteEntry?>(null) }
    var addingNote by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }

    val builtinKeys = remember { BUILTIN_WORDS.map { dedupeKey(it.word, it.definition) }.toSet() }
    val allWords: List<WordEntry> = BUILTIN_WORDS + myWords.filter { dedupeKey(it.word, it.definition) !in builtinKeys }

    fun toggleFavorite(word: WordEntry) {
        if (word.key in favorites) favorites.remove(word.key) else favorites.add(word.key)
        store.saveFavorites(favorites.toSet())
    }
    fun openWord(word: WordEntry) {
        selectedWord = word
        history.remove(word.key); history.add(0, word.key)
        while (history.size > 50) history.removeAt(history.lastIndex)
        store.saveHistory(history)
    }

    val exportLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/json")
    ) { uri: Uri? ->
        if (uri != null) {
            try {
                val json = buildExportJson(ExportData(myWords.toList(), notes.toList(), favorites.toSet(), wordNotes.toMap()))
                context.contentResolver.openOutputStream(uri)?.use { it.write(json.toByteArray(Charsets.UTF_8)) }
                message = "Export réussi : ${myWords.size} mot(s), ${notes.size} note(s), ${favorites.size} favori(s)."
            } catch (e: Exception) { message = "Export impossible : ${e.message}" }
        }
    }
    val importLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            try {
                val text = context.contentResolver.openInputStream(uri)?.bufferedReader(Charsets.UTF_8)?.readText()
                    ?: throw IllegalStateException("Fichier illisible")
                val data = parseExportJson(text, System.currentTimeMillis())
                    ?: throw IllegalStateException("Ce fichier n'est pas un export LeafFrançais reconnu")
                val (mergedWords, addedWords) = mergeMyWords(myWords.toList(), data.myWords)
                myWords.clear(); myWords.addAll(mergedWords); store.saveMyWords(myWords.toList())
                val (mergedNotes, addedNotes) = mergeNotes(notes.toList(), data.notes)
                notes.clear(); notes.addAll(mergedNotes); store.saveNotes(notes.toList())
                var addedFavorites = 0
                data.favorites.forEach { if (it !in favorites) { favorites.add(it); addedFavorites++ } }
                store.saveFavorites(favorites.toSet())
                var addedWordNotes = 0
                data.wordNotes.forEach { (k, v) -> if (wordNotes[k].isNullOrBlank()) { wordNotes[k] = v; addedWordNotes++ } }
                store.saveWordNotes(wordNotes.toMap())
                message = "Import terminé sans doublons : +$addedWords mot(s), +$addedNotes note(s), " +
                    "+$addedFavorites favori(s), +$addedWordNotes note(s) de mot."
            } catch (e: Exception) { message = "Import impossible : ${e.message}" }
        }
    }

    MaterialTheme(colorScheme = appColorScheme(theme)) {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            bottomBar = {
                NavigationBar {
                    Screen.entries.forEach { s ->
                        NavigationBarItem(
                            selected = screen == s,
                            onClick = { screen = s },
                            icon = { Text(s.symbol, style = MaterialTheme.typography.titleMedium) },
                            label = { Text(s.label) }
                        )
                    }
                }
            }
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)) {
                Spacer(Modifier.height(12.dp))
                Text("LeafFrançais", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                Text(
                    "${allWords.size} mots hors ligne · ${categoriesWithCounts(allWords).size} catégories · tes mots restent sur ton téléphone",
                    style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary
                )
                if (loadResult.unreadableOld > 0) {
                    Spacer(Modifier.height(8.dp))
                    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)) {
                        Text(
                            "${loadResult.unreadableOld} ancien(s) mot(s) n'ont pas pu être relus. " +
                                "Rien n'a été effacé : l'ancien enregistrement est conservé intact dans l'application.",
                            Modifier.padding(12.dp), style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
                message?.let { msg ->
                    Spacer(Modifier.height(8.dp))
                    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(msg, Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
                            TextButton(onClick = { message = null }) { Text("OK") }
                        }
                    }
                }
                Spacer(Modifier.height(10.dp))
                when (screen) {
                    Screen.DICO -> DicoScreen(
                        allWords = allWords, myWords = myWords.toList(),
                        query = query, onQuery = { query = it },
                        category = category, onCategory = { category = it },
                        filterMode = filterMode, onFilterMode = { filterMode = it },
                        favorites = favorites.toSet(), history = history.toList(),
                        onOpen = { openWord(it) }, onToggleFavorite = { toggleFavorite(it) },
                        onAddWord = { addingWord = true }
                    )
                    Screen.CATEGORIES -> CategoriesScreen(allWords) { chosen ->
                        category = chosen; filterMode = FilterMode.TOUS; query = ""; screen = Screen.DICO
                    }
                    Screen.REVISION -> RevisionScreen(allWords, favorites.toSet())
                    Screen.NOTES -> NotesScreen(
                        notes = notes.toList(),
                        onAdd = { addingNote = true },
                        onEdit = { editingNote = it }
                    )
                    Screen.REGLAGES -> SettingsScreen(
                        theme = theme,
                        onTheme = { theme = it; themeStore.save(it) },
                        myWordsCount = myWords.size, notesCount = notes.size,
                        favoritesCount = favorites.size, totalWords = allWords.size,
                        crash = store.loadCrash(),
                        onClearCrash = { store.clearCrash(); message = "Journal de plantage effacé." },
                        onExport = { exportLauncher.launch("leaffrancais-export.json") },
                        onImport = { importLauncher.launch(arrayOf("application/json", "text/plain", "*/*")) }
                    )
                }
            }
        }

        selectedWord?.let { word ->
            WordDialog(
                word = word,
                isFavorite = word.key in favorites,
                note = wordNotes[word.key].orEmpty(),
                onToggleFavorite = { toggleFavorite(word) },
                onSaveNote = { text ->
                    if (text.isBlank()) wordNotes.remove(word.key) else wordNotes[word.key] = text
                    store.saveWordNotes(wordNotes.toMap())
                    message = "Note enregistrée pour « ${word.word} »."
                },
                onEdit = if (word.mine) ({ selectedWord = null; editingWord = word }) else null,
                onDelete = if (word.mine) ({
                    myWords.removeAll { it.id == word.id }; store.saveMyWords(myWords.toList())
                    selectedWord = null; message = "Mot « ${word.word} » supprimé de Mes mots."
                }) else null,
                onClose = { selectedWord = null }
            )
        }
        if (addingWord || editingWord != null) {
            WordFormDialog(
                initial = editingWord,
                onSave = { saved ->
                    if (editingWord != null) {
                        val idx = myWords.indexOfFirst { it.id == saved.id }
                        if (idx >= 0) myWords[idx] = saved
                        message = "Mot « ${saved.word} » modifié."
                    } else {
                        myWords.add(0, saved)
                        message = "Mot « ${saved.word} » ajouté à Mes mots."
                    }
                    store.saveMyWords(myWords.toList())
                    addingWord = false; editingWord = null
                },
                onClose = { addingWord = false; editingWord = null }
            )
        }
        if (addingNote || editingNote != null) {
            NoteFormDialog(
                initial = editingNote,
                onSave = { saved ->
                    if (editingNote != null) {
                        val idx = notes.indexOfFirst { it.id == saved.id }
                        if (idx >= 0) notes[idx] = saved
                        message = "Note modifiée."
                    } else {
                        notes.add(0, saved); message = "Note ajoutée."
                    }
                    store.saveNotes(notes.toList())
                    addingNote = false; editingNote = null
                },
                onDelete = editingNote?.let { note ->
                    {
                        notes.removeAll { it.id == note.id }; store.saveNotes(notes.toList())
                        editingNote = null; message = "Note supprimée."
                    }
                },
                onClose = { addingNote = false; editingNote = null }
            )
        }
    }
}

@Composable
private fun DicoScreen(
    allWords: List<WordEntry>, myWords: List<WordEntry>,
    query: String, onQuery: (String) -> Unit,
    category: String?, onCategory: (String?) -> Unit,
    filterMode: FilterMode, onFilterMode: (FilterMode) -> Unit,
    favorites: Set<String>, history: List<String>,
    onOpen: (WordEntry) -> Unit, onToggleFavorite: (WordEntry) -> Unit,
    onAddWord: () -> Unit
) {
    val epochDay = System.currentTimeMillis() / 86_400_000L
    val wordOfDay = remember(epochDay, allWords.size) { wordOfDay(BUILTIN_WORDS, epochDay) }
    val base = when (filterMode) {
        FilterMode.TOUS -> allWords
        FilterMode.FAVORIS -> allWords.filter { it.key in favorites }
        FilterMode.RECENTS -> history.mapNotNull { key -> allWords.firstOrNull { it.key == key } }
        FilterMode.MES_MOTS -> myWords
    }
    val results = if (filterMode == FilterMode.RECENTS && query.isBlank() && category == null) base
        else searchWords(base, query, category)

    Column(Modifier.fillMaxSize()) {
        if (query.isBlank() && category == null && filterMode == FilterMode.TOUS && wordOfDay != null) {
            Card(
                Modifier.fillMaxWidth().clickable { onOpen(wordOfDay) },
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(Modifier.padding(14.dp)) {
                    Text("Mot du jour", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
                    Text(wordOfDay.word, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text(wordOfDay.definition, style = MaterialTheme.typography.bodyMedium)
                }
            }
            Spacer(Modifier.height(10.dp))
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = query, onValueChange = onQuery, modifier = Modifier.weight(1f),
                label = { Text("Rechercher un mot, sans accents si tu veux") }, singleLine = true
            )
            Spacer(Modifier.width(8.dp))
            Button(onClick = onAddWord) { Text("+ Mot") }
        }
        Spacer(Modifier.height(8.dp))
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterMode.entries.forEach { mode ->
                FilterChip(
                    selected = filterMode == mode, onClick = { onFilterMode(mode) },
                    label = { Text(mode.label) }
                )
            }
            if (category != null) {
                FilterChip(selected = true, onClick = { onCategory(null) }, label = { Text("$category ✕") })
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(
            when {
                results.isEmpty() && filterMode == FilterMode.FAVORIS -> "Aucun favori pour l'instant : touche l'étoile d'un mot pour le garder ici."
                results.isEmpty() && filterMode == FilterMode.RECENTS -> "Aucun mot consulté pour l'instant."
                results.isEmpty() && filterMode == FilterMode.MES_MOTS -> "Tu n'as pas encore ajouté de mot personnel. Touche « + Mot »."
                results.isEmpty() -> "Aucun mot trouvé pour « $query »."
                else -> "${results.size} mot(s)"
            },
            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(6.dp))
        LazyColumn(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(results, key = { it.id + "|" + it.key }) { word ->
                WordCard(word, word.key in favorites, { onOpen(word) }, { onToggleFavorite(word) })
            }
            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun WordCard(word: WordEntry, isFavorite: Boolean, onOpen: () -> Unit, onToggleFavorite: () -> Unit) {
    Card(Modifier.fillMaxWidth().clickable { onOpen() }) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(12.dp).clip(CircleShape).background(categoryColor(word.category)))
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(word.word, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    if (word.mine) {
                        Spacer(Modifier.width(8.dp))
                        Text(
                            "Mon mot", style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
                Text("${word.nature} · ${word.category}", style = MaterialTheme.typography.labelMedium,
                    color = categoryColor(word.category))
                Text(word.definition, style = MaterialTheme.typography.bodyMedium, maxLines = 2)
            }
            TextButton(onClick = onToggleFavorite) {
                Text(if (isFavorite) "★" else "☆", style = MaterialTheme.typography.titleLarge,
                    color = if (isFavorite) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun CategoriesScreen(allWords: List<WordEntry>, onChoose: (String) -> Unit) {
    val categories = categoriesWithCounts(allWords)
    Column(Modifier.fillMaxSize()) {
        Text("Catégories de mots", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text("Touche une catégorie pour voir ses mots.", style = MaterialTheme.typography.bodySmall)
        Spacer(Modifier.height(10.dp))
        LazyVerticalGrid(
            columns = GridCells.Adaptive(150.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            gridItems(categories, key = { it.first }) { (name, count) ->
                Card(Modifier.clickable { onChoose(name) }) {
                    Column(Modifier.padding(14.dp)) {
                        Box(Modifier.size(16.dp).clip(CircleShape).background(categoryColor(name)))
                        Spacer(Modifier.height(8.dp))
                        Text(name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("$count mot(s)", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun RevisionScreen(allWords: List<WordEntry>, favorites: Set<String>) {
    var mode by remember { mutableStateOf("cartes") }
    var favoritesOnly by remember { mutableStateOf(false) }
    val pool = if (favoritesOnly) allWords.filter { it.key in favorites } else allWords
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Text("Révision", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text("Cartes mémoire et quiz pour retenir les mots, hors ligne.", style = MaterialTheme.typography.bodySmall)
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = mode == "cartes", onClick = { mode = "cartes" }, label = { Text("Cartes mémoire") })
            FilterChip(selected = mode == "quiz", onClick = { mode = "quiz" }, label = { Text("Quiz") })
            FilterChip(
                selected = favoritesOnly, onClick = { favoritesOnly = !favoritesOnly },
                label = { Text("Mes favoris (${favorites.size})") }
            )
        }
        Spacer(Modifier.height(14.dp))
        if (pool.size < 4) {
            Text("Il faut au moins 4 mots dans cette sélection pour réviser. Ajoute des favoris avec l'étoile, ou décoche « Mes favoris ».")
        } else if (mode == "cartes") {
            Flashcards(pool)
        } else {
            Quiz(pool)
        }
        Spacer(Modifier.height(20.dp))
    }
}

@Composable
private fun Flashcards(pool: List<WordEntry>) {
    var seed by remember(pool.size) { mutableIntStateOf(Random.nextInt()) }
    var revealed by remember { mutableStateOf(false) }
    var known by remember { mutableIntStateOf(0) }
    var seen by remember { mutableIntStateOf(0) }
    val word = remember(seed, pool.size) { pool[Random(seed).nextInt(pool.size)] }
    Card(Modifier.fillMaxWidth().clickable { revealed = !revealed }) {
        Column(Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(word.category, style = MaterialTheme.typography.labelLarge, color = categoryColor(word.category))
            Spacer(Modifier.height(8.dp))
            Text(word.word, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text(word.nature, style = MaterialTheme.typography.bodySmall)
            Spacer(Modifier.height(14.dp))
            if (revealed) {
                Text(word.definition, style = MaterialTheme.typography.bodyLarge)
                if (word.example.isNotBlank()) {
                    Spacer(Modifier.height(8.dp))
                    Text("« ${word.example} »", style = MaterialTheme.typography.bodyMedium)
                }
            } else {
                Text("Touche la carte pour voir la définition.", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
    Spacer(Modifier.height(12.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = { seen++; known++; revealed = false; seed = Random.nextInt() }, Modifier.weight(1f)) {
            Text("Je savais")
        }
        OutlinedButton(onClick = { seen++; revealed = false; seed = Random.nextInt() }, Modifier.weight(1f)) {
            Text("À revoir")
        }
    }
    Spacer(Modifier.height(8.dp))
    Text("Session : $known su(s) sur $seen carte(s).", style = MaterialTheme.typography.bodySmall)
}

@Composable
private fun Quiz(pool: List<WordEntry>) {
    var seed by remember(pool.size) { mutableIntStateOf(Random.nextInt()) }
    var answered by remember { mutableStateOf<String?>(null) }
    var score by remember { mutableIntStateOf(0) }
    var total by remember { mutableIntStateOf(0) }
    val correct = remember(seed, pool.size) { pool[Random(seed).nextInt(pool.size)] }
    val choices = remember(seed, pool.size) { quizChoices(pool, correct, seed.toLong()) }
    Text("Quel mot correspond à cette définition ?", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Spacer(Modifier.height(8.dp))
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(correct.category, style = MaterialTheme.typography.labelLarge, color = categoryColor(correct.category))
            Spacer(Modifier.height(6.dp))
            Text(correct.definition, style = MaterialTheme.typography.bodyLarge)
            if (correct.example.isNotBlank() && answered != null) {
                Spacer(Modifier.height(8.dp))
                Text("« ${correct.example} »", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
    Spacer(Modifier.height(12.dp))
    choices.forEach { choice ->
        val isCorrect = choice.key == correct.key
        val chosen = answered == choice.key
        val container = when {
            answered == null -> MaterialTheme.colorScheme.surface
            isCorrect -> MaterialTheme.colorScheme.primaryContainer
            chosen -> MaterialTheme.colorScheme.errorContainer
            else -> MaterialTheme.colorScheme.surface
        }
        Card(
            Modifier.fillMaxWidth().padding(bottom = 8.dp).clickable(enabled = answered == null) {
                answered = choice.key; total++; if (isCorrect) score++
            },
            colors = CardDefaults.cardColors(containerColor = container)
        ) {
            Text(
                choice.word + when {
                    answered != null && isCorrect -> "  ✓"
                    answered != null && chosen -> "  ✕"
                    else -> ""
                },
                Modifier.padding(14.dp), style = MaterialTheme.typography.titleMedium
            )
        }
    }
    if (answered != null) {
        Text(
            if (answered == correct.key) "Bravo, c'est « ${correct.word} »." else "C'était « ${correct.word} ».",
            style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(8.dp))
        Button(onClick = { answered = null; seed = Random.nextInt() }, Modifier.fillMaxWidth()) {
            Text("Question suivante")
        }
    }
    Spacer(Modifier.height(8.dp))
    Text("Score de la session : $score / $total", style = MaterialTheme.typography.bodySmall)
}

@Composable
private fun NotesScreen(notes: List<NoteEntry>, onAdd: () -> Unit, onEdit: (NoteEntry) -> Unit) {
    var query by remember { mutableStateOf("") }
    val results = notes.filter {
        query.isBlank() || normalize(it.title).contains(normalize(query)) ||
            normalize(it.content).contains(normalize(query)) || normalize(it.category).contains(normalize(query))
    }.sortedByDescending { it.updated }
    Column(Modifier.fillMaxSize()) {
        Text("Mes notes de langue", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text("Règles que tu confonds, phrases que tu aimes, idées de mots…", style = MaterialTheme.typography.bodySmall)
        Spacer(Modifier.height(10.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(query, { query = it }, Modifier.weight(1f),
                label = { Text("Rechercher dans mes notes") }, singleLine = true)
            Spacer(Modifier.width(8.dp))
            Button(onClick = onAdd) { Text("+ Note") }
        }
        Spacer(Modifier.height(10.dp))
        if (results.isEmpty()) {
            Text(if (notes.isEmpty()) "Aucune note pour l'instant. Touche « + Note » pour commencer."
                else "Aucune note trouvée pour « $query ».")
        }
        LazyColumn(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(results, key = { it.id }) { note ->
                Card(Modifier.fillMaxWidth().clickable { onEdit(note) }) {
                    Column(Modifier.padding(14.dp)) {
                        Text(note.title.ifBlank { "Sans titre" }, style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold)
                        Text(note.category, style = MaterialTheme.typography.labelMedium,
                            color = categoryColor(note.category))
                        Text(note.content, style = MaterialTheme.typography.bodyMedium, maxLines = 3)
                    }
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun SettingsScreen(
    theme: ThemeSettings, onTheme: (ThemeSettings) -> Unit,
    myWordsCount: Int, notesCount: Int, favoritesCount: Int, totalWords: Int,
    crash: String?, onClearCrash: () -> Unit,
    onExport: () -> Unit, onImport: () -> Unit
) {
    var hex by remember { mutableStateOf(theme.accentArgb?.let { Color(it).toHex() } ?: "") }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Text("Réglages", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        Text("Couleurs de LeafFrançais", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Text("Palette signature « Tricolore douce » ou autre palette, clair, sombre ou automatique.",
            style = MaterialTheme.typography.bodySmall)
        Spacer(Modifier.height(8.dp))
        AppPalettes.all.forEach { palette ->
            Card(
                Modifier.fillMaxWidth().padding(bottom = 8.dp)
                    .clickable { onTheme(theme.copy(paletteId = palette.id)) },
                colors = CardDefaults.cardColors(
                    containerColor = if (theme.paletteId == palette.id)
                        MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
                )
            ) {
                Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    listOf(palette.lightPrimary, palette.accent, palette.darkBackground).forEach { color ->
                        Box(Modifier.size(20.dp).clip(CircleShape).background(color))
                        Spacer(Modifier.width(6.dp))
                    }
                    Spacer(Modifier.width(6.dp))
                    Text(palette.name, style = MaterialTheme.typography.titleMedium)
                    if (theme.paletteId == palette.id) Text("  ✓", fontWeight = FontWeight.Bold)
                }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ThemeMode.entries.forEach { mode ->
                FilterChip(selected = theme.mode == mode,
                    onClick = { onTheme(theme.copy(mode = mode)) }, label = { Text(mode.label) })
            }
        }
        Spacer(Modifier.height(14.dp))
        Text("Couleur d'accent libre", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            AppPalettes.swatches.forEach { color ->
                Box(
                    Modifier.size(36.dp).clip(CircleShape).background(color)
                        .clickable { onTheme(theme.copy(accentArgb = color.toArgb())); hex = color.toHex() }
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(hex, { hex = it }, Modifier.weight(1f),
                label = { Text("Accent en hexadécimal, ex. #D94F45") }, singleLine = true)
            Spacer(Modifier.width(8.dp))
            Button(onClick = { parseHexColor(hex)?.let { onTheme(theme.copy(accentArgb = it.toArgb())) } }) {
                Text("Appliquer")
            }
        }
        TextButton(onClick = { onTheme(theme.copy(accentArgb = null)); hex = "" }) {
            Text("Revenir à l'accent de la palette")
        }
        Spacer(Modifier.height(16.dp))
        Text("Mes données", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Text(
            "$totalWords mots au total, dont $myWordsCount mot(s) personnel(s), " +
                "$notesCount note(s), $favoritesCount favori(s). Tout reste sur ton téléphone.",
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(Modifier.height(8.dp))
        Button(onClick = onExport, Modifier.fillMaxWidth()) {
            Text("Exporter mes mots et notes (JSON)")
        }
        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = onImport, Modifier.fillMaxWidth()) {
            Text("Importer un export LeafFrançais (sans doublons)")
        }
        Spacer(Modifier.height(16.dp))
        Text("À propos", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Text(
            "LeafFrançais 0.2.0. Dictionnaire hors ligne : définitions et exemples rédigés " +
                "spécialement pour l'application, aucun dictionnaire commercial copié. " +
                "Tes anciens mots sont relus dans leur format d'origine et conservés sans perte.",
            style = MaterialTheme.typography.bodyMedium
        )
        if (crash != null) {
            Spacer(Modifier.height(16.dp))
            Text("Dernier plantage enregistré", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)) {
                Text(crash, Modifier.padding(12.dp), style = MaterialTheme.typography.bodySmall)
            }
            TextButton(onClick = onClearCrash) { Text("Effacer ce journal") }
        }
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun WordDialog(
    word: WordEntry, isFavorite: Boolean, note: String,
    onToggleFavorite: () -> Unit, onSaveNote: (String) -> Unit,
    onEdit: (() -> Unit)?, onDelete: (() -> Unit)?, onClose: () -> Unit
) {
    var noteText by remember(word.key) { mutableStateOf(note) }
    AlertDialog(
        onDismissRequest = onClose,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(12.dp).clip(CircleShape).background(categoryColor(word.category)))
                Spacer(Modifier.width(8.dp))
                Text(word.word, fontWeight = FontWeight.Bold)
            }
        },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                Text("${word.nature} · ${word.category}" +
                    if (word.collection.isNotBlank()) " · ${word.collection}" else "",
                    style = MaterialTheme.typography.labelLarge, color = categoryColor(word.category))
                Spacer(Modifier.height(8.dp))
                Text(word.definition, style = MaterialTheme.typography.bodyLarge)
                if (word.example.isNotBlank()) {
                    Spacer(Modifier.height(10.dp))
                    Text("Exemple", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    Text("« ${word.example} »", style = MaterialTheme.typography.bodyMedium)
                }
                if (word.synonyms.isNotBlank()) {
                    Spacer(Modifier.height(10.dp))
                    Text("Synonymes", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    Text(word.synonyms, style = MaterialTheme.typography.bodyMedium)
                }
                if (word.antonyms.isNotBlank()) {
                    Spacer(Modifier.height(10.dp))
                    Text("Contraires", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    Text(word.antonyms, style = MaterialTheme.typography.bodyMedium)
                }
                Spacer(Modifier.height(14.dp))
                OutlinedTextField(noteText, { noteText = it }, Modifier.fillMaxWidth(),
                    label = { Text("Ma note sur ce mot") }, minLines = 2)
                TextButton(onClick = { onSaveNote(noteText) }) { Text("Enregistrer ma note") }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = onToggleFavorite) {
                        Text(if (isFavorite) "★ Favori" else "☆ Ajouter aux favoris")
                    }
                }
                if (onEdit != null || onDelete != null) {
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        if (onEdit != null) OutlinedButton(onClick = onEdit) { Text("Modifier") }
                        if (onDelete != null) TextButton(onClick = onDelete) {
                            Text("Supprimer", color = MaterialTheme.colorScheme.error)
                        }
                    }
                }
            }
        },
        confirmButton = { Button(onClick = onClose) { Text("Fermer") } }
    )
}

@Composable
private fun WordFormDialog(initial: WordEntry?, onSave: (WordEntry) -> Unit, onClose: () -> Unit) {
    var word by remember { mutableStateOf(initial?.word ?: "") }
    var definition by remember { mutableStateOf(initial?.definition ?: "") }
    var nature by remember { mutableStateOf(initial?.nature ?: "nom") }
    var category by remember { mutableStateOf(initial?.category ?: "Mes mots") }
    var collection by remember { mutableStateOf(initial?.collection ?: "Mes mots") }
    var example by remember { mutableStateOf(initial?.example ?: "") }
    var synonyms by remember { mutableStateOf(initial?.synonyms ?: "") }
    var antonyms by remember { mutableStateOf(initial?.antonyms ?: "") }
    AlertDialog(
        onDismissRequest = onClose,
        title = { Text(if (initial == null) "Ajouter mon mot" else "Modifier mon mot", fontWeight = FontWeight.Bold) },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(word, { word = it }, Modifier.fillMaxWidth(),
                    label = { Text("Mot ou expression") }, singleLine = true)
                OutlinedTextField(definition, { definition = it }, Modifier.fillMaxWidth(),
                    label = { Text("Définition / explication") }, minLines = 2)
                OutlinedTextField(nature, { nature = it }, Modifier.fillMaxWidth(),
                    label = { Text("Nature (nom, verbe, adjectif…)") }, singleLine = true)
                OutlinedTextField(category, { category = it }, Modifier.fillMaxWidth(),
                    label = { Text("Catégorie") }, singleLine = true)
                OutlinedTextField(collection, { collection = it }, Modifier.fillMaxWidth(),
                    label = { Text("Collection") }, singleLine = true)
                OutlinedTextField(example, { example = it }, Modifier.fillMaxWidth(),
                    label = { Text("Exemple (facultatif)") })
                OutlinedTextField(synonyms, { synonyms = it }, Modifier.fillMaxWidth(),
                    label = { Text("Synonymes (facultatif)") }, singleLine = true)
                OutlinedTextField(antonyms, { antonyms = it }, Modifier.fillMaxWidth(),
                    label = { Text("Contraires (facultatif)") }, singleLine = true)
            }
        },
        confirmButton = {
            Button(
                enabled = word.isNotBlank() && definition.isNotBlank(),
                onClick = {
                    onSave(WordEntry(
                        id = initial?.id ?: "mine-${System.currentTimeMillis()}",
                        word = word.trim(), nature = nature.trim().ifBlank { "mot" },
                        category = category.trim().ifBlank { "Mes mots" },
                        definition = definition.trim(), example = example.trim(),
                        synonyms = synonyms.trim(), antonyms = antonyms.trim(),
                        collection = collection.trim().ifBlank { "Mes mots" }, mine = true
                    ))
                }
            ) { Text("Enregistrer") }
        },
        dismissButton = { TextButton(onClick = onClose) { Text("Annuler") } }
    )
}

@Composable
private fun NoteFormDialog(
    initial: NoteEntry?, onSave: (NoteEntry) -> Unit,
    onDelete: (() -> Unit)?, onClose: () -> Unit
) {
    var title by remember { mutableStateOf(initial?.title ?: "") }
    var content by remember { mutableStateOf(initial?.content ?: "") }
    var category by remember { mutableStateOf(initial?.category ?: "Langue") }
    AlertDialog(
        onDismissRequest = onClose,
        title = { Text(if (initial == null) "Nouvelle note de langue" else "Modifier la note", fontWeight = FontWeight.Bold) },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(title, { title = it }, Modifier.fillMaxWidth(),
                    label = { Text("Titre") }, singleLine = true)
                OutlinedTextField(content, { content = it }, Modifier.fillMaxWidth(),
                    label = { Text("Ma note") }, minLines = 4)
                OutlinedTextField(category, { category = it }, Modifier.fillMaxWidth(),
                    label = { Text("Catégorie") }, singleLine = true)
                if (onDelete != null) {
                    TextButton(onClick = onDelete) {
                        Text("Supprimer cette note", color = MaterialTheme.colorScheme.error)
                    }
                }
            }
        },
        confirmButton = {
            Button(
                enabled = title.isNotBlank() || content.isNotBlank(),
                onClick = {
                    onSave(NoteEntry(
                        id = initial?.id ?: System.currentTimeMillis(),
                        title = title.trim(), content = content.trim(),
                        category = category.trim().ifBlank { "Langue" },
                        updated = System.currentTimeMillis()
                    ))
                }
            ) { Text("Enregistrer") }
        },
        dismissButton = { TextButton(onClick = onClose) { Text("Annuler") } }
    )
}
