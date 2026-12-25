package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.i18n.AppLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.academyDataStore: DataStore<Preferences> by preferencesDataStore(name = "sampro_academy_prefs")

data class UserSettings(
    val language: AppLanguage = AppLanguage.AR,
    val soundEnabled: Boolean = true,
    val showGridByDefault: Boolean = true,
    val stepDelayMs: Long = 450L,
    val teacherUnlockAll: Boolean = false,
    val hasSeenWelcome: Boolean = false
)

class SettingsDataStore(private val context: Context) {
    private object Keys {
        val LANGUAGE = stringPreferencesKey("language")
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val SHOW_GRID = booleanPreferencesKey("show_grid")
        val STEP_DELAY_MS = longPreferencesKey("step_delay_ms")
        val TEACHER_UNLOCK_ALL = booleanPreferencesKey("teacher_unlock_all")
        val HAS_SEEN_WELCOME = booleanPreferencesKey("has_seen_welcome")
    }

    val settingsFlow: Flow<UserSettings> = context.academyDataStore.data.map { prefs ->
        UserSettings(
            language = AppLanguage.fromCode(prefs[Keys.LANGUAGE]),
            soundEnabled = prefs[Keys.SOUND_ENABLED] ?: true,
            showGridByDefault = prefs[Keys.SHOW_GRID] ?: true,
            stepDelayMs = prefs[Keys.STEP_DELAY_MS] ?: 450L,
            teacherUnlockAll = prefs[Keys.TEACHER_UNLOCK_ALL] ?: false,
            hasSeenWelcome = prefs[Keys.HAS_SEEN_WELCOME] ?: false
        )
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.academyDataStore.edit { it[Keys.LANGUAGE] = language.code }
    }

    suspend fun setSoundEnabled(enabled: Boolean) {
        context.academyDataStore.edit { it[Keys.SOUND_ENABLED] = enabled }
    }

    suspend fun setShowGrid(show: Boolean) {
        context.academyDataStore.edit { it[Keys.SHOW_GRID] = show }
    }

    suspend fun setStepDelayMs(delayMs: Long) {
        context.academyDataStore.edit { it[Keys.STEP_DELAY_MS] = delayMs.coerceIn(150L, 1000L) }
    }

    suspend fun setTeacherUnlockAll(unlock: Boolean) {
        context.academyDataStore.edit { it[Keys.TEACHER_UNLOCK_ALL] = unlock }
    }

    suspend fun setHasSeenWelcome(seen: Boolean) {
        context.academyDataStore.edit { it[Keys.HAS_SEEN_WELCOME] = seen }
    }
}
