package com.yousefalouri.novamedia.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.yousefalouri.novamedia.data.local.entity.*

@Database(
    entities = [FavoriteEntity::class, WatchProgressEntity::class, SearchHistoryEntity::class, SourceEntity::class],
    version = 1,
    exportSchema = false
)
abstract class NovaMediaDatabase : RoomDatabase() {
    abstract fun dao(): NovaMediaDao
}
