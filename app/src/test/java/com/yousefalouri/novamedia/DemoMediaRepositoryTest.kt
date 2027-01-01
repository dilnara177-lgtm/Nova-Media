package com.yousefalouri.novamedia

import com.yousefalouri.novamedia.data.repository.DemoMediaRepository
import com.yousefalouri.novamedia.data.local.NovaMediaDao
import com.yousefalouri.novamedia.data.local.entity.*
import kotlinx.coroutines.flow.Flow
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
    }

    private class FakeDao : NovaMediaDao {
        override fun observeFavorites(): Flow<List<FavoriteEntity>> = flowOf(emptyList())
        override suspend fun setFavorite(item: FavoriteEntity) {}
        override suspend fun removeFavorite(item: FavoriteEntity) {}
        override suspend fun isFavorite(mediaId: String) = false
        override fun observeProgress(): Flow<List<WatchProgressEntity>> = flowOf(emptyList())
        override suspend fun saveProgress(item: WatchProgressEntity) {}
        override fun observeSearchHistory(): Flow<List<SearchHistoryEntity>> = flowOf(emptyList())
        override suspend fun saveSearch(item: SearchHistoryEntity) {}
        override fun observeSources(): Flow<List<SourceEntity>> = flowOf(emptyList())
        override suspend fun upsertSource(item: SourceEntity) {}
        override suspend fun deleteSource(item: SourceEntity) {}
    }
}
