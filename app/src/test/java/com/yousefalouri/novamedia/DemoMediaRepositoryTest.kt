package com.yousefalouri.novamedia

import com.yousefalouri.novamedia.data.repository.DemoMediaRepository
import com.yousefalouri.novamedia.data.local.NovaMediaDao
import com.yousefalouri.novamedia.data.local.entity.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class DemoMediaRepositoryTest {
    private val dao = FakeDao()
    private val repository = DemoMediaRepository(dao)

    @Test fun demoCatalogSearchIsCaseInsensitive() = runBlocking {
        assertTrue(repository.search("ORBIT").any { it.id == "demo-orbit" })
        assertTrue(repository.search("mystery").isNotEmpty())
    }

    @Test fun sourceRequiresHttps() = runBlocking {
        var rejected = false
        try { repository.addSource("http://example.com/manifest.json") } catch (_: IllegalArgumentException) { rejected = true }
        assertTrue(rejected)

        rejected = false
        try { repository.addSource("example.com/manifest.json") } catch (_: IllegalArgumentException) { rejected = true }
        assertTrue(rejected)
    }

    @Test fun sourceRequiresHostAndDoesNotClaimUntestedConnection() = runBlocking {
        var rejected = false
        try { repository.addSource("https:///manifest.json") } catch (_: IllegalArgumentException) { rejected = true }
        assertTrue(rejected)

        repository.addSource("https://media.example/manifest.json")
        val saved = dao.source
        assertNotNull(saved)
        assertEquals("media.example", saved?.name)
        assertFalse(saved?.connected ?: true)
        assertTrue((saved?.updatedAt ?: 0L) > 0L)
    }

    @Test fun favoritesAndPlaybackProgressArePersisted() = runBlocking {
        repository.toggleFavorite("demo-orbit")
        assertTrue(repository.isFavorite("demo-orbit"))
        repository.toggleFavorite("demo-orbit")
        assertFalse(repository.isFavorite("demo-orbit"))

        repository.saveProgress("demo-orbit", 2_500L, 10_000L)
        assertEquals(2_500L to 10_000L, repository.observeProgress().first()["demo-orbit"])
    }

    private class FakeDao : NovaMediaDao {
        var source: SourceEntity? = null
        private val favorites = linkedMapOf<String, FavoriteEntity>()
        private val progress = linkedMapOf<String, WatchProgressEntity>()
        override fun observeFavorites(): Flow<List<FavoriteEntity>> = flowOf(favorites.values.toList())
        override suspend fun setFavorite(item: FavoriteEntity) { favorites[item.mediaId] = item }
        override suspend fun removeFavorite(item: FavoriteEntity) { favorites.remove(item.mediaId) }
        override suspend fun isFavorite(mediaId: String) = mediaId in favorites
        override fun observeProgress(): Flow<List<WatchProgressEntity>> = flowOf(progress.values.toList())
        override suspend fun saveProgress(item: WatchProgressEntity) { progress[item.mediaId] = item }
        override fun observeSearchHistory(): Flow<List<SearchHistoryEntity>> = flowOf(emptyList())
        override suspend fun saveSearch(item: SearchHistoryEntity) {}
        override fun observeSources(): Flow<List<SourceEntity>> = flowOf(listOfNotNull(source))
        override suspend fun upsertSource(item: SourceEntity) { source = item }
        override suspend fun deleteSource(item: SourceEntity) { if (source?.id == item.id) source = null }
    }
}
