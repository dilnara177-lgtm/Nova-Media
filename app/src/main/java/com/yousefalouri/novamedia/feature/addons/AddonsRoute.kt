package com.yousefalouri.novamedia.feature.addons

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun AddonsRoute(padding: PaddingValues, viewModel: AddonsViewModel = hiltViewModel()) {
    val sources by viewModel.sources.collectAsState()
    var url by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    LazyColumn(Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("Sources & Add-ons", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(8.dp))
            Text("Add HTTPS manifest URLs only. Nova Media never executes downloaded code.",
                style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(url, { url = it }, Modifier.fillMaxWidth(),
                label = { Text("HTTPS manifest URL") }, shape = RoundedCornerShape(16.dp), singleLine = true)
            Spacer(Modifier.height(8.dp))
            Button(onClick = {
                viewModel.addSource(url) { message ->
                    error = message
                    if (message == null) url = ""
                }
            }) { Icon(Icons.Rounded.Add, null); Spacer(Modifier.width(8.dp)); Text("Add source") }
            error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        }
        items(sources, key = { it.id }) { source ->
            Card(Modifier.fillFillSize(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column(Modifier.weight(1f)) {
                        Text(source.name, style = MaterialTheme.typography.titleMedium)
                        Text(source.manifestUrl, style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                        Text(if (source.connected) "Connected" else "Not tested",
                            color = if (source.connected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error)
                    }
                    Column {
                        Switch(checked = source.enabled, onCheckedChange = { viewModel.setEnabled(source.id, it) })
                        IconButton(onClick = { viewModel.delete(source.id) }) {
                            Icon(Icons.Rounded.Delete, "Delete")
                        }
                    }
                }
            }
        }
    }
}

private fun Modifier.fillFillSize() = fillMaxWidth()
