package com.videoedit.pro.domain.usecases.import

import android.content.Context
import android.net.Uri
import com.videoedit.pro.domain.entities.MediaMetadata
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ImportVideoUseCase {
    suspend fun extractMetadata(context: Context, uri: Uri): MediaMetadata? {
        // TODO: Implement using MediaMetadataRetriever
        return withContext(Dispatchers.IO) {
            null
        }
    }

    suspend fun generateThumbnail(context: Context, uri: Uri): String? {
        // TODO: Implement thumbnail generation and caching
        return withContext(Dispatchers.IO) {
            null
        }
    }
}
