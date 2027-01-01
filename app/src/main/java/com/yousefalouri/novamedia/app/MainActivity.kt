package com.yousefalouri.novamedia.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import com.yousefalouri.novamedia.core.common.LocaleController
import com.yousefalouri.novamedia.core.designsystem.theme.NovaMediaTheme
import com.yousefalouri.novamedia.core.designsystem.theme.ThemeMode
import com.yousefalouri.novamedia.core.preferences.PreferencesRepository
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject lateinit var preferences: PreferencesRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val themeMode by preferences.theme.collectAsState(initial = ThemeMode.DARK)
            val locale by preferences.locale.collectAsState(initial = "en")
            LaunchedEffect(locale) { LocaleController.apply(this@MainActivity, locale) }
            NovaMediaTheme(themeMode = themeMode) {
                NovaMediaApp(locale = locale)
            }
        }
    }
}
