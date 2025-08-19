package com.videoedit.pro.data.repositories

import com.videoedit.pro.domain.entities.VideoProject
import com.videoedit.pro.domain.repositories.VideoProjectRepository
import com.videoedit.pro.data.database.dao.VideoProjectDao
import javax.inject.Inject

class VideoProjectRepositoryImpl @Inject constructor(
    private val dao: VideoProjectDao
) : VideoProjectRepository {
    override suspend fun getProjectById(id: String): VideoProject? = dao.getProjectById(id)
    override suspend fun getAllProjects(): List<VideoProject> = dao.getAllProjects()
    override suspend fun insertProject(project: VideoProject) = dao.insertProject(project)
    override suspend fun updateProject(project: VideoProject) = dao.updateProject(project)
    override suspend fun deleteProject(project: VideoProject) = dao.deleteProject(project)
}
