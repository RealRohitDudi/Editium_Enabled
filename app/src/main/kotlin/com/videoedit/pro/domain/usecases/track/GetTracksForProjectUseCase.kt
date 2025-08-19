package com.videoedit.pro.domain.usecases.track

import com.videoedit.pro.domain.entities.TimelineTrack
import com.videoedit.pro.domain.repositories.TimelineTrackRepository
import javax.inject.Inject

class GetTracksForProjectUseCase @Inject constructor(
    private val repository: TimelineTrackRepository
) {
    suspend operator fun invoke(projectId: String): List<TimelineTrack> = repository.getTracksForProject(projectId)
}
