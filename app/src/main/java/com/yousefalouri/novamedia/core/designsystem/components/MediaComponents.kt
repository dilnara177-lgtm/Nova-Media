package com.yousefalouri.novamedia.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.yousefalouri.novamedia.domain.model.Media

@Composable
fun NovaMediaLogo(modifier: Modifier = Modifier) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier.size(28.dp).clip(RoundedCornerShape(9.dp))
                .background(Brush.linearGradient(listOf(Color(0xFF8F99FF), Color(0xFF5CE1E6))))
        )
        Spacer(Modifier.width(10.dp))
        Text("NOVA", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Black)
        Text("MEDIA", color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Black)
    }
}

@Composable
fun MediaCard(media: Media, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Column(modifier.width(150.dp), horizontalAlignment = Alignment.Start) {
        Card(
            onClick = onClick,
            modifier = Modifier.width(150.dp).height(220.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            if (media.posterUrl != null) {
                AsyncImage(model = media.posterUrl, contentDescription = media.title,
                    modifier = Modifier.fillMaxSize())
            } else {
                Box(Modifier.fillFillSize().background(
                    Brush.verticalGradient(listOf(posterColor(media.id), posterColor(media.id).copy(alpha = .45f)))
                ), contentAlignment = Alignment.BottomStart) {
                    Text(media.title, Modifier.padding(14.dp), color = Color.White,
                        style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold,
                        maxLines = 3, overflow = TextOverflow.Ellipsis)
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(media.title, maxLines = 1, overflow = TextOverflow.Ellipsis,
            style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
        Text("${media.year} • ${if (media.isSeries) "Series" else "Movie"}",
            style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

private fun posterColor(id: String): Color {
    val colors = listOf(Color(0xFF505DC7), Color(0xFF7B4FC8), Color(0xFF207A8C), Color(0xFF9C4C72))
    return colors[kotlin.math.abs(id.hashCode()) % colors.size]
}

private fun Modifier.fillFillSize() = fillMaxSize()
