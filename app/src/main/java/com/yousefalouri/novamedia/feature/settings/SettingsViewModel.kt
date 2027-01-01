package com.yousefalouri.novamedia.feature.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yousefalouri.novamedia.core.preferences.PreferencesRepository
import com.yousefalouri.novamedia.core.designsystem.theme.ThemeMode
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(private val preferences: PreferencesRepository) : ViewModel() {
    val theme: Flow<ThemeMode> = preferences.theme
    fun setTheme(theme: ThemeMode) = viewModelScope.launch { preferences.setTheme(theme) }
    fun setLocale(locale: String) = viewModelScope.launch { preferences.setLocale(locale) }
}
