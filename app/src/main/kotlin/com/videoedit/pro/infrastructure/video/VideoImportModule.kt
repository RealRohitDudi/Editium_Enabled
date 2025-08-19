package com.videoedit.pro.infrastructure.video

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object VideoImportModule {
    @Provides
    @Singleton
    fun provideVideoImportManager(@ApplicationContext context: Context): VideoImportManager =
        VideoImportManager(context)
}
