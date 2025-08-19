package com.videoedit.pro.data.repositories

import com.videoedit.pro.data.database.dao.MediaClipDao
import com.videoedit.pro.domain.entities.MediaClip
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify

class MediaClipRepositoryImplTest {
    private lateinit var dao: MediaClipDao
    private lateinit var repository: MediaClipRepositoryImpl

    @Before
    fun setUp() {
        dao = mock()
        repository = MediaClipRepositoryImpl(dao)
    }

    @Test
    fun `getClipById delegates to DAO`() = runTest {
        val id = "test-id"
        repository.getClipById(id)
        verify(dao).getClipById(id)
    }
}
