package com.videoedit.pro.domain.repositories

import com.videoedit.pro.domain.entities.VideoProject

interface VideoProjectRepository {
    suspend fun getProjectById(id: String): VideoProject?
    suspend fun getAllProjects(): List<VideoProject>
    suspend fun insertProject(project: VideoProject)
    suspend fun updateProject(project: VideoProject)
    suspend fun deleteProject(project: VideoProject)
}
