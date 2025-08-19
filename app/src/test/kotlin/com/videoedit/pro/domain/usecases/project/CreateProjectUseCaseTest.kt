package com.videoedit.pro.domain.usecases.project

import com.videoedit.pro.domain.entities.VideoProject
import com.videoedit.pro.domain.repositories.VideoProjectRepository
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify

class CreateProjectUseCaseTest {
    private lateinit var repository: VideoProjectRepository
    private lateinit var useCase: CreateProjectUseCase

    @Before
    fun setUp() {
        repository = mock()
        useCase = CreateProjectUseCase(repository)
    }

    @Test
    fun `invoke calls insertProject`() = runTest {
        val project = mock<VideoProject>()
        useCase(project)
        verify(repository).insertProject(project)
    }
}
