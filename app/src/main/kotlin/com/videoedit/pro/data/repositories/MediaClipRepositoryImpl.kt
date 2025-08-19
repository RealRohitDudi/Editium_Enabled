package com.videoedit.pro.data.repositories

import com.videoedit.pro.domain.entities.MediaClip
import com.videoedit.pro.domain.repositories.MediaClipRepository
import com.videoedit.pro.data.database.dao.MediaClipDao
import javax.inject.Inject

class MediaClipRepositoryImpl @Inject constructor(
    private val dao: MediaClipDao
) : MediaClipRepository {
    override suspend fun getClipById(id: String): MediaClip? = dao.getClipById(id)
    override suspend fun getClipsForTrack(trackId: String): List<MediaClip> = dao.getClipsForTrack(trackId)
    override suspend fun insertClip(clip: MediaClip) = dao.insertClip(clip)
    override suspend fun updateClip(clip: MediaClip) = dao.updateClip(clip)
    override suspend fun deleteClip(clip: MediaClip) = dao.deleteClip(clip)
}
