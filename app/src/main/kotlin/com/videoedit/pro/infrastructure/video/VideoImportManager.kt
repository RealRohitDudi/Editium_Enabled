package com.videoedit.pro.infrastructure.video

import android.content.ContentResolver
import android.content.Context
import android.graphics.Bitmap
import android.media.MediaMetadataRetriever
import android.net.Uri
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.request.FutureTarget
import com.bumptech.glide.request.target.Target
import com.videoedit.pro.domain.entities.MediaMetadata
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import timber.log.Timber
import java.io.File

class VideoImportManager(private val context: Context) {
    suspend fun extractMetadata(uri: Uri): MediaMetadata? = withContext(Dispatchers.IO) {
        val retriever = MediaMetadataRetriever()
        try {
            retriever.setDataSource(context, uri)
            val duration = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)?.toLongOrNull() ?: 0L
            val width = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH)?.toIntOrNull() ?: 0
            val height = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT)?.toIntOrNull() ?: 0
            val frameRate = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_CAPTURE_FRAMERATE)?.toFloatOrNull()
                ?: retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_FRAME_COUNT)?.toFloatOrNull() ?: 0f
            val bitrate = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_BITRATE)?.toLongOrNull() ?: 0L
            val codec = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_CODEC) ?: ""
            val mimeType = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_MIMETYPE) ?: ""
            MediaMetadata(
                originalDuration = duration,
                width = width,
                height = height,
                frameRate = frameRate,
                bitrate = bitrate,
                codec = codec,
                mimeType = mimeType
            )
        } catch (e: Exception) {
            Timber.e(e, "Failed to extract metadata for uri: $uri")
            null
        } finally {
            retriever.release()
        }
    }

    suspend fun generateThumbnail(uri: Uri): String? = withContext(Dispatchers.IO) {
        try {
            val future: FutureTarget<Bitmap> = Glide.with(context)
                .asBitmap()
                .load(uri)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .submit(Target.SIZE_ORIGINAL, Target.SIZE_ORIGINAL)
            val bitmap = future.get()
            val file = File(context.cacheDir, "thumb_${uri.hashCode()}.jpg")
            file.outputStream().use { out ->
                bitmap.compress(Bitmap.CompressFormat.JPEG, 90, out)
            }
            file.absolutePath
        } catch (e: Exception) {
            Timber.e(e, "Failed to generate thumbnail for uri: $uri")
            null
        }
    }

    fun validateVideoFile(uri: Uri): Boolean {
        return try {
            val cr: ContentResolver = context.contentResolver
            val type = cr.getType(uri)
            type != null && (type.startsWith("video/") &&
                (type.endsWith("mp4") || type.endsWith("mov") || type.endsWith("avi") || type.endsWith("mkv") || type.endsWith("webm")))
        } catch (e: Exception) {
            Timber.e(e, "Failed to validate video file: $uri")
            false
        }
    }
}
