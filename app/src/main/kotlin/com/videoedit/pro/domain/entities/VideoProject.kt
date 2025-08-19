package com.videoedit.pro.domain.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "projects")
data class VideoProject(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val name: String,
    val createdAt: Long,
    val modifiedAt: Long,
    val thumbnailPath: String?,
    val duration: Long = 0,
    val outputSettings: OutputSettings,
    val version: Int = 1
)

@Entity(tableName = "timeline_tracks")
data class TimelineTrack(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val projectId: String,
    val type: TrackType,
    val index: Int,
    val isEnabled: Boolean = true,
    val volume: Float = 1.0f
)

@Entity(tableName = "media_clips")
data class MediaClip(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val trackId: String,
    val sourceUri: String,
    val startTime: Long,
    val endTime: Long,
    val trimStart: Long = 0,
    val trimEnd: Long = 0,
    val transformations: String,
    val metadata: MediaMetadata
)

data class MediaMetadata(
    val originalDuration: Long,
    val width: Int,
    val height: Int,
    val frameRate: Float,
    val bitrate: Long,
    val codec: String,
    val mimeType: String
)

data class OutputSettings(
    val resolution: Resolution = Resolution.HD_1080,
    val frameRate: Int = 30,
    val bitrate: Long = 8_000_000,
    val codec: VideoCodec = VideoCodec.H264,
    val audioCodec: AudioCodec = AudioCodec.AAC,
    val audioBitrate: Long = 128_000
)

enum class Resolution(val width: Int, val height: Int) {
    SD_480(720, 480),
    HD_720(1280, 720),
    HD_1080(1920, 1080),
    UHD_4K(3840, 2160)
}

enum class VideoCodec { H264, H265, VP9, AV1 }
enum class AudioCodec { AAC, OPUS, MP3, VORBIS }
enum class TrackType { VIDEO, AUDIO, SUBTITLE, OVERLAY }
