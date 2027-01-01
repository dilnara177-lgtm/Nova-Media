package com.yousefalouri.novamedia.core.di

import android.content.Context
import androidx.room.Room
import com.yousefalouri.novamedia.data.local.NovaMediaDao
import com.yousefalouri.novamedia.data.local.NovaMediaDatabase
import com.yousefalouri.novamedia.data.repository.DemoMediaRepository
import com.yousefalouri.novamedia.domain.repository.MediaRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides @Singleton
    fun provideDatabase(@ApplicationContext context: Context): NovaMediaDatabase =
        Room.databaseBuilder(context, NovaMediaDatabase::class.java, "nova-media.db").fallbackToDestructiveMigration().build()
    @Provides
    fun provideDao(database: NovaMediaDatabase): NovaMediaDao = database.dao()
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton
    abstract fun bindMediaRepository(repository: DemoMediaRepository): MediaRepository
}
