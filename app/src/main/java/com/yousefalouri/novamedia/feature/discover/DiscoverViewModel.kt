package com.yousefalouri.novamedia.feature.discover

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yousefalouri.novamedia.domain.repository.MediaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class DiscoverViewModel @Inject constructor(repository: MediaRepository) : ViewModel() {
    val media = repository.observeMedia().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}
