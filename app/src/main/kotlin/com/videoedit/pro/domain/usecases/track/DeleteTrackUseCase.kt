package com.videoedit.pro.domain.usecases.track

import com.videoedit.pro.domain.entities.TimelineTrack
import com.videoedit.pro.domain.repositories.TimelineTrackRepository
import javax.inject.Inject

class DeleteTrackUseCase @Inject constructor(
    private val repository: TimelineTrackRepository
) {
    suspend operator fun invoke(track: TimelineTrack) = repository.deleteTrack(track)
}
