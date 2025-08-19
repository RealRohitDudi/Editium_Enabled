package com.videoedit.pro.domain.usecases.clip

import com.videoedit.pro.domain.entities.MediaClip
import com.videoedit.pro.domain.repositories.MediaClipRepository
import javax.inject.Inject

class GetClipsForTrackUseCase @Inject constructor(
    private val repository: MediaClipRepository
) {
    suspend operator fun invoke(trackId: String): List<MediaClip> = repository.getClipsForTrack(trackId)
}
