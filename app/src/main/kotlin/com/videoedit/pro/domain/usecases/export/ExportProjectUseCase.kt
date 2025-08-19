package com.videoedit.pro.domain.usecases.export

import com.videoedit.pro.domain.entities.VideoProject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ExportProjectUseCase {
    suspend operator fun invoke(project: VideoProject): Result<String> = withContext(Dispatchers.Default) {
        // TODO: Implement export logic using MediaTransformer and WorkManager
        Result.success("")
    }
}
