package com.yousefalouri.novamedia.feature.player

import androidx.lifecycle.ViewModel
import com.yousefalouri.novamedia.domain.repository.MediaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.first
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlayerViewModel @Inject constructor(private val repository: MediaRepository) : ViewModel() {
    suspend fun savedPosition(mediaId: String): Long =
        repository.observeProgress().first()[mediaId]?.first ?: 0L

    fun saveProgress(mediaId: String, positionMs: Long, durationMs: Long) {
        if (mediaId.isBlank() || durationMs <= 0) return
        viewModelScope.launch { repository.saveProgress(mediaId, positionMs, durationMs) }
    }
}
