package com.videoedit.pro.infrastructure.export

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.work.*
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class ExportManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val workManager = WorkManager.getInstance(context)

    fun startExport(projectId: String): LiveData<WorkInfo> {
        val exportRequest = OneTimeWorkRequestBuilder<ExportWorker>()
            .setInputData(workDataOf(ExportWorker.KEY_PROJECT_ID to projectId))
            .build()
        workManager.enqueue(exportRequest)
        return workManager.getWorkInfoByIdLiveData(exportRequest.id)
    }
}
