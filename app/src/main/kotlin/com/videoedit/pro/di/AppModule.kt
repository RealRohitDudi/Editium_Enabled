package com.videoedit.pro.di

import android.content.Context
import androidx.room.Room
import com.videoedit.pro.data.database.EditiumDatabase
import com.videoedit.pro.data.database.dao.VideoProjectDao
import com.videoedit.pro.data.database.dao.TimelineTrackDao
import com.videoedit.pro.data.database.dao.MediaClipDao
import com.videoedit.pro.data.repositories.VideoProjectRepositoryImpl
import com.videoedit.pro.data.repositories.TimelineTrackRepositoryImpl
import com.videoedit.pro.data.repositories.MediaClipRepositoryImpl
import com.videoedit.pro.domain.repositories.VideoProjectRepository
import com.videoedit.pro.domain.repositories.TimelineTrackRepository
import com.videoedit.pro.domain.repositories.MediaClipRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDatabase(appContext: Context): EditiumDatabase =
        Room.databaseBuilder(appContext, EditiumDatabase::class.java, "editium.db").build()

    @Provides
    fun provideVideoProjectDao(db: EditiumDatabase): VideoProjectDao = db.videoProjectDao()

    @Provides
    fun provideTimelineTrackDao(db: EditiumDatabase): TimelineTrackDao = db.timelineTrackDao()

    @Provides
    fun provideMediaClipDao(db: EditiumDatabase): MediaClipDao = db.mediaClipDao()

    @Provides
    @Singleton
    fun provideVideoProjectRepository(dao: VideoProjectDao): VideoProjectRepository =
        VideoProjectRepositoryImpl(dao)

    @Provides
    @Singleton
    fun provideTimelineTrackRepository(dao: TimelineTrackDao): TimelineTrackRepository =
        TimelineTrackRepositoryImpl(dao)

    @Provides
    @Singleton
    fun provideMediaClipRepository(dao: MediaClipDao): MediaClipRepository =
        MediaClipRepositoryImpl(dao)
}
