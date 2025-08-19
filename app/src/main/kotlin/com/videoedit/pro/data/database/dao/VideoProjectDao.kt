package com.videoedit.pro.data.database.dao

import androidx.room.*
import com.videoedit.pro.domain.entities.VideoProject

@Dao
interface VideoProjectDao {
    @Query("SELECT * FROM projects WHERE id = :id")
    suspend fun getProjectById(id: String): VideoProject?

    @Query("SELECT * FROM projects ORDER BY modifiedAt DESC")
    suspend fun getAllProjects(): List<VideoProject>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProject(project: VideoProject)

    @Update
    suspend fun updateProject(project: VideoProject)

    @Delete
    suspend fun deleteProject(project: VideoProject)
}
