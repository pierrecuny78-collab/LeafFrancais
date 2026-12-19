package com.leafvibe.leaffrancais

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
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
import androidx.compose.material3.Checkbox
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
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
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
        try {
            setContent { LeafFrancaisApp(store) }
        } catch (error: Throwable) {
            // Écran d'erreur en vues Android simples, sans Compose :
            // si la couche d'interface fautive casse, l'app explique au lieu de se fermer.
            val detail = "${error.javaClass.simpleName} : ${error.message}\n" +
                error.stackTrace.take(8).joinToString("\n") { "  at $it" }
            try { store.saveCrash("LeafFrançais : erreur d'ouverture le ${java.util.Date()}\n$detail") }
            catch (_: Exception) { }
            showPlainErrorScreen(detail)
        }
    }

    private fun showPlainErrorScreen(detail: String) {
        val padding = (24 * resources.displayMetrics.density).toInt()
        val messageView = android.widget.TextView(this).apply {
            text = "LeafFrançais n'a pas pu s'ouvrir.\n\n" +
                "Tes mots et tes notes sont conservés sur le téléphone : " +
                "ne désinstalle pas l'application.\n\n" +
                "Fais une capture d'écran de ce message et envoie-la.\n\n$detail"
            textSize = 16f
            setPadding(padding, padding, padding, padding)
        }
        val retry = android.widget.Button(this).apply {
            text = "Réessayer"
            setOnClickListener { recreate() }
        }
        val column = android.widget.LinearLayout(this).apply {
            orientation = android.widget.LinearLayout.VERTICAL
            addView(retry)
            addView(messageView)
        }
        setContentView(android.widget.ScrollView(this).apply { addView(column) })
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
    var undoAction by remember { mutableStateOf<(() -> Unit)?>(null) }
    val trashWords = remember { mutableStateListOf<WordEntry>().apply { addAll(store.loadTrashWords()) } }
    val trashNotes = remember { mutableStateListOf<NoteEntry>().apply { addAll(store.loadTrashNotes()) } }
    val reviewBoxes = remember { mutableStateMapOf<String, Int>().apply { putAll(store.loadReviewBoxes()) } }
    var compact by remember { mutableStateOf(store.uiBoolean("compact", false)) }
    var gridMode by remember { mutableStateOf(store.uiBoolean("grid", false)) }
    var calmMode by remember { mutableStateOf(store.uiBoolean("calm", false)) }
    var textScaleIdx by remember { mutableIntStateOf(store.uiInt("textscale", 1)) }
    var welcome by remember { mutableStateOf(store.uiString("welcome", "")) }
    var sortMode by remember { mutableStateOf(store.uiString("sort", "alpha")) }
    var letter by remember { mutableStateOf<String?>(null) }
    var traitFilter by remember { mutableStateOf<String?>(null) }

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
      val density = LocalDensity.current
      val fontScale = listOf(0.9f, 1.0f, 1.15f, 1.3f)[textScaleIdx.coerceIn(0, 3)]
      CompositionLocalProvider(LocalDensity provides Density(density.density, fontScale)) {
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
                if (welcome.isNotBlank()) {
                    Text(welcome, style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary)
                }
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
                            if (undoAction != null) {
                                TextButton(onClick = { undoAction?.invoke(); undoAction = null; message = null }) {
                                    Text("Annuler")
                                }
                            }
                            TextButton(onClick = { message = null; undoAction = null }) { Text("OK") }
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
                        compact = compact, gridMode = gridMode, calmMode = calmMode, sortMode = sortMode,
                        letter = letter, onLetter = { letter = it },
                        traitFilter = traitFilter, onTraitFilter = { traitFilter = it },
                        onOpen = { openWord(it) }, onToggleFavorite = { toggleFavorite(it) },
                        onAddWord = { addingWord = true },
                        onDeleteWords = { toDelete ->
                            myWords.removeAll { w -> toDelete.any { it.id == w.id } }
                            store.saveMyWords(myWords.toList())
                            trashWords.addAll(0, toDelete); store.saveTrashWords(trashWords.toList())
                            message = "${toDelete.size} mot(s) mis à la corbeille (récupérables dans Réglages)."
                            undoAction = {
                                trashWords.removeAll { w -> toDelete.any { it.id == w.id } }
                                store.saveTrashWords(trashWords.toList())
                                myWords.addAll(0, toDelete); store.saveMyWords(myWords.toList())
                            }
                        }
                    )
                    Screen.CATEGORIES -> CategoriesScreen(allWords) { chosen ->
                        category = chosen; filterMode = FilterMode.TOUS; query = ""; screen = Screen.DICO
                    }
                    Screen.REVISION -> RevisionScreen(
                        allWords, favorites.toSet(), reviewBoxes.toMap(),
                        onReview = { word, known ->
                            reviewBoxes[word.key] = if (known) ((reviewBoxes[word.key] ?: 1) + 1).coerceAtMost(5) else 1
                            store.saveReviewBoxes(reviewBoxes.toMap())
                            store.addStat("cards_seen"); if (known) store.addStat("cards_known")
                        },
                        onQuizAnswer = { correct ->
                            store.addStat("quiz_total"); if (correct) store.addStat("quiz_score")
                        }
                    )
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
                        compact = compact, onCompact = { compact = it; store.saveUi("compact", it) },
                        gridMode = gridMode, onGridMode = { gridMode = it; store.saveUi("grid", it) },
                        calmMode = calmMode, onCalmMode = { calmMode = it; store.saveUi("calm", it) },
                        textScaleIdx = textScaleIdx,
                        onTextScale = { textScaleIdx = it; store.saveUi("textscale", it) },
                        welcome = welcome, onWelcome = { welcome = it; store.saveUi("welcome", it) },
                        sortMode = sortMode, onSortMode = { sortMode = it; store.saveUi("sort", it) },
                        trashWords = trashWords.toList(), trashNotes = trashNotes.toList(),
                        onRestoreWord = { word ->
                            trashWords.removeAll { it.id == word.id }; store.saveTrashWords(trashWords.toList())
                            myWords.add(0, word); store.saveMyWords(myWords.toList())
                            message = "Mot « ${word.word} » restauré."
                        },
                        onRestoreNote = { note ->
                            trashNotes.removeAll { it.id == note.id }; store.saveTrashNotes(trashNotes.toList())
                            notes.add(0, note); store.saveNotes(notes.toList())
                            message = "Note restaurée."
                        },
                        onEmptyTrash = {
                            trashWords.clear(); store.saveTrashWords(emptyList())
                            trashNotes.clear(); store.saveTrashNotes(emptyList())
                            message = "Corbeille vidée définitivement."
                        },
                        historyCount = history.size,
                        onClearHistory = { history.clear(); store.saveHistory(emptyList()); message = "Historique effacé." },
                        statsText = "Cartes vues : ${store.stat("cards_seen")} (sues : ${store.stat("cards_known")}) · " +
                            "Quiz : ${store.stat("quiz_score")} bonne(s) réponse(s) sur ${store.stat("quiz_total")}",
                        onClearCrash = { store.clearCrash(); message = "Journal de plantage effacé." },
                        onExport = { exportLauncher.launch("leaffrancais-export.json") },
                        onImport = { importLauncher.launch(arrayOf("application/json", "text/plain", "*/*")) }
                    )
                }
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
                    trashWords.add(0, word); store.saveTrashWords(trashWords.toList())
                    selectedWord = null
                    message = "Mot « ${word.word} » mis à la corbeille."
                    undoAction = {
                        trashWords.removeAll { it.id == word.id }; store.saveTrashWords(trashWords.toList())
                        myWords.add(0, word); store.saveMyWords(myWords.toList())
                    }
                }) else null,
                related = { name -> allWords.firstOrNull { it.key == normalize(name) } },
                onOpenRelated = { openWord(it) },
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
                        trashNotes.add(0, note); store.saveTrashNotes(trashNotes.toList())
                        editingNote = null; message = "Note mise à la corbeille."
                        undoAction = {
                            trashNotes.removeAll { it.id == note.id }; store.saveTrashNotes(trashNotes.toList())
                            notes.add(0, note); store.saveNotes(notes.toList())
                        }
                    }
                },
                onClose = { addingNote = false; editingNote = null }
            )
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun DicoScreen(
    allWords: List<WordEntry>, myWords: List<WordEntry>,
    query: String, onQuery: (String) -> Unit,
    category: String?, onCategory: (String?) -> Unit,
    filterMode: FilterMode, onFilterMode: (FilterMode) -> Unit,
    favorites: Set<String>, history: List<String>,
    compact: Boolean, gridMode: Boolean, calmMode: Boolean, sortMode: String,
    letter: String?, onLetter: (String?) -> Unit,
    traitFilter: String?, onTraitFilter: (String?) -> Unit,
    onOpen: (WordEntry) -> Unit, onToggleFavorite: (WordEntry) -> Unit,
    onAddWord: () -> Unit, onDeleteWords: (List<WordEntry>) -> Unit
) {
    val epochDay = System.currentTimeMillis() / 86_400_000L
    val wordOfDay = remember(epochDay, allWords.size) { wordOfDay(BUILTIN_WORDS, epochDay) }
    var selectionMode by remember { mutableStateOf(false) }
    val selectedIds = remember { mutableStateListOf<String>() }
    val base = when (filterMode) {
        FilterMode.TOUS -> allWords
        FilterMode.FAVORIS -> allWords.filter { it.key in favorites }
        FilterMode.RECENTS -> history.mapNotNull { key -> allWords.firstOrNull { it.key == key } }
        FilterMode.MES_MOTS -> myWords
    }
    var results = if (filterMode == FilterMode.RECENTS && query.isBlank() && category == null) base
        else searchWords(base, query, category)
    if (letter != null) results = results.filter { normalize(it.word).startsWith(letter) }
    if (category == "Traits de caractère" && traitFilter != null) {
        results = results.filter { traitTone(it) == traitFilter }
    }
    results = when (sortMode) {
        "categorie" -> results.sortedWith(compareBy({ normalize(it.category) }, { normalize(it.word) }))
        "longueur" -> results.sortedBy { it.word.length }
        else -> results
    }

    Column(Modifier.fillMaxSize()) {
        // Catégories en haut, à toucher directement.
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = category == null, onClick = { onCategory(null); onTraitFilter(null) },
                label = { Text("Toutes catégories") })
            categoriesWithCounts(allWords).forEach { (name, _) ->
                FilterChip(
                    selected = category == name,
                    onClick = { onCategory(if (category == name) null else name); onTraitFilter(null) },
                    label = { Text(name) }
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        if (query.isBlank() && category == null && filterMode == FilterMode.TOUS && wordOfDay != null && !calmMode) {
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
                    selected = filterMode == mode,
                    onClick = { onFilterMode(mode); selectionMode = false; selectedIds.clear() },
                    label = { Text(mode.label) }
                )
            }
            OutlinedButton(onClick = { if (allWords.isNotEmpty()) onOpen(allWords[Random.nextInt(allWords.size)]) }) {
                Text("Mot aléatoire")
            }
            if (filterMode == FilterMode.MES_MOTS && myWords.isNotEmpty()) {
                FilterChip(selected = selectionMode,
                    onClick = { selectionMode = !selectionMode; selectedIds.clear() },
                    label = { Text("Sélectionner") })
            }
        }
        if (category == "Traits de caractère") {
            Spacer(Modifier.height(6.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(selected = traitFilter == null, onClick = { onTraitFilter(null) },
                    label = { Text("Tous les traits") })
                FilterChip(selected = traitFilter == "positif", onClick = { onTraitFilter("positif") },
                    label = { Text("Positifs") })
                FilterChip(selected = traitFilter == "negatif", onClick = { onTraitFilter("negatif") },
                    label = { Text("Négatifs") })
            }
        }
        Spacer(Modifier.height(6.dp))
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            FilterChip(selected = letter == null, onClick = { onLetter(null) }, label = { Text("A–Z") })
            ('a'..'z').forEach { c ->
                FilterChip(selected = letter == c.toString(),
                    onClick = { onLetter(if (letter == c.toString()) null else c.toString()) },
                    label = { Text(c.uppercase()) })
            }
        }
        Spacer(Modifier.height(8.dp))
        if (selectionMode) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("${selectedIds.size} mot(s) sélectionné(s)", Modifier.weight(1f),
                    style = MaterialTheme.typography.bodyMedium)
                Button(
                    enabled = selectedIds.isNotEmpty(),
                    onClick = {
                        onDeleteWords(myWords.filter { it.id in selectedIds })
                        selectedIds.clear(); selectionMode = false
                    }
                ) { Text("Mettre à la corbeille") }
            }
            Spacer(Modifier.height(6.dp))
        }
        Text(
            when {
                results.isEmpty() && filterMode == FilterMode.FAVORIS -> "Aucun favori pour l'instant : touche l'étoile d'un mot pour le garder ici."
                results.isEmpty() && filterMode == FilterMode.RECENTS -> "Aucun mot consulté pour l'instant."
                results.isEmpty() && filterMode == FilterMode.MES_MOTS -> "Tu n'as pas encore ajouté de mot personnel. Touche « + Mot »."
                results.isEmpty() -> "Aucun mot trouvé avec ces filtres."
                else -> "${results.size} mot(s) · appui long sur un mot : actions rapides"
            },
            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(6.dp))
        if (gridMode) {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(if (compact) 140.dp else 170.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                gridItems(results, key = { it.id + "|" + it.key }) { word ->
                    WordCard(word, word.key in favorites, compact, calmMode,
                        selectionMode, word.id in selectedIds,
                        onOpen = { onOpen(word) }, onToggleFavorite = { onToggleFavorite(word) },
                        onToggleSelect = {
                            if (word.id in selectedIds) selectedIds.remove(word.id) else selectedIds.add(word.id)
                        })
                }
            }
        } else {
            LazyColumn(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(if (compact) 4.dp else 8.dp)) {
                items(results, key = { it.id + "|" + it.key }) { word ->
                    WordCard(word, word.key in favorites, compact, calmMode,
                        selectionMode, word.id in selectedIds,
                        onOpen = { onOpen(word) }, onToggleFavorite = { onToggleFavorite(word) },
                        onToggleSelect = {
                            if (word.id in selectedIds) selectedIds.remove(word.id) else selectedIds.add(word.id)
                        })
                }
                item { Spacer(Modifier.height(16.dp)) }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun WordCard(
    word: WordEntry, isFavorite: Boolean, compact: Boolean, calmMode: Boolean,
    selectionMode: Boolean, selected: Boolean,
    onOpen: () -> Unit, onToggleFavorite: () -> Unit, onToggleSelect: () -> Unit
) {
    var showActions by remember { mutableStateOf(false) }
    Card(
        Modifier.fillMaxWidth()
            .then(if (calmMode) Modifier else Modifier.animateContentSize())
            .combinedClickable(
                onClick = { if (selectionMode) onToggleSelect() else onOpen() },
                onLongClick = { showActions = true }
            )
    ) {
        Row(Modifier.padding(if (compact) 8.dp else 14.dp), verticalAlignment = Alignment.CenterVertically) {
            if (selectionMode) {
                Checkbox(checked = selected, onCheckedChange = { onToggleSelect() })
            }
            Box(Modifier.size(12.dp).clip(CircleShape).background(categoryColor(word.category)))
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(word.word, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    if (word.mine) {
                        Spacer(Modifier.width(8.dp))
                        Text("Mon mot", style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary)
                    }
                }
                Text("${word.nature} · ${word.category}", style = MaterialTheme.typography.labelMedium,
                    color = categoryColor(word.category))
                if (!compact) {
                    Text(word.definition, style = MaterialTheme.typography.bodyMedium, maxLines = 2)
                }
            }
            TextButton(onClick = onToggleFavorite) {
                Text(if (isFavorite) "★" else "☆", style = MaterialTheme.typography.titleLarge,
                    color = if (isFavorite) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
    if (showActions) {
        AlertDialog(
            onDismissRequest = { showActions = false },
            title = { Text(word.word, fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    TextButton(onClick = { showActions = false; onOpen() }) { Text("Ouvrir la fiche du mot") }
                    TextButton(onClick = { showActions = false; onToggleFavorite() }) {
                        Text(if (isFavorite) "Retirer des favoris" else "Ajouter aux favoris")
                    }
                    Text(word.definition, style = MaterialTheme.typography.bodyMedium)
                }
            },
            confirmButton = { Button(onClick = { showActions = false }) { Text("Fermer") } }
        )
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
private fun RevisionScreen(
    allWords: List<WordEntry>, favorites: Set<String>,
    reviewBoxes: Map<String, Int>,
    onReview: (WordEntry, Boolean) -> Unit, onQuizAnswer: (Boolean) -> Unit
) {
    var mode by remember { mutableStateOf("cartes") }
    var favoritesOnly by remember { mutableStateOf(false) }
    val pool = if (favoritesOnly) allWords.filter { it.key in favorites } else allWords
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Text("Révision", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text("Cartes mémoire, quiz et révision espacée simple : un mot su monte d'une boîte (1 à 5), " +
            "un mot à revoir retourne en boîte 1 et revient plus souvent.", style = MaterialTheme.typography.bodySmall)
        val inBoxes = reviewBoxes.values.groupingBy { it }.eachCount()
        if (inBoxes.isNotEmpty()) {
            Text("Boîtes de révision : " + (1..5).joinToString(" · ") { "boîte $it : ${inBoxes[it] ?: 0}" },
                style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
        }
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
            Flashcards(pool, reviewBoxes, onReview)
        } else {
            Quiz(pool, onQuizAnswer)
        }
        Spacer(Modifier.height(20.dp))
    }
}

@Composable
private fun Flashcards(pool: List<WordEntry>, reviewBoxes: Map<String, Int>, onReview: (WordEntry, Boolean) -> Unit) {
    var seed by remember(pool.size) { mutableIntStateOf(Random.nextInt()) }
    var revealed by remember { mutableStateOf(false) }
    var known by remember { mutableIntStateOf(0) }
    var seen by remember { mutableIntStateOf(0) }
    // Révision espacée : les mots des petites boîtes reviennent plus souvent.
    val word = remember(seed, pool.size) {
        val weighted = pool.flatMap { w -> List(6 - (reviewBoxes[w.key] ?: 1)) { w } }
        weighted[Random(seed).nextInt(weighted.size)]
    }
    Card(Modifier.fillMaxWidth().clickable { revealed = !revealed }) {
        Column(Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(word.category, style = MaterialTheme.typography.labelLarge, color = categoryColor(word.category))
            Spacer(Modifier.height(8.dp))
            Text(word.word, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text(word.nature + " · boîte ${reviewBoxes[word.key] ?: 1} sur 5",
                style = MaterialTheme.typography.bodySmall)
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
        Button(onClick = { seen++; known++; onReview(word, true); revealed = false; seed = Random.nextInt() }, Modifier.weight(1f)) {
            Text("Je savais")
        }
        OutlinedButton(onClick = { seen++; onReview(word, false); revealed = false; seed = Random.nextInt() }, Modifier.weight(1f)) {
            Text("À revoir")
        }
    }
    Spacer(Modifier.height(8.dp))
    Text("Session : $known su(s) sur $seen carte(s).", style = MaterialTheme.typography.bodySmall)
}

@Composable
private fun Quiz(pool: List<WordEntry>, onQuizAnswer: (Boolean) -> Unit) {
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
                answered = choice.key; total++; if (isCorrect) score++; onQuizAnswer(isCorrect)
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
    compact: Boolean, onCompact: (Boolean) -> Unit,
    gridMode: Boolean, onGridMode: (Boolean) -> Unit,
    calmMode: Boolean, onCalmMode: (Boolean) -> Unit,
    textScaleIdx: Int, onTextScale: (Int) -> Unit,
    welcome: String, onWelcome: (String) -> Unit,
    sortMode: String, onSortMode: (String) -> Unit,
    trashWords: List<WordEntry>, trashNotes: List<NoteEntry>,
    onRestoreWord: (WordEntry) -> Unit, onRestoreNote: (NoteEntry) -> Unit,
    onEmptyTrash: () -> Unit,
    historyCount: Int, onClearHistory: () -> Unit, statsText: String,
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
        Text("Affichage", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = !compact, onClick = { onCompact(false) }, label = { Text("Densité confortable") })
            FilterChip(selected = compact, onClick = { onCompact(true) }, label = { Text("Densité compacte") })
            FilterChip(selected = !gridMode, onClick = { onGridMode(false) }, label = { Text("Liste") })
            FilterChip(selected = gridMode, onClick = { onGridMode(true) }, label = { Text("Grille dense") })
        }
        Spacer(Modifier.height(8.dp))
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Petit texte", "Texte normal", "Grand texte", "Très grand texte").forEachIndexed { idx, label ->
                FilterChip(selected = textScaleIdx == idx, onClick = { onTextScale(idx) }, label = { Text(label) })
            }
        }
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = !calmMode, onClick = { onCalmMode(false) }, label = { Text("Animations") })
            FilterChip(selected = calmMode, onClick = { onCalmMode(true) }, label = { Text("Mode calme") })
        }
        Text("Le mode calme coupe les animations et le mot du jour : l'application reste simple et stable.",
            style = MaterialTheme.typography.bodySmall)
        Spacer(Modifier.height(8.dp))
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = sortMode == "alpha", onClick = { onSortMode("alpha") },
                label = { Text("Tri alphabétique") })
            FilterChip(selected = sortMode == "categorie", onClick = { onSortMode("categorie") },
                label = { Text("Tri par catégorie") })
            FilterChip(selected = sortMode == "longueur", onClick = { onSortMode("longueur") },
                label = { Text("Tri par longueur") })
        }
        Spacer(Modifier.height(8.dp))
        var welcomeDraft by remember(welcome) { mutableStateOf(welcome) }
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(welcomeDraft, { welcomeDraft = it }, Modifier.weight(1f),
                label = { Text("Message d'accueil personnalisé (écran d'ouverture)") }, singleLine = true)
            Spacer(Modifier.width(8.dp))
            Button(onClick = { onWelcome(welcomeDraft) }) { Text("Enregistrer") }
        }
        Spacer(Modifier.height(16.dp))
        Text("Statistiques", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Text(statsText, style = MaterialTheme.typography.bodyMedium)
        Text("Historique : $historyCount mot(s) consulté(s).", style = MaterialTheme.typography.bodyMedium)
        if (historyCount > 0) TextButton(onClick = onClearHistory) { Text("Effacer l'historique") }
        Spacer(Modifier.height(16.dp))
        Text("Corbeille", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        if (trashWords.isEmpty() && trashNotes.isEmpty()) {
            Text("La corbeille est vide. Les mots et notes supprimés arrivent ici et peuvent être restaurés.",
                style = MaterialTheme.typography.bodyMedium)
        } else {
            trashWords.forEach { word ->
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text("Mot : ${word.word}", Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                    TextButton(onClick = { onRestoreWord(word) }) { Text("Restaurer") }
                }
            }
            trashNotes.forEach { note ->
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text("Note : ${note.title.ifBlank { "Sans titre" }}", Modifier.weight(1f),
                        style = MaterialTheme.typography.bodyMedium)
                    TextButton(onClick = { onRestoreNote(note) }) { Text("Restaurer") }
                }
            }
            TextButton(onClick = onEmptyTrash) {
                Text("Vider la corbeille définitivement", color = MaterialTheme.colorScheme.error)
            }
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
            "LeafFrançais 0.2.0. Sauvegarde automatique : chaque mot, note, favori et réglage est " +
                "enregistré immédiatement sur le téléphone. Dictionnaire hors ligne : définitions et exemples rédigés " +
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
    onEdit: (() -> Unit)?, onDelete: (() -> Unit)?,
    related: (String) -> WordEntry?, onOpenRelated: (WordEntry) -> Unit,
    onClose: () -> Unit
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
                val relatedWords = (word.synonyms.split(",") + word.antonyms.split(","))
                    .map { it.trim() }.filter { it.isNotBlank() }
                    .mapNotNull { related(it) }.distinctBy { it.key }
                if (relatedWords.isNotEmpty()) {
                    Spacer(Modifier.height(10.dp))
                    Text("Mots liés dans le dictionnaire", style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold)
                    Row(Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        relatedWords.forEach { rel ->
                            FilterChip(selected = false, onClick = { onOpenRelated(rel) },
                                label = { Text(rel.word) })
                        }
                    }
                }
                conjugationFor(word)?.let { conj ->
                    Spacer(Modifier.height(12.dp))
                    Text("Conjugaison de base", style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold)
                    Text("Présent : ${conj.present}", style = MaterialTheme.typography.bodyMedium)
                    Text("Passé composé : ${conj.passeCompose}", style = MaterialTheme.typography.bodyMedium)
                    Text("Imparfait : ${conj.imparfait}", style = MaterialTheme.typography.bodyMedium)
                    Text("Futur : ${conj.futur}", style = MaterialTheme.typography.bodyMedium)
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
