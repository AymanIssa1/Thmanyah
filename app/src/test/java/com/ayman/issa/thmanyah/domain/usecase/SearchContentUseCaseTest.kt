package com.ayman.issa.thmanyah.domain.usecase

import com.ayman.issa.thmanyah.domain.model.ContentItem
import com.ayman.issa.thmanyah.domain.model.ContentType
import com.ayman.issa.thmanyah.domain.model.Section
import com.ayman.issa.thmanyah.domain.model.SectionType
import com.ayman.issa.thmanyah.domain.repository.ContentRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class SearchContentUseCaseTest {
    
    private lateinit var useCase: SearchContentUseCase
    private lateinit var mockRepository: ContentRepository
    
    @Before
    fun setup() {
        mockRepository = mock()
        useCase = SearchContentUseCase(mockRepository)
    }
    
    @Test
    fun `invoke should return search results from repository`() = runTest {
        val searchQuery = "test query"
        val mockSearchResults = listOf(
            Section(
                id = "search_section_1",
                name = "Search Result 1",
                type = SectionType.SQUARE,
                contentType = ContentType.PODCAST,
                order = 1,
                contentItems = listOf(
                    ContentItem(
                        id = "search_content_1",
                        title = "Search Content 1",
                        description = "Search Description 1",
                        imageUrl = "https://example.com/search1.jpg",
                        audioUrl = "https://example.com/search1.mp3",
                        duration = "4:00",
                        author = "Search Author 1",
                        publishDate = "2024-01-01",
                        publishedAt = "2024-01-01T00:00:00Z",
                        episodeCount = 7,
                        contentType = ContentType.PODCAST,
                        sectionId = "search_section_1"
                    )
                )
            ),
            Section(
                id = "search_section_2",
                name = "Search Result 2",
                type = SectionType.TWO_LINES_GRID,
                contentType = ContentType.EPISODE,
                order = 2,
                contentItems = listOf(
                    ContentItem(
                        id = "search_content_2",
                        title = "Search Content 2",
                        description = "Search Description 2",
                        imageUrl = "https://example.com/search2.jpg",
                        audioUrl = "https://example.com/search2.mp3",
                        duration = "6:00",
                        author = "Search Author 2",
                        publishDate = "2024-01-02",
                        publishedAt = "2024-01-02T00:00:00Z",
                        episodeCount = 4,
                        contentType = ContentType.EPISODE,
                        sectionId = "search_section_2"
                    )
                )
            )
        )
        
        whenever(mockRepository.searchContent(searchQuery)).thenReturn(mockSearchResults)
        
        val result = useCase(searchQuery)
        
        assertEquals(2, result.size)
        assertEquals("Search Result 1", result[0].name)
        assertEquals("Search Result 2", result[1].name)
        assertEquals(1, result[0].contentItems.size)
        assertEquals(1, result[1].contentItems.size)
        assertEquals("Search Content 1", result[0].contentItems[0].title)
        assertEquals("Search Content 2", result[1].contentItems[0].title)
    }
    
    @Test
    fun `invoke should return empty list when no search results`() = runTest {
        val searchQuery = "no results query"
        whenever(mockRepository.searchContent(searchQuery)).thenReturn(emptyList())
        
        val result = useCase(searchQuery)
        
        assertTrue(result.isEmpty())
    }
    
    @Test
    fun `invoke should handle single search result`() = runTest {
        val searchQuery = "single result query"
        val singleResult = Section(
            id = "single_search_section",
            name = "Single Search Result",
            type = SectionType.QUEUE,
            contentType = ContentType.AUDIO_BOOK,
            order = 1,
            contentItems = emptyList()
        )
        
        whenever(mockRepository.searchContent(searchQuery)).thenReturn(listOf(singleResult))
        
        val result = useCase(searchQuery)
        
        assertEquals(1, result.size)
        assertEquals("Single Search Result", result[0].name)
        assertEquals(SectionType.QUEUE, result[0].type)
        assertEquals(ContentType.AUDIO_BOOK, result[0].contentType)
    }
    
    @Test
    fun `invoke should handle search query with special characters`() = runTest {
        val searchQuery = "test@query#123!$%^&*()"
        val mockResults = listOf(
            Section(
                id = "special_char_section",
                name = "Special Char Section",
                type = SectionType.SQUARE,
                contentType = ContentType.PODCAST,
                order = 1,
                contentItems = emptyList()
            )
        )
        
        whenever(mockRepository.searchContent(searchQuery)).thenReturn(mockResults)
        
        val result = useCase(searchQuery)
        
        assertEquals(1, result.size)
        assertEquals("Special Char Section", result[0].name)
    }
    
    @Test
    fun `invoke should handle empty search query`() = runTest {
        val searchQuery = ""
        val mockResults = listOf(
            Section(
                id = "empty_query_section",
                name = "Empty Query Section",
                type = SectionType.SQUARE,
                contentType = ContentType.PODCAST,
                order = 1,
                contentItems = emptyList()
            )
        )
        
        whenever(mockRepository.searchContent(searchQuery)).thenReturn(mockResults)
        
        val result = useCase(searchQuery)
        
        assertEquals(1, result.size)
        assertEquals("Empty Query Section", result[0].name)
    }
    
    @Test
    fun `invoke should handle long search query`() = runTest {
        val searchQuery = "a".repeat(1000)
        val mockResults = listOf(
            Section(
                id = "long_query_section",
                name = "Long Query Section",
                type = SectionType.SQUARE,
                contentType = ContentType.PODCAST,
                order = 1,
                contentItems = emptyList()
            )
        )
        
        whenever(mockRepository.searchContent(searchQuery)).thenReturn(mockResults)
        
        val result = useCase(searchQuery)
        
        assertEquals(1, result.size)
        assertEquals("Long Query Section", result[0].name)
    }
}
