package com.videoedit.pro.di

import com.videoedit.pro.domain.repositories.VideoProjectRepository
import com.videoedit.pro.domain.repositories.TimelineTrackRepository
import com.videoedit.pro.domain.repositories.MediaClipRepository
import com.videoedit.pro.domain.usecases.project.CreateProjectUseCase
import com.videoedit.pro.domain.usecases.project.GetAllProjectsUseCase
import com.videoedit.pro.domain.usecases.project.UpdateProjectUseCase
import com.videoedit.pro.domain.usecases.project.DeleteProjectUseCase
import com.videoedit.pro.domain.usecases.track.CreateTrackUseCase
import com.videoedit.pro.domain.usecases.track.GetTracksForProjectUseCase
import com.videoedit.pro.domain.usecases.track.UpdateTrackUseCase
import com.videoedit.pro.domain.usecases.track.DeleteTrackUseCase
import com.videoedit.pro.domain.usecases.clip.CreateClipUseCase
import com.videoedit.pro.domain.usecases.clip.GetClipsForTrackUseCase
import com.videoedit.pro.domain.usecases.clip.UpdateClipUseCase
import com.videoedit.pro.domain.usecases.clip.DeleteClipUseCase
import com.videoedit.pro.domain.usecases.import.ImportVideoUseCase
import com.videoedit.pro.domain.usecases.timeline.TrimClipUseCase
import com.videoedit.pro.domain.usecases.export.ExportProjectUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {
    @Provides @Singleton
    fun provideCreateProjectUseCase(repo: VideoProjectRepository) = CreateProjectUseCase(repo)
    @Provides @Singleton
    fun provideGetAllProjectsUseCase(repo: VideoProjectRepository) = GetAllProjectsUseCase(repo)
    @Provides @Singleton
    fun provideUpdateProjectUseCase(repo: VideoProjectRepository) = UpdateProjectUseCase(repo)
    @Provides @Singleton
    fun provideDeleteProjectUseCase(repo: VideoProjectRepository) = DeleteProjectUseCase(repo)

    @Provides @Singleton
    fun provideCreateTrackUseCase(repo: TimelineTrackRepository) = CreateTrackUseCase(repo)
    @Provides @Singleton
    fun provideGetTracksForProjectUseCase(repo: TimelineTrackRepository) = GetTracksForProjectUseCase(repo)
    @Provides @Singleton
    fun provideUpdateTrackUseCase(repo: TimelineTrackRepository) = UpdateTrackUseCase(repo)
    @Provides @Singleton
    fun provideDeleteTrackUseCase(repo: TimelineTrackRepository) = DeleteTrackUseCase(repo)

    @Provides @Singleton
    fun provideCreateClipUseCase(repo: MediaClipRepository) = CreateClipUseCase(repo)
    @Provides @Singleton
    fun provideGetClipsForTrackUseCase(repo: MediaClipRepository) = GetClipsForTrackUseCase(repo)
    @Provides @Singleton
    fun provideUpdateClipUseCase(repo: MediaClipRepository) = UpdateClipUseCase(repo)
    @Provides @Singleton
    fun provideDeleteClipUseCase(repo: MediaClipRepository) = DeleteClipUseCase(repo)

    @Provides @Singleton
    fun provideImportVideoUseCase() = ImportVideoUseCase()
    @Provides @Singleton
    fun provideTrimClipUseCase() = TrimClipUseCase()
    @Provides @Singleton
    fun provideExportProjectUseCase() = ExportProjectUseCase()
}
