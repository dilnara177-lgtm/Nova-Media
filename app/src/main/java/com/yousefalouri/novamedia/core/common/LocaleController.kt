package com.yousefalouri.novamedia.core.common

import android.app.Activity
import android.app.LocaleManager
import android.content.Context
import android.content.res.Configuration
import android.os.Build
import android.os.LocaleList
import java.util.Locale

object LocaleController {
    fun apply(context: Context, languageTag: String) {
        val locale = Locale.forLanguageTag(languageTag)
        Locale.setDefault(locale)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            context.getSystemService(LocaleManager::class.java)
                .applicationLocales = LocaleList.forLanguageTags(languageTag)
        } else if (context.resources.configuration.locales[0]?.language != locale.language) {
            @Suppress("DEPRECATION")
            context.resources.updateConfiguration(
                Configuration(context.resources.configuration).apply {
                    setLocale(locale)
                    setLayoutDirection(locale)
                },
                context.resources.displayMetrics
            )
            (context as? Activity)?.recreate()
        }
    }
}
