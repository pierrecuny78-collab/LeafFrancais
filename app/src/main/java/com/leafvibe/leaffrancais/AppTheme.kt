package com.leafvibe.leaffrancais

import android.content.Context
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb

/**
 * Couleurs propres à LeafFrançais : palette signature « Tricolore douce »,
 * autres palettes au choix, clair / sombre / automatique, accent libre.
 * Réglages persistés sur l'appareil.
 */
enum class ThemeMode(val label: String) { AUTO("Automatique"), LIGHT("Clair"), DARK("Sombre") }

data class AppPalette(
    val id: String, val name: String,
    val lightPrimary: Color, val lightBackground: Color, val lightSurface: Color,
    val darkPrimary: Color, val darkBackground: Color, val darkSurface: Color,
    val accent: Color
)

object AppPalettes {
    val all: List<AppPalette> = listOf(
        AppPalette("tricolore", "Tricolore douce",
            Color(0xFF2B5EA7), Color(0xFFF7F3E8), Color(0xFFFFFFFF),
            Color(0xFF9DBFE8), Color(0xFF10233F), Color(0xFF1A3357), Color(0xFFD94F45)),
        AppPalette("foret", "Forêt",
            Color(0xFF28734A), Color(0xFFF1F7F0), Color(0xFFFFFFFF),
            Color(0xFF8FD6A8), Color(0xFF0E2117), Color(0xFF183524), Color(0xFFD9A441)),
        AppPalette("ocean", "Océan",
            Color(0xFF0369A1), Color(0xFFEFF7FC), Color(0xFFFFFFFF),
            Color(0xFF7DD3FC), Color(0xFF08202E), Color(0xFF0E3145), Color(0xFF2DD4BF)),
        AppPalette("soleil", "Soleil",
            Color(0xFFD97706), Color(0xFFFFF8E7), Color(0xFFFFFFFF),
            Color(0xFFFCD34D), Color(0xFF2A1D05), Color(0xFF3D2C0A), Color(0xFFF97316)),
        AppPalette("nuit", "Nuit",
            Color(0xFF4338CA), Color(0xFFF2F2FA), Color(0xFFFFFFFF),
            Color(0xFFA5B4FC), Color(0xFF10101F), Color(0xFF1B1B30), Color(0xFF818CF8)),
        AppPalette("bonbon", "Bonbon",
            Color(0xFFDB2777), Color(0xFFFFF0F6), Color(0xFFFFFFFF),
            Color(0xFFF9A8D4), Color(0xFF2B0E1C), Color(0xFF3D1730), Color(0xFFA78BFA)),
        AppPalette("terre", "Terre",
            Color(0xFF92400E), Color(0xFFFAF3EB), Color(0xFFFFFFFF),
            Color(0xFFFDBA74), Color(0xFF241407), Color(0xFF36220F), Color(0xFF65A30D))
    )
    fun byId(id: String): AppPalette = all.firstOrNull { it.id == id } ?: all.first()

    val swatches: List<Color> = listOf(
        Color(0xFFD94F45), Color(0xFF2B5EA7), Color(0xFF3FA45B), Color(0xFFD97706),
        Color(0xFF7C3AED), Color(0xFFDB2777), Color(0xFF0F766E), Color(0xFF0369A1),
        Color(0xFF92400E), Color(0xFF65A30D), Color(0xFF9333EA), Color(0xFFDC2626)
    )
}

data class ThemeSettings(
    val paletteId: String = "tricolore",
    val mode: ThemeMode = ThemeMode.AUTO,
    val accentArgb: Int? = null
)

class ThemeStore(context: Context) {
    private val prefs = context.getSharedPreferences("leaffrancais", Context.MODE_PRIVATE)
    fun load(): ThemeSettings = ThemeSettings(
        paletteId = AppPalettes.byId(prefs.getString("theme_palette", "tricolore") ?: "tricolore").id,
        mode = ThemeMode.entries.firstOrNull { it.name == prefs.getString("theme_mode", "AUTO") } ?: ThemeMode.AUTO,
        accentArgb = if (prefs.contains("theme_accent")) prefs.getInt("theme_accent", 0) else null
    )
    fun save(s: ThemeSettings) {
        val e = prefs.edit().putString("theme_palette", s.paletteId).putString("theme_mode", s.mode.name)
        if (s.accentArgb == null) e.remove("theme_accent") else e.putInt("theme_accent", s.accentArgb)
        e.apply()
    }
}

@Composable
fun appColorScheme(settings: ThemeSettings): ColorScheme {
    val palette = AppPalettes.byId(settings.paletteId)
    val dark = when (settings.mode) {
        ThemeMode.AUTO -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }
    val accent = settings.accentArgb?.let { Color(it) } ?: palette.accent
    return if (dark) darkColorScheme(
        primary = palette.darkPrimary, secondary = accent, tertiary = accent,
        background = palette.darkBackground, surface = palette.darkSurface,
        onPrimary = Color(0xFF10233F)
    ) else lightColorScheme(
        primary = palette.lightPrimary, secondary = accent, tertiary = accent,
        background = palette.lightBackground, surface = palette.lightSurface,
        onPrimary = Color.White
    )
}

/** Une couleur stable par catégorie, retrouvée dans les listes et les étiquettes. */
fun categoryColor(category: String): Color {
    val known = mapOf(
        "Traits de caractère" to Color(0xFF7C3AED),
        "Émotions" to Color(0xFFDB2777),
        "Verbes" to Color(0xFF2563EB),
        "Adjectifs" to Color(0xFF9333EA),
        "Noms du quotidien" to Color(0xFF0369A1),
        "Nature" to Color(0xFF28734A),
        "Corps et santé" to Color(0xFFDC2626),
        "Métiers" to Color(0xFF92400E),
        "Cuisine" to Color(0xFFD97706),
        "Sport" to Color(0xFF65A30D),
        "Expressions" to Color(0xFFD94F45),
        "Homophones" to Color(0xFF0F766E),
        "Mots rares" to Color(0xFF4338CA),
        "Arts et culture" to Color(0xFFB45309),
        "Société" to Color(0xFF2B5EA7),
        "Voyage et lieux" to Color(0xFF0891B2),
        "Mes mots" to Color(0xFF3FA45B),
        "Langue et grammaire" to Color(0xFF0E7490),
        "Technologie et numérique" to Color(0xFF2563EB),
        "Noms" to Color(0xFF0369A1),
        "Adverbes" to Color(0xFF0F766E),
        "Mots-outils" to Color(0xFF64748B),
        "Autres formes" to Color(0xFF7DD3FC)
    )
    known[category]?.let { return it }
    val swatches = AppPalettes.swatches
    val index = ((category.hashCode() % swatches.size) + swatches.size) % swatches.size
    return swatches[index]
}

fun Color.toHex(): String = "#%06X".format(toArgb() and 0xFFFFFF)

fun parseHexColor(text: String): Color? = try {
    val clean = text.trim().removePrefix("#")
    if (clean.length == 6) Color(("FF$clean").toLong(16).toInt()) else null
} catch (_: Exception) { null }
