package com.videoedit.pro.domain.usecases.timeline

import com.videoedit.pro.domain.entities.MediaClip
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TrimClipUseCase {
    suspend operator fun invoke(clip: MediaClip, trimStart: Long, trimEnd: Long): MediaClip = withContext(Dispatchers.Default) {
        // TODO: Implement frame-accurate trimming using MediaTransformer
        clip.copy(trimStart = trimStart, trimEnd = trimEnd)
    }
}
