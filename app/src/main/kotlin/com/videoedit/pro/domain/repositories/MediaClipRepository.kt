package com.videoedit.pro.domain.repositories

import com.videoedit.pro.domain.entities.MediaClip

interface MediaClipRepository {
    suspend fun getClipById(id: String): MediaClip?
    suspend fun getClipsForTrack(trackId: String): List<MediaClip>
    suspend fun insertClip(clip: MediaClip)
    suspend fun updateClip(clip: MediaClip)
    suspend fun deleteClip(clip: MediaClip)
}
