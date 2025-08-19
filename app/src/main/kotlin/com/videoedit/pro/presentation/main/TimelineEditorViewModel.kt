package com.videoedit.pro.presentation.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.videoedit.pro.domain.entities.MediaClip
import com.videoedit.pro.domain.usecases.timeline.TrimClipUseCase
import com.videoedit.pro.infrastructure.video.VideoImportManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TimelineEditorViewModel @Inject constructor(
    private val trimClipUseCase: TrimClipUseCase,
    private val videoImportManager: VideoImportManager
) : ViewModel() {
    private val _clips = MutableStateFlow<List<MediaClip>>(emptyList())
    val clips: StateFlow<List<MediaClip>> = _clips

    private val _selectedClip = MutableStateFlow<MediaClip?>(null)
    val selectedClip: StateFlow<MediaClip?> = _selectedClip

    fun setClips(clips: List<MediaClip>) {
        _clips.value = clips
    }

    fun selectClip(clip: MediaClip) {
        _selectedClip.value = clip
    }

    fun trimSelectedClip(trimStart: Long, trimEnd: Long) {
        val clip = _selectedClip.value ?: return
        viewModelScope.launch {
            val trimmed = trimClipUseCase(clip, trimStart, trimEnd)
            _clips.value = _clips.value.map { if (it.id == trimmed.id) trimmed else it }
            _selectedClip.value = trimmed
        }
    }
}
