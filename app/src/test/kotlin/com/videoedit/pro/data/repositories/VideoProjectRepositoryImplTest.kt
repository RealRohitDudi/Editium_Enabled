package com.videoedit.pro.data.repositories

import com.videoedit.pro.data.database.dao.VideoProjectDao
import com.videoedit.pro.domain.entities.VideoProject
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify

class VideoProjectRepositoryImplTest {
    private lateinit var dao: VideoProjectDao
    private lateinit var repository: VideoProjectRepositoryImpl

    @Before
    fun setUp() {
        dao = mock()
        repository = VideoProjectRepositoryImpl(dao)
    }

    @Test
    fun `getProjectById delegates to DAO`() = runTest {
        val id = "test-id"
        repository.getProjectById(id)
        verify(dao).getProjectById(id)
    }
}
