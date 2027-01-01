package com.yousefalouri.novamedia.feature.search

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.yousefalouri.novamedia.core.designsystem.components.MediaCard

@Composable
fun SearchRoute(padding: PaddingValues, onBack: () -> Unit, onMediaClick: (String) -> Unit,
                viewModel: SearchViewModel = hiltViewModel()) {
    var query by remember { mutableStateOf("") }
    val results by viewModel.results.collectAsState()
    val history by viewModel.history.collectAsState()
    LazyColumn(Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Row(Modifier.fillMaxWidth()) {
                IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Back") }
                OutlinedTextField(query, { query = it; viewModel.search(it) },
                    Modifier.weight(1f), placeholder = { Text("Search") },
                    trailingIcon = if (query.isNotEmpty()) ({
                        IconButton(onClick = { query = ""; viewModel.search("") }) {
                            Icon(Icons.Rounded.Clear, "Clear")
                        }
                    }) else null,
                    shape = RoundedCornerShape(18.dp), singleLine = true)
            }
        }
        if (query.isBlank() && history.isNotEmpty()) {
            item { Text("Recent searches", style = MaterialTheme.typography.titleMedium) }
            items(history) { SuggestionChip(onClick = { query = it; viewModel.search(it) },
                label = { Text(it) }, modifier = Modifier.padding(end = 8.dp)) }
        }
        items(results) { media ->
            Row(Modifier.fillMaxWidth()) {
                MediaCard(media, Modifier.width(150.dp)) { onMediaClick(media.id) }
            }
        }
    }
}
