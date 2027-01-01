package com.yousefalouri.novamedia.data.local

import androidx.room.*
import com.yousefalouri.novamedia.data.local.entity.*
import kotlinx.coroutines.flow.Flow

@Dao
interface NovaMediaDao {
    @Query("SELECT * FROM favorites ORDER BY addedAt DESC")
    fun observeFavorites(): Flow<List<FavoriteEntity>>
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun setFavorite(item: FavoriteEntity)
    @Delete
    suspend fun removeFavorite(item: FavoriteEntity)
    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE mediaId = :mediaId)")
    suspend fun isFavorite(mediaId: String): Boolean

    @Query("SELECT * FROM watch_progress ORDER BY updatedAt DESC")
    fun observeProgress(): Flow<List<WatchProgressEntity>>
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveProgress(item: WatchProgressEntity)

    @Query("SELECT * FROM search_history ORDER BY searchedAt DESC LIMIT 20")
    fun observeSearchHistory(): Flow<List<SearchHistoryEntity>>
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveSearch(item: SearchHistoryEntity)

    @Query("SELECT * FROM sources ORDER BY updatedAt DESC")
    fun observeSources(): Flow<List<SourceEntity>>
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertSource(item: SourceEntity)
    @Delete
    suspend fun deleteSource(item: SourceEntity)
}
