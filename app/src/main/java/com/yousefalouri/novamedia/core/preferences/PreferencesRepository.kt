package com.yousefalouri.novamedia.core.preferences

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.yousefalouri.novamedia.core.designsystem.theme.ThemeMode
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore(name = "nova_media_preferences")

@Singleton
class PreferencesRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val themeKey = stringPreferencesKey("theme")
    private val localeKey = stringPreferencesKey("locale")

    val theme: Flow<ThemeMode> = context.dataStore.data.map { prefs ->
        ThemeMode.valueOf(prefs[themeKey]?.uppercase() ?: "DARK")
    }
    val locale: Flow<String> = context.dataStore.data.map { prefs ->
        prefs[localeKey] ?: "en"
    }

    suspend fun setTheme(theme: ThemeMode) {
        context.dataStore.edit { it[themeKey] = theme.name.lowercase() }
    }
    suspend fun setLocale(locale: String) {
        context.dataStore.edit { it[localeKey] = locale }
    }
}
