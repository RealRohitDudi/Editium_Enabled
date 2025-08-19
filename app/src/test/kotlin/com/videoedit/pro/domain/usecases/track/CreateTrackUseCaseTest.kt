package com.videoedit.pro.domain.usecases.track

import com.videoedit.pro.domain.entities.TimelineTrack
import com.videoedit.pro.domain.repositories.TimelineTrackRepository
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify

class CreateTrackUseCaseTest {
    private lateinit var repository: TimelineTrackRepository
    private lateinit var useCase: CreateTrackUseCase

    @Before
    fun setUp() {
        repository = mock()
        useCase = CreateTrackUseCase(repository)
    }

    @Test
    fun `invoke calls insertTrack`() = runTest {
        val track = mock<TimelineTrack>()
        useCase(track)
        verify(repository).insertTrack(track)
    }
}
