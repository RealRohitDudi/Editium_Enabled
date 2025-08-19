package com.videoedit.pro.data.database.dao

import androidx.room.*
import com.videoedit.pro.domain.entities.MediaClip

@Dao
interface MediaClipDao {
    @Query("SELECT * FROM media_clips WHERE id = :id")
    suspend fun getClipById(id: String): MediaClip?

    @Query("SELECT * FROM media_clips WHERE trackId = :trackId ORDER BY startTime ASC")
    suspend fun getClipsForTrack(trackId: String): List<MediaClip>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertClip(clip: MediaClip)

    @Update
    suspend fun updateClip(clip: MediaClip)

    @Delete
    suspend fun deleteClip(clip: MediaClip)
}
