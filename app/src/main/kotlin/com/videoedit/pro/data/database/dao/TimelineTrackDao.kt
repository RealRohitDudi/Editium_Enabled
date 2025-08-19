package com.videoedit.pro.data.database.dao

import androidx.room.*
import com.videoedit.pro.domain.entities.TimelineTrack

@Dao
interface TimelineTrackDao {
    @Query("SELECT * FROM timeline_tracks WHERE id = :id")
    suspend fun getTrackById(id: String): TimelineTrack?

    @Query("SELECT * FROM timeline_tracks WHERE projectId = :projectId ORDER BY index ASC")
    suspend fun getTracksForProject(projectId: String): List<TimelineTrack>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTrack(track: TimelineTrack)

    @Update
    suspend fun updateTrack(track: TimelineTrack)

    @Delete
    suspend fun deleteTrack(track: TimelineTrack)
}
