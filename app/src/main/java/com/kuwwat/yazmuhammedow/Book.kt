package com.kuwwat.yazmuhammedow

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.content.edit
import org.json.JSONArray
import java.text.Normalizer
import java.util.Locale
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

const val BOOK_TITLE = "Kakamyň jany sag bolsun!"
const val AUTHOR = "Kuwwat Ýazmuhammedow"
const val BOOK_INFO = "Goşgular · Aşgabat, 2024"
const val BOOK_DESC = "Bu kitapda Kuwwat Ýazmuhammedowyň dürli ýyllarda döreden şygyrlary ýerleşdirilen."
const val AUTHOR_BIO = "Kuwwat Ýazmuhammedow 2002-nji ýylyň 17-nji sentýabrynda Mary welaýatynyň Murgap " +
    "etrabynyň Gökdepe geňeşliginiň “Alaşa ýap” obasynda dogulýar. Ol orta bilimi öz obasyndaky 2-nji orta " +
    "mekdebinde 2009-2020-nji ýyllar aralygynda alýar. Soňra bolsa ol, 2020-2022-nji ýyllarda Türkmenistanyň " +
    "Serhet gullugynyň 2116 harby bölüminde watan öňündäki gulluk borjuny ýerine ýetirýär. Ýaş şahyr 2022-nji " +
    "ýylda Aşgabat şäherindäki Türkmen Döwlet Medeniýet institutynyň “Teatr sungaty” fakultetiniň " +
    "“Teleradiogepleşikleri guramak we alyp barmak” hünärine talyplyga saýlanýar."

const val CONTACT_EMAIL = "atasanbratan@gmail.com"
const val PRIVACY_URL = "https://github.com/atasanbratan/kuwwat-yazmuhammedow-app/blob/main/PRIVACY.md"

class Poem(val id: Int, val title: String, val text: String) {
    val firstLine = text.lineSequence().first()
    val key = fold("$title\n$text")
}

/** Lowercase without diacritics, so searching "gul" finds "gül" and "yar" finds "ýar". */
fun fold(s: String): String =
    Normalizer.normalize(s.lowercase(), Normalizer.Form.NFD).replace(Regex("\\p{Mn}+"), "")

object Book {
    @Volatile private var cache: List<Poem>? = null

    /** The poems from assets/poems.json (made by tools/pdf_to_poems.py). */
    fun poems(context: Context): List<Poem> = cache ?: synchronized(this) {
        cache ?: context.assets.open("poems.json").bufferedReader().use { JSONArray(it.readText()) }.let { a ->
            List(a.length()) { i -> a.getJSONObject(i).let { Poem(i, it.getString("title"), it.getString("text")) } }
        }.also { cache = it }
    }
}

/** Settings, favourites and search history: Compose state backed by SharedPreferences. */
class Store(context: Context) {
    private val prefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE)

    private inner class Pref<T>(
        private val key: String,
        initial: T,
        private val put: SharedPreferences.Editor.(String, T) -> Unit,
    ) : ReadWriteProperty<Any?, T> {
        private var state by mutableStateOf(initial)
        override fun getValue(thisRef: Any?, property: KProperty<*>) = state
        override fun setValue(thisRef: Any?, property: KProperty<*>, value: T) {
            state = value
            prefs.edit { put(key, value) }
        }
    }

    var lang by Pref("lang", prefs.getString("lang", null) ?: Locale.getDefault().language.takeIf { it in LANGS } ?: "tk") { k, v -> putString(k, v) }
    var theme by Pref("theme", prefs.getInt("theme", 2)) { k, v -> putInt(k, v) } // 0 light, 1 dark, 2 system
    var fontSize by Pref("font", prefs.getInt("font", 18)) { k, v -> putInt(k, v) }
    var daily by Pref("daily", prefs.getBoolean("daily", false)) { k, v -> putBoolean(k, v) }
    private var fav by Pref("fav", prefs.getString("fav", "")!!) { k, v -> putString(k, v) }
    private var hist by Pref("history", prefs.getString("history", "")!!) { k, v -> putString(k, v) }

    val favorites: Set<Int> get() = fav.ids().toSet()
    val history: List<Int> get() = hist.ids()

    fun toggleFavorite(id: Int) {
        val f = favorites
        fav = (if (id in f) f - id else f + id).joinToString(",")
    }

    fun addHistory(id: Int) {
        hist = (listOf(id) + history.filter { it != id }).take(20).joinToString(",")
    }

    private fun String.ids() = split(',').mapNotNull { it.toIntOrNull() }
}
