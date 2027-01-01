package com.yousefalouri.novamedia.domain.repository

import com.yousefalouri.novamedia.domain.model.Media
import com.yousefalouri.novamedia.domain.model.MediaSource
import kotlinx.coroutines.flow.Flow

interface MediaRepository {
    fun observeMedia(): Flow<List<Media>>
    suspend fun getMedia(id: String): Media?
    suspend fun search(query: String): List<Media>
    fun observeFavorites(): Flow<List<String>>
    suspend fun toggleFavorite(mediaId: String)
    suspend fun isFavorite(mediaId: String): Boolean
    suspend fun saveProgress(mediaId: String, positionMs: Long, durationMs: Long)
    fun observeProgress(): Flow<Map<String, Pair<Long, Long>>>
    suspend fun saveSearch(query: String)
    fun observeSearchHistory(): Flow<List<String>>
    fun observeSources(): Flow<List<MediaSource>>
    suspend fun addSource(url: String)
    suspend fun deleteSource(id: String)
    suspend fun setSourceEnabled(id: String, enabled: Boolean)
}
