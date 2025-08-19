package com.ayman.issa.thmanyah.domain.usecase

import com.ayman.issa.thmanyah.domain.model.ContentItem
import com.ayman.issa.thmanyah.domain.model.ContentType
import com.ayman.issa.thmanyah.domain.model.Section
import com.ayman.issa.thmanyah.domain.model.SectionType
import com.ayman.issa.thmanyah.domain.repository.ContentRepository
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class GetAllSectionsUseCaseTest {
    
    private lateinit var useCase: GetAllSectionsUseCase
    private lateinit var mockRepository: ContentRepository
    
    @Before
    fun setup() {
        mockRepository = mock()
        useCase = GetAllSectionsUseCase(mockRepository)
    }
    
    @Test
    fun `invoke should return sections from repository`() = runTest {
        val mockSections = listOf(
            Section(
                id = "section_1",
                name = "Test Section 1",
                type = SectionType.SQUARE,
                contentType = ContentType.PODCAST,
                order = 1,
                contentItems = listOf(
                    ContentItem(
                        id = "content_1",
                        title = "Test Content 1",
                        description = "Test Description 1",
                        imageUrl = "https://example.com/1.jpg",
                        audioUrl = "https://example.com/1.mp3",
                        duration = "3:00",
                        author = "Test Author 1",
                        publishDate = "2024-01-01",
                        publishedAt = "2024-01-01T00:00:00Z",
                        episodeCount = 5,
                        contentType = ContentType.PODCAST,
                        sectionId = "section_1"
                    )
                )
            ),
            Section(
                id = "section_2",
                name = "Test Section 2",
                type = SectionType.TWO_LINES_GRID,
                contentType = ContentType.EPISODE,
                order = 2,
                contentItems = listOf(
                    ContentItem(
                        id = "content_2",
                        title = "Test Content 2",
                        description = "Test Description 2",
                        imageUrl = "https://example.com/2.jpg",
                        audioUrl = "https://example.com/2.mp3",
                        duration = "5:00",
                        author = "Test Author 2",
                        publishDate = "2024-01-02",
                        publishedAt = "2024-01-02T00:00:00Z",
                        episodeCount = 3,
                        contentType = ContentType.EPISODE,
                        sectionId = "section_2"
                    )
                )
            )
        )
        
        whenever(mockRepository.getAllSections()).thenReturn(flowOf(mockSections))
        
        val result = useCase().toList()
        
        assertEquals(1, result.size)
        assertEquals(mockSections, result[0])
        assertEquals(2, result[0].size)
        assertEquals("Test Section 1", result[0][0].name)
        assertEquals("Test Section 2", result[0][1].name)
    }
    
    @Test
    fun `invoke should return empty list when repository returns empty`() = runTest {
        whenever(mockRepository.getAllSections()).thenReturn(flowOf(emptyList()))
        
        val result = useCase().toList()
        
        assertEquals(1, result.size)
        assertTrue(result[0].isEmpty())
    }
    
    @Test
    fun `invoke should handle single section correctly`() = runTest {
        val singleSection = Section(
            id = "single_section",
            name = "Single Section",
            type = SectionType.QUEUE,
            contentType = ContentType.AUDIO_BOOK,
            order = 1,
            contentItems = emptyList()
        )
        
        whenever(mockRepository.getAllSections()).thenReturn(flowOf(listOf(singleSection)))
        
        val result = useCase().toList()
        
        assertEquals(1, result.size)
        assertEquals(1, result[0].size)
        assertEquals("Single Section", result[0][0].name)
        assertEquals(SectionType.QUEUE, result[0][0].type)
        assertEquals(ContentType.AUDIO_BOOK, result[0][0].contentType)
    }
    
    @Test
    fun `invoke should preserve section order from repository`() = runTest {
        val sections = listOf(
            Section(
                id = "section_3",
                name = "Third Section",
                type = SectionType.SQUARE,
                contentType = ContentType.PODCAST,
                order = 3,
                contentItems = emptyList()
            ),
            Section(
                id = "section_1",
                name = "First Section",
                type = SectionType.SQUARE,
                contentType = ContentType.PODCAST,
                order = 1,
                contentItems = emptyList()
            ),
            Section(
                id = "section_2",
                name = "Second Section",
                type = SectionType.SQUARE,
                contentType = ContentType.PODCAST,
                order = 2,
                contentItems = emptyList()
            )
        )
        
        whenever(mockRepository.getAllSections()).thenReturn(flowOf(sections))
        
        val result = useCase().toList()
        
        assertEquals(1, result.size)
        assertEquals(3, result[0].size)
        assertEquals("Third Section", result[0][0].name)
        assertEquals("First Section", result[0][1].name)
        assertEquals("Second Section", result[0][2].name)
    }
}
