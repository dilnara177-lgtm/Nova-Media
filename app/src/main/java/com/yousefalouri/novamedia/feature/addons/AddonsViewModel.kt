package com.yousefalouri.novamedia.feature.addons

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yousefalouri.novamedia.domain.repository.MediaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddonsViewModel @Inject constructor(private val repository: MediaRepository) : ViewModel() {
    val sources = repository.observeSources().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
    fun addSource(url: String, onResult: (String?) -> Unit) = viewModelScope.launch {
        try {
            repository.addSource(url)
            onResult(null)
        } catch (error: IllegalArgumentException) {
            onResult(error.message ?: "Invalid manifest URL")
        }
    }
    fun delete(id: String) = viewModelScope.launch { repository.deleteSource(id) }
    fun setEnabled(id: String, enabled: Boolean) = viewModelScope.launch { repository.setSourceEnabled(id, enabled) }
}
