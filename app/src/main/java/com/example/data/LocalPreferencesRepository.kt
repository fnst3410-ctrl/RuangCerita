package com.example.data

import android.content.Context
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class LocalPreferencesRepository(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val json = Json { ignoreUnknownKeys = true }

    fun loadDarkMode(): Boolean = prefs.getBoolean(KEY_DARK_MODE, false)

    fun saveDarkMode(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_DARK_MODE, enabled).apply()
    }

    fun loadSavedQuotes(): List<SavedQuote> {
        val raw = prefs.getString(KEY_SAVED_QUOTES, null) ?: return emptyList()
        return runCatching { json.decodeFromString<List<SavedQuote>>(raw) }.getOrDefault(emptyList())
    }

    fun saveQuotes(quotes: List<SavedQuote>) {
        val encoded = json.encodeToString(quotes)
        prefs.edit().putString(KEY_SAVED_QUOTES, encoded).apply()
    }

    companion object {
        private const val PREFS_NAME = "ruang_cerita_frhn_prefs"
        private const val KEY_DARK_MODE = "dark_mode"
        private const val KEY_SAVED_QUOTES = "saved_quotes_json"
    }
}
