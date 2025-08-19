package com.videoedit.pro.domain.repositories

import com.videoedit.pro.domain.entities.TimelineTrack

interface TimelineTrackRepository {
    suspend fun getTrackById(id: String): TimelineTrack?
    suspend fun getTracksForProject(projectId: String): List<TimelineTrack>
    suspend fun insertTrack(track: TimelineTrack)
    suspend fun updateTrack(track: TimelineTrack)
    suspend fun deleteTrack(track: TimelineTrack)
}
