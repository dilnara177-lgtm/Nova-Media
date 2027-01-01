package com.yousefalouri.novamedia.feature.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yousefalouri.novamedia.domain.model.Media
import com.yousefalouri.novamedia.domain.repository.MediaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor(private val repository: MediaRepository) : ViewModel() {
    private val _media = MutableStateFlow<Media?>(null)
    val media = _media.asStateFlow()
    private val _favorite = MutableStateFlow(false)
    val favorite = _favorite.asStateFlow()

    fun load(id: String) = viewModelScope.launch {
        _media.value = repository.getMedia(id)
        _favorite.value = repository.isFavorite(id)
    }
    fun toggleFavorite() = viewModelScope.launch {
        val id = _media.value?.id ?: return@launch
        repository.toggleFavorite(id)
        _favorite.value = repository.isFavorite(id)
    }
}
