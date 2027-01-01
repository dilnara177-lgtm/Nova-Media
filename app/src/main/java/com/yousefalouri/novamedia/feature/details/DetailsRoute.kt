package com.yousefalouri.novamedia.feature.details

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun DetailsRoute(padding: PaddingValues, mediaId: String, onBack: () -> Unit, onPlay: (String, String) -> Unit,
                 viewModel: DetailsViewModel = hiltViewModel()) {
    LaunchedEffect(mediaId) { viewModel.load(mediaId) }
    val media by viewModel.media.collectAsState()
    val favorite by viewModel.favorite.collectAsState()
    val context = LocalContext.current
    var fileError by remember { mutableStateOf<String?>(null) }
    val localVideoPicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            try {
                context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
                media?.let { onPlay(it.id, uri.toString()) }
                fileError = null
            } catch (_: SecurityException) {
                fileError = "This provider did not allow persistent access to the selected video."
            }
        }
    }
    val scroll = rememberScrollState()
    Column(Modifier.fillMaxSize().padding(padding).verticalScroll(scroll)) {
        Box(Modifier.fillMaxWidth().height(300.dp).background(Brush.verticalGradient(
            listOf(Color(0xFF4B55A5), Color(0xFF171B31))
        ))) {
            IconButton(onClick = onBack, modifier = Modifier.statusBarsPadding().padding(12.dp)) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Back")
            }
            Column(Modifier.align(Alignment.BottomStart).padding(20.dp)) {
                Text(media?.title ?: "Loading", style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold)
                Text("${media?.year ?: ""} • ${media?.genres?.joinToString(" • ") ?: ""}",
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        Column(Modifier.padding(20.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = {
                    media?.let { item ->
                        if (item.playbackUrl != null) onPlay(item.id, item.playbackUrl)
                        else localVideoPicker.launch(arrayOf("video/*"))
                    }
                },
                    shape = RoundedCornerShape(14.dp), modifier = Modifier.weight(1f).height(52.dp)) {
                    Icon(Icons.Rounded.PlayArrow, null); Spacer(Modifier.width(8.dp)); Text("Play")
                }
                FilledTonalButton(onClick = { viewModel.toggleFavorite() },
                    shape = RoundedCornerShape(14.dp), modifier = Modifier.height(52.dp)) {
                    Icon(Icons.Rounded.Favorite, null, tint = if (favorite) Color(0xFFFF7994) else LocalContentColor.current)
                }
            }
            Spacer(Modifier.height(20.dp))
            fileError?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            media?.rating?.let { AssistChip(onClick = {}, label = { Text("★ $it") }) }
            Spacer(Modifier.height(12.dp))
            Text(media?.description ?: "", style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            if (media?.isSeries == true) {
                Spacer(Modifier.height(24.dp))
                Text("Seasons & Episodes", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(8.dp))
                repeat(2) { season ->
                    Card(Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                        Text("Season ${season + 1}", Modifier.padding(16.dp))
                    }
                }
            }
        }
    }
}
