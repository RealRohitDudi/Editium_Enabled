package com.videoedit.pro.infrastructure.export

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.Data
import androidx.work.ForegroundInfo
import androidx.work.workDataOf
import com.videoedit.pro.domain.entities.VideoProject
import com.videoedit.pro.domain.repositories.VideoProjectRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import timber.log.Timber

@HiltWorker
class ExportWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val projectRepository: VideoProjectRepository
) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result = withContext(Dispatchers.Default) {
        val projectId = inputData.getString(KEY_PROJECT_ID) ?: return@withContext Result.failure()
        try {
            setProgress(workDataOf(KEY_PROGRESS to 0))
            val project = projectRepository.getProjectById(projectId) ?: return@withContext Result.failure()
            // TODO: Use MediaTransformer to export the project with output settings
            // Simulate export progress
            for (i in 1..100 step 10) {
                setProgress(workDataOf(KEY_PROGRESS to i))
                kotlinx.coroutines.delay(200)
            }
            setProgress(workDataOf(KEY_PROGRESS to 100))
            Result.success(workDataOf(KEY_OUTPUT_PATH to "/path/to/exported/video.mp4"))
        } catch (e: Exception) {
            Timber.e(e, "Export failed for project $projectId")
            Result.failure()
        }
    }

    companion object {
        const val KEY_PROJECT_ID = "project_id"
        const val KEY_PROGRESS = "progress"
        const val KEY_OUTPUT_PATH = "output_path"
    }
}
