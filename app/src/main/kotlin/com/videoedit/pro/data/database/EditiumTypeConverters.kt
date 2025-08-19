package com.videoedit.pro.data.database

import androidx.room.TypeConverter
import com.videoedit.pro.domain.entities.OutputSettings
import com.videoedit.pro.domain.entities.MediaMetadata
import com.videoedit.pro.domain.entities.Resolution
import com.videoedit.pro.domain.entities.VideoCodec
import com.videoedit.pro.domain.entities.AudioCodec
import com.videoedit.pro.domain.entities.TrackType
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

object EditiumTypeConverters {
    @TypeConverter
    @JvmStatic
    fun fromOutputSettings(value: OutputSettings): String = Json.encodeToString(value)
    @TypeConverter
    @JvmStatic
    fun toOutputSettings(value: String): OutputSettings = Json.decodeFromString(value)

    @TypeConverter
    @JvmStatic
    fun fromMediaMetadata(value: MediaMetadata): String = Json.encodeToString(value)
    @TypeConverter
    @JvmStatic
    fun toMediaMetadata(value: String): MediaMetadata = Json.decodeFromString(value)

    @TypeConverter
    @JvmStatic
    fun fromResolution(value: Resolution): String = value.name
    @TypeConverter
    @JvmStatic
    fun toResolution(value: String): Resolution = Resolution.valueOf(value)

    @TypeConverter
    @JvmStatic
    fun fromVideoCodec(value: VideoCodec): String = value.name
    @TypeConverter
    @JvmStatic
    fun toVideoCodec(value: String): VideoCodec = VideoCodec.valueOf(value)

    @TypeConverter
    @JvmStatic
    fun fromAudioCodec(value: AudioCodec): String = value.name
    @TypeConverter
    @JvmStatic
    fun toAudioCodec(value: String): AudioCodec = AudioCodec.valueOf(value)

    @TypeConverter
    @JvmStatic
    fun fromTrackType(value: TrackType): String = value.name
    @TypeConverter
    @JvmStatic
    fun toTrackType(value: String): TrackType = TrackType.valueOf(value)
}
