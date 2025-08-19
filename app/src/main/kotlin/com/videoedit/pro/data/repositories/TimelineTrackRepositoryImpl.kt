package com.videoedit.pro.data.repositories

import com.videoedit.pro.domain.entities.TimelineTrack
import com.videoedit.pro.domain.repositories.TimelineTrackRepository
import com.videoedit.pro.data.database.dao.TimelineTrackDao
import javax.inject.Inject

class TimelineTrackRepositoryImpl @Inject constructor(
    private val dao: TimelineTrackDao
) : TimelineTrackRepository {
    override suspend fun getTrackById(id: String): TimelineTrack? = dao.getTrackById(id)
    override suspend fun getTracksForProject(projectId: String): List<TimelineTrack> = dao.getTracksForProject(projectId)
    override suspend fun insertTrack(track: TimelineTrack) = dao.insertTrack(track)
    override suspend fun updateTrack(track: TimelineTrack) = dao.updateTrack(track)
    override suspend fun deleteTrack(track: TimelineTrack) = dao.deleteTrack(track)
}
