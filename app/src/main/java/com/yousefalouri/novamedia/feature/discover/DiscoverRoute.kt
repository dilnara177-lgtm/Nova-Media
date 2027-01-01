package com.yousefalouri.novamedia.feature.discover

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.yousefalouri.novamedia.core.designsystem.components.MediaCard

@Composable
fun DiscoverRoute(padding: PaddingValues, onMediaClick: (String) -> Unit, viewModel: DiscoverViewModel = hiltViewModel()) {
    val media by viewModel.media.collectAsState()
    var query by remember { mutableStateOf("") }
    var onlyMovies by remember { mutableStateOf(false) }
    LazyVerticalGrid(columns = GridCells.Adaptive(minSize = 150.dp),
        modifier = Modifier.fillMaxSize().padding(padding),
        contentPadding = PaddingValues(20.dp), horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column {
                Text("Discover", style = MaterialTheme.typography.headlineSmall)
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(query, { query = it }, Modifier.fillMaxWidth(),
                    placeholder = { Text("Filter demo catalog") }, shape = RoundedCornerShape(16.dp), singleLine = true)
                Spacer(Modifier.height(8.dp))
                FilterChip(selected = onlyMovies, onClick = { onlyMovies = !onlyMovies },
                    label = { Text(if (onlyMovies) "Movies" else "All types") })
            }
        }
        val filtered = media.filter { (!onlyMovies || !it.isSeries) &&
            (query.isBlank() || it.title.contains(query, true) || it.genres.any { g -> g.contains(query, true) }) }
        items(filtered, key = { it.id }) { MediaCard(it) { onMediaClick(it.id) } }
    }
}
