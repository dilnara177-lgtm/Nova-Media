package com.yousefalouri.novamedia.domain.model

data class Media(
    val id: String,
    val title: String,
    val description: String,
    val year: Int,
    val genres: List<String>,
    val rating: Float?,
    val isSeries: Boolean,
    val durationMinutes: Int?,
    val posterUrl: String? = null,
    val backdropUrl: String? = null,
    val playbackUrl: String? = null
)

data class MediaSource(
    val id: String,
    val name: String,
    val manifestUrl: String,
    val enabled: Boolean,
    val connected: Boolean,
    val description: String
)
