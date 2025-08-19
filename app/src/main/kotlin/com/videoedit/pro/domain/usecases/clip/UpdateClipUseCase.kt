package com.videoedit.pro.domain.usecases.clip

import com.videoedit.pro.domain.entities.MediaClip
import com.videoedit.pro.domain.repositories.MediaClipRepository
import javax.inject.Inject

class UpdateClipUseCase @Inject constructor(
    private val repository: MediaClipRepository
) {
    suspend operator fun invoke(clip: MediaClip) = repository.updateClip(clip)
}
