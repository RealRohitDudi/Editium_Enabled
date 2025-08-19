package com.videoedit.pro.domain.usecases.project

import com.videoedit.pro.domain.entities.VideoProject
import com.videoedit.pro.domain.repositories.VideoProjectRepository
import javax.inject.Inject

class GetAllProjectsUseCase @Inject constructor(
    private val repository: VideoProjectRepository
) {
    suspend operator fun invoke(): List<VideoProject> = repository.getAllProjects()
}
