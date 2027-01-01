package com.yousefalouri.novamedia.feature.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.clickable
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.yousefalouri.novamedia.core.designsystem.components.MediaCard
import com.yousefalouri.novamedia.core.designsystem.components.NovaMediaLogo
import com.yousefalouri.novamedia.domain.model.Media

@Composable
fun HomeRoute(padding: PaddingValues, onSearch: () -> Unit, onMediaClick: (String) -> Unit,
              onContinue: (String, String) -> Unit,
              viewModel: HomeViewModel = hiltViewModel()) {
    val media by viewModel.media.collectAsState()
    val progress by viewModel.progress.collectAsState()
    LazyColumn(Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(bottom = 24.dp)) {
        item {
            Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween) {
                NovaMediaLogo()
                IconButton(onClick = onSearch) { Icon(Icons.Rounded.Search, "Search") }
            }
            Spacer(Modifier.height(4.dp))
            OutlinedTextField(value = "", onValueChange = {}, readOnly = true,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).clickable(onClick = onSearch),
                placeholder = { Text("Search movies and series") },
                leadingIcon = { Icon(Icons.Rounded.Search, null) },
                shape = RoundedCornerShape(18.dp), singleLine = true)
        }
        if (progress.isNotEmpty()) {
            item {
                MediaSection("Continue Watching", media.filter { progress.containsKey(it.id) }) { item ->
                    if (item.playbackUrl != null) onContinue(item.id, item.playbackUrl)
                    else onMediaClick(item.id)
                }
            }
        }
        item { MediaSection("Trending", media.take(6)) { onMediaClick(it.id) } }
        item { MediaSection("Popular Movies", media.filter { !it.isSeries }) { onMediaClick(it.id) } }
        item { MediaSection("Popular Series", media.filter { it.isSeries }) { onMediaClick(it.id) } }
        item { MediaSection("Recently Added", media.takeLast(5).reversed()) { onMediaClick(it.id) } }
        item { MediaSection("Recommended", media.sortedByDescending { it.rating }) { onMediaClick(it.id) } }
    }
}

@Composable
private fun MediaSection(title: String, items: List<Media>, onClick: (Media) -> Unit) {
    Column(Modifier.padding(top = 24.dp)) {
        Text(title, Modifier.padding(horizontal = 20.dp), style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))
        LazyRow(contentPadding = PaddingValues(horizontal = 20.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(items, key = { it.id }) { media -> MediaCard(media) { onClick(media) } }
        }
    }
}
