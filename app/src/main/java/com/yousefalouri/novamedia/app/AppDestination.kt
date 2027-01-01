package com.yousefalouri.novamedia.app

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import com.yousefalouri.novamedia.R

sealed class AppDestination(val route: String, @StringRes val label: Int, val icon: ImageVector) {
    data object Home : AppDestination("home", R.string.home, Icons.Rounded.Dashboard)
    data object Discover : AppDestination("discover", R.string.discover, Icons.Rounded.Explore)
    data object Library : AppDestination("library", R.string.library, Icons.Rounded.Bookmark)
    data object Addons : AppDestination("addons", R.string.sources, Icons.Rounded.Extension)
    data object Settings : AppDestination("settings", R.string.settings, Icons.Rounded.Settings)
    data object Search : AppDestination("search", R.string.search_hint, Icons.Rounded.Explore)
    data object Details : AppDestination("details", R.string.app_name, Icons.Rounded.Explore)
    data object Player : AppDestination("player", R.string.app_name, Icons.Rounded.Explore)
}
