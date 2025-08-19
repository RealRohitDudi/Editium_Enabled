package com.videoedit.pro.data.repositories

import com.videoedit.pro.data.database.dao.TimelineTrackDao
import com.videoedit.pro.domain.entities.TimelineTrack
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify

class TimelineTrackRepositoryImplTest {
    private lateinit var dao: TimelineTrackDao
    private lateinit var repository: TimelineTrackRepositoryImpl

    @Before
    fun setUp() {
        dao = mock()
        repository = TimelineTrackRepositoryImpl(dao)
    }

    @Test
    fun `getTrackById delegates to DAO`() = runTest {
        val id = "test-id"
        repository.getTrackById(id)
        verify(dao).getTrackById(id)
    }
}
