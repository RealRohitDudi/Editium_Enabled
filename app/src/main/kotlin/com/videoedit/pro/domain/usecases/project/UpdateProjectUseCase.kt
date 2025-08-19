package com.videoedit.pro.domain.usecases.project

import com.videoedit.pro.domain.entities.VideoProject
import com.videoedit.pro.domain.repositories.VideoProjectRepository
import javax.inject.Inject

class UpdateProjectUseCase @Inject constructor(
    private val repository: VideoProjectRepository
) {
    suspend operator fun invoke(project: VideoProject) = repository.updateProject(project)
}
