package com.yousefalouri.novamedia.feature.player

import androidx.lifecycle.ViewModel
import com.yousefalouri.novamedia.domain.repository.MediaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class PlayerViewModel @Inject constructor(private val repository: MediaRepository) : ViewModel()
