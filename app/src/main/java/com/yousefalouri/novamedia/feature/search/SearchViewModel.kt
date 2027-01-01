package com.yousefalouri.novamedia.feature.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yousefalouri.novamedia.domain.model.Media
import com.yousefalouri.novamedia.domain.repository.MediaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(private val repository: MediaRepository) : ViewModel() {
    private val _results = MutableStateFlow<List<Media>>(emptyList())
    val results = _results.asStateFlow()
    private val _history = MutableStateFlow<List<String>>(emptyList())
    val history = _history.asStateFlow()
    private var job: Job? = null

    init {
        viewModelScope.launch {
            repository.observeSearchHistory().collect { _history.value = it }
        }
    }
    fun search(query: String) {
        job?.cancel()
        job = viewModelScope.launch {
            delay(150)
            _results.value = repository.search(query)
            if (query.isNotBlank()) repository.saveSearch(query)
        }
    }
}
