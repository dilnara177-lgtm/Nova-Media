package com.yousefalouri.novamedia.feature.library

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.yousefalouri.novamedia.core.designsystem.components.MediaCard

@Composable
fun LibraryRoute(padding: PaddingValues, onMediaClick: (String) -> Unit, viewModel: LibraryViewModel = hiltViewModel()) {
    val media by viewModel.media.collectAsState()
    val favorites by viewModel.favorites.collectAsState()
    val progress by viewModel.progress.collectAsState()
    Column(Modifier.fillMaxSize().padding(padding).padding(horizontal = 20.dp).verticalScroll(rememberScrollState())) {
        Spacer(Modifier.height(20.dp))
        Text("Library", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(20.dp))
        Text("Favorites", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))
        val favoriteMedia = media.filter { it.id in favorites }
        if (favoriteMedia.isEmpty()) Text("No favorites yet", color = MaterialTheme.colorScheme.onSurfaceVariant)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(favoriteMedia) { MediaCard(it) { onMediaClick(it.id) } }
        }
        Spacer(Modifier.height(24.dp))
        Text("Continue Watching", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))
        val inProgress = media.filter { progress.containsKey(it.id) }
        if (inProgress.isEmpty()) Text("No recent playback", color = MaterialTheme.colorScheme.onSurfaceVariant)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(inProgress) { MediaCard(it) { onMediaClick(it.id) } }
        }
    }
}
