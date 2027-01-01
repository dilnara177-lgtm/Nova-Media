package com.yousefalouri.novamedia.feature.player

import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import java.net.URLDecoder
import kotlinx.coroutines.delay

@Composable
fun PlayerRoute(uriArg: String, mediaId: String, onBack: () -> Unit, viewModel: PlayerViewModel = hiltViewModel()) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val uri = remember(uriArg) { if (uriArg.isBlank()) "" else URLDecoder.decode(uriArg, "UTF-8") }
    val player = remember {
        ExoPlayer.Builder(context).build().apply {
            if (uri.isNotBlank()) setMediaItem(MediaItem.fromUri(uri))
            prepare()
            playWhenReady = true
        }
    }
    var error by remember { mutableStateOf<String?>(null) }
    DisposableEffect(player) {
        val listener = object : Player.Listener {
            override fun onPlayerError(playbackError: androidx.media3.common.PlaybackException) {
                error = "Playback failed: ${playbackError.message ?: playbackError.errorCodeName}"
            }
            LaunchedEffect(player, mediaId) {
                val savedPosition = viewModel.savedPosition(mediaId)
                if (savedPosition > 0) player.seekTo(savedPosition)
                while (true) {
                    delay(5_000)
                    if (player.duration > 0) {
                        viewModel.saveProgress(mediaId, player.currentPosition, player.duration)
                    }
                }
            }
            DisposableEffect(player, mediaId) {
                onDispose {
                    if (player.duration > 0) {
                        viewModel.saveProgress(mediaId, player.currentPosition, player.duration)
                    }
                }
            }
        }
        player.addListener(listener)
        val lifecycleObserver = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_PAUSE) player.pause()
        }
        lifecycleOwner.lifecycle.addObserver(lifecycleObserver)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(lifecycleObserver)
            player.removeListener(listener)
            player.release()
        }
    }
    Box(Modifier.fillMaxSize().background(androidx.compose.ui.graphics.Color.Black)) {
        AndroidView(factory = { viewContext ->
            PlayerView(viewContext).apply {
                this.player = player
                useController = true
                keepScreenOn = true
                layoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
            }
        }, modifier = Modifier.fillMaxSize())
        IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Back")
        }
        error?.let {
            AssistChip(onClick = {}, label = { Text(it) }, modifier = Modifier.padding(16.dp))
        }
    }
}
