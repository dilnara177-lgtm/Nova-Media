package com.yousefalouri.novamedia.app

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.yousefalouri.novamedia.feature.addons.AddonsRoute
import com.yousefalouri.novamedia.feature.details.DetailsRoute
import com.yousefalouri.novamedia.feature.discover.DiscoverRoute
import com.yousefalouri.novamedia.feature.home.HomeRoute
import com.yousefalouri.novamedia.feature.library.LibraryRoute
import com.yousefalouri.novamedia.feature.player.PlayerRoute
import com.yousefalouri.novamedia.feature.search.SearchRoute
import com.yousefalouri.novamedia.feature.settings.SettingsRoute

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NovaMediaApp(locale: String) {
    val navController = rememberNavController()
    val destinations = listOf(
        AppDestination.Home,
        AppDestination.Discover,
        AppDestination.Library,
        AppDestination.Addons,
        AppDestination.Settings
    )
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    val currentRoute = currentDestination?.route
    val showNavigation = currentRoute != null &&
        !currentRoute.startsWith(AppDestination.Player.route) &&
        currentRoute != "${AppDestination.Details.route}/{mediaId}"

    Scaffold(
        bottomBar = {
            if (showNavigation) {
                NavigationBar {
                    destinations.forEach { destination ->
                        val selected = currentDestination?.hierarchy?.any { it.route == destination.route } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(destination.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(destination.icon, contentDescription = null) },
                            label = { Text(stringResource(destination.label)) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = AppDestination.Home.route,
            modifier = androidx.compose.ui.Modifier
        ) {
            composable(AppDestination.Home.route) {
                HomeRoute(padding = padding, onSearch = { navController.navigate(AppDestination.Search.route) },
                    onMediaClick = { navController.navigate("${AppDestination.Details.route}/$it") },
                    onContinue = { mediaId, uri ->
                        val encodedUri = java.net.URLEncoder.encode(uri, "UTF-8")
                        val encodedId = java.net.URLEncoder.encode(mediaId, "UTF-8")
                        navController.navigate("${AppDestination.Player.route}?uri=$encodedUri&mediaId=$encodedId")
                    })
            }
            composable(AppDestination.Search.route) {
                SearchRoute(
                    padding = padding,
                    onBack = { navController.popBackStack() },
                    onMediaClick = { id -> navController.navigate("${AppDestination.Details.route}/$id") }
                )
            }
            composable(AppDestination.Discover.route) {
                DiscoverRoute(
                    padding = padding,
                    onMediaClick = { id -> navController.navigate("${AppDestination.Details.route}/$id") }
                )
            }
            composable("${AppDestination.Details.route}/{mediaId}") { entry ->
                DetailsRoute(
                    padding = padding,
                    mediaId = entry.arguments?.getString("mediaId").orEmpty(),
                    onBack = { navController.popBackStack() },
                    onPlay = { mediaId, uri ->
                        val encodedId = java.net.URLEncoder.encode(mediaId, "UTF-8")
                        val encoded = java.net.URLEncoder.encode(uri, "UTF-8")
                        navController.navigate("${AppDestination.Player.route}?uri=$encoded&mediaId=$encodedId")
                    }
                )
            }
            composable("${AppDestination.Player.route}?uri={uri}&mediaId={mediaId}") { entry ->
                PlayerRoute(
                    uriArg = entry.arguments?.getString("uri").orEmpty(),
                    mediaId = entry.arguments?.getString("mediaId").orEmpty(),
                    onBack = { navController.popBackStack() }
                )
            }
            composable(AppDestination.Library.route) {
                LibraryRoute(
                    padding = padding,
                    onMediaClick = { id -> navController.navigate("${AppDestination.Details.route}/$id") }
                )
            }
            composable(AppDestination.Addons.route) { AddonsRoute(padding) }
            composable(AppDestination.Settings.route) { SettingsRoute(padding, locale) }
        }
    }
}
