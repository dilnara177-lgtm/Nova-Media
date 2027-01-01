package com.yousefalouri.novamedia.feature.settings

import android.content.res.Configuration
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.yousefalouri.novamedia.core.designsystem.theme.ThemeMode
import java.util.Locale

@Composable
fun SettingsRoute(padding: PaddingValues, initialLocale: String, viewModel: SettingsViewModel = hiltViewModel()) {
    val context = LocalContext.current
    val theme by viewModel.theme.collectAsState(initial = ThemeMode.DARK)
    var locale by remember(initialLocale) { mutableStateOf(initialLocale) }
    Column(Modifier.fillMaxSize().padding(padding).padding(20.dp).verticalScroll(rememberScrollState())) {
        Text("Settings", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(20.dp))
        Text("Appearance", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = theme == ThemeMode.DARK, onClick = { viewModel.setTheme(ThemeMode.DARK) },
                label = { Text("Dark") })
            FilterChip(selected = theme == ThemeMode.LIGHT, onClick = { viewModel.setTheme(ThemeMode.LIGHT) },
                label = { Text("Light") })
        }
        Spacer(Modifier.height(20.dp))
        Text("Language", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = locale == "en", onClick = {
                locale = "en"; viewModel.setLocale("en"); applyLocale(context.resources.configuration, "en")
            }, label = { Text("English") })
            FilterChip(selected = locale == "ar", onClick = {
                locale = "ar"; viewModel.setLocale("ar"); applyLocale(context.resources.configuration, "ar")
            }, label = { Text("العربية") })
        }
        Spacer(Modifier.height(24.dp))
        HorizontalDivider()
        Spacer(Modifier.height(20.dp))
        SettingSection("Player", "Playback speed, subtitles, audio tracks, and fullscreen controls")
        SettingSection("Privacy", "Playback history stays on this device unless a future server is enabled")
        SettingSection("Storage", "Room database cache and downloaded image cache")
        Spacer(Modifier.height(20.dp))
        Text("About Nova Media", style = MaterialTheme.typography.titleMedium)
        Text("Version 1.0.0", color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text("Developed by Yousef Alouri", color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text("Open Source • Apache-2.0", color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun SettingSection(title: String, description: String) {
    Column(Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Text(title, style = MaterialTheme.typography.titleMedium)
        Text(description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

private fun applyLocale(configuration: Configuration, language: String) {
    val locale = Locale(language)
    Locale.setDefault(locale)
    configuration.setLocale(locale)
    configuration.setLayoutDirection(locale)
}
