package com.amrita.habittracker.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.themeDataStore: DataStore<Preferences> by preferencesDataStore(name = "theme_settings")

class ThemePreferenceRepository(private val context: Context) {

    private val themeKey = stringPreferencesKey("theme_preference")

    val themePreference: Flow<ThemePreference> = context.themeDataStore.data.map { prefs ->
        when (prefs[themeKey]) {
            KEY_LIGHT -> ThemePreference.LIGHT
            KEY_DARK -> ThemePreference.DARK
            else -> ThemePreference.SYSTEM
        }
    }

    suspend fun setThemePreference(mode: ThemePreference) {
        context.themeDataStore.edit { prefs ->
            prefs[themeKey] = when (mode) {
                ThemePreference.SYSTEM -> KEY_SYSTEM
                ThemePreference.LIGHT -> KEY_LIGHT
                ThemePreference.DARK -> KEY_DARK
            }
        }
    }

    companion object {
        private const val KEY_SYSTEM = "system"
        private const val KEY_LIGHT = "light"
        private const val KEY_DARK = "dark"
    }
}
