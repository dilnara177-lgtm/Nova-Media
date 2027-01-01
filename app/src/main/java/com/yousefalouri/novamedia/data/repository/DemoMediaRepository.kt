package com.yousefalouri.novamedia.data.repository

import com.yousefalouri.novamedia.data.local.NovaMediaDao
import com.yousefalouri.novamedia.data.local.entity.*
import com.yousefalouri.novamedia.domain.model.Media
import com.yousefalouri.novamedia.domain.model.MediaSource
import com.yousefalouri.novamedia.domain.repository.MediaRepository
import kotlinx.coroutines.flow.*
import java.net.URI
import java.net.URISyntaxException
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DemoMediaRepository @Inject constructor(private val dao: NovaMediaDao) : MediaRepository {
    // Labeled demo catalog. This is not a claim that the entries come from a third-party API.
    private val catalog = listOf(
        Media("demo-orbit", "Orbit Horizon", "A cinematic journey through a distant observatory.", 2025, listOf("Sci-Fi", "Drama"), 8.2f, false, 116),
        Media("demo-tides", "Silent Tides", "An atmospheric story about tides, memory, and return.", 2024, listOf("Drama"), 7.8f, false, 104),
        Media("demo-north", "North of Tomorrow", "A small expedition searches for a place beyond the maps.", 2023, listOf("Adventure"), 8.0f, false, 128),
        Media("demo-pulse", "The Pulse", "A sound engineer discovers a signal hidden in the city.", 2025, listOf("Mystery", "Thriller"), 7.5f, false, 98),
        Media("demo-blue", "Blue Meridian", "An oceanographer follows a changing line across the sea.", 2022, listOf("Documentary"), 8.4f, false, 92),
        Media("demo-echo", "Echo Station", "A serialized broadcast reaches farther than anyone expected.", 2025, listOf("Sci-Fi", "Series"), 8.6f, true, null),
        Media("demo-signal", "Signal Seven", "Seven days, seven voices, one unexplained transmission.", 2024, listOf("Mystery", "Series"), 7.9f, true, null),
        Media("demo-neon", "Neon Archive", "Archivists investigate a city that remembers itself.", 2023, listOf("Cyberpunk", "Series"), 8.1f, true, null)
    )

    override fun observeMedia(): Flow<List<Media>> = flowOf(catalog)
    override suspend fun getMedia(id: String): Media? = catalog.find { it.id == id }
    override suspend fun search(query: String): List<Media> {
        val needle = query.trim().lowercase()
        if (needle.isEmpty()) return catalog
        return catalog.filter { it.title.lowercase().contains(needle) || it.genres.any { g -> g.lowercase().contains(needle) } }
    }

    override fun observeFavorites(): Flow<List<String>> = dao.observeFavorites().map { it.map(FavoriteEntity::mediaId) }
    override suspend fun toggleFavorite(mediaId: String) {
        val entity = FavoriteEntity(mediaId, System.currentTimeMillis())
        if (dao.isFavorite(mediaId)) dao.removeFavorite(entity) else dao.setFavorite(entity)
    }
    override suspend fun isFavorite(mediaId: String) = dao.isFavorite(mediaId)
    override suspend fun saveProgress(mediaId: String, positionMs: Long, durationMs: Long) =
        dao.saveProgress(WatchProgressEntity(mediaId, positionMs, durationMs, System.currentTimeMillis()))
    override fun observeProgress(): Flow<Map<String, Pair<Long, Long>>> =
        dao.observeProgress().map { rows -> rows.associate { it.mediaId to (it.positionMs to it.durationMs) } }
    override suspend fun saveSearch(query: String) {
        if (query.isNotBlank()) dao.saveSearch(SearchHistoryEntity(query.trim(), System.currentTimeMillis()))
    }
    override fun observeSearchHistory(): Flow<List<String>> =
        dao.observeSearchHistory().map { it.map(SearchHistoryEntity::query) }

    override fun observeSources(): Flow<List<MediaSource>> =
        dao.observeSources().map { rows -> rows.map { MediaSource(it.id, it.name, it.manifestUrl, it.enabled, it.connected, it.description) } }
    override suspend fun addSource(url: String) {
        val uri = try {
            URI(url)
        } catch (e: URISyntaxException) {
            throw IllegalArgumentException("Invalid manifest URL", e)
        }
        require(uri.scheme?.equals("https", ignoreCase = true) == true) { "Sources must use HTTPS" }
        val host = uri.host ?: throw IllegalArgumentException("Manifest URL has no valid host")
        require(uri.userInfo == null && uri.fragment == null) {
            "Source URLs cannot contain credentials or fragments"
        }
        dao.upsertSource(
            SourceEntity(
                id = UUID.nameUUIDFromBytes(url.toByteArray()).toString(),
                name = host,
                manifestUrl = url,
                enabled = true,
                connected = false,
                description = "Manifest source (connection not checked)",
                updatedAt = System.currentTimeMillis()
            )
        )
    }
    override suspend fun deleteSource(id: String) =
        dao.deleteSource(SourceEntity(id, "", "", false, false, "", 0))
    override suspend fun setSourceEnabled(id: String, enabled: Boolean) {
        dao.observeSources().first().find { it.id == id }?.let {
            dao.upsertSource(SourceEntity(it.id, it.name, it.manifestUrl, enabled, it.connected, it.description, System.currentTimeMillis()))
        }
    }
}
