package com.videoedit.pro.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.videoedit.pro.domain.entities.VideoProject
import com.videoedit.pro.domain.entities.TimelineTrack
import com.videoedit.pro.domain.entities.MediaClip
import com.videoedit.pro.data.database.dao.VideoProjectDao
import com.videoedit.pro.data.database.dao.TimelineTrackDao
import com.videoedit.pro.data.database.dao.MediaClipDao

@Database(
    entities = [VideoProject::class, TimelineTrack::class, MediaClip::class],
    version = 1,
    exportSchema = true
)
@TypeConverters(EditiumTypeConverters::class)
abstract class EditiumDatabase : RoomDatabase() {
    abstract fun videoProjectDao(): VideoProjectDao
    abstract fun timelineTrackDao(): TimelineTrackDao
    abstract fun mediaClipDao(): MediaClipDao
}
