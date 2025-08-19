package com.videoedit.pro.domain.usecases.clip

import com.videoedit.pro.domain.entities.MediaClip
import com.videoedit.pro.domain.repositories.MediaClipRepository
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify

class CreateClipUseCaseTest {
    private lateinit var repository: MediaClipRepository
    private lateinit var useCase: CreateClipUseCase

    @Before
    fun setUp() {
        repository = mock()
        useCase = CreateClipUseCase(repository)
    }

    @Test
    fun `invoke calls insertClip`() = runTest {
        val clip = mock<MediaClip>()
        useCase(clip)
        verify(repository).insertClip(clip)
    }
}
