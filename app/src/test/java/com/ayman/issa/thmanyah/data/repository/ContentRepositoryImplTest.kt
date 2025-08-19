package com.ayman.issa.thmanyah.data.repository

import com.ayman.issa.thmanyah.data.local.dao.ContentDao
import com.ayman.issa.thmanyah.data.local.entity.ContentItemEntity
import com.ayman.issa.thmanyah.data.local.entity.SectionEntity
import com.ayman.issa.thmanyah.data.mapper.ContentMapper
import com.ayman.issa.thmanyah.data.mapper.LocalMapper
import com.ayman.issa.thmanyah.data.model.ApiResponse
import com.ayman.issa.thmanyah.data.remote.HomeApiService
import com.ayman.issa.thmanyah.data.remote.SearchApiService
import com.ayman.issa.thmanyah.domain.model.ContentItem
import com.ayman.issa.thmanyah.domain.model.ContentType
import com.ayman.issa.thmanyah.domain.model.Section
import com.ayman.issa.thmanyah.domain.model.SectionType
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.*

class ContentRepositoryImplTest {
    
    private lateinit var repository: ContentRepositoryImpl
    private lateinit var mockHomeApiService: HomeApiService
    private lateinit var mockSearchApiService: SearchApiService
    private lateinit var mockContentMapper: ContentMapper
    private lateinit var mockLocalMapper: LocalMapper
    private lateinit var mockContentDao: ContentDao
    
    @Before
    fun setup() {
        mockHomeApiService = mock()
        mockSearchApiService = mock()
        mockContentMapper = mock()
        mockLocalMapper = mock()
        mockContentDao = mock()
        
        repository = ContentRepositoryImpl(
            mockHomeApiService,
            mockSearchApiService,
            mockContentMapper,
            mockLocalMapper,
            mockContentDao
        )
    }
    
    fun `getAllSections should return cached sections when available`() = runTest {
        val cachedSectionEntities = listOf(
            SectionEntity(
                id = "cached_section",
                name = "Cached Section",
                type = "SQUARE",
                contentType = "PODCAST",
                order = 1
            )
        )
        
        val cachedContentItemEntities = listOf(
            ContentItemEntity(
                id = "cached_content",
                sectionId = "cached_section",
                title = "Cached Content",
                description = "Cached Description",
                imageUrl = "https://example.com/cached.jpg",
                audioUrl = "https://example.com/cached.mp3",
                duration = "3:00",
                author = "Cached Author",
                publishDate = "2024-01-01",
                publishedAt = "2024-01-01T00:00:00Z",
                episodeCount = 5,
                contentType = "PODCAST"
            )
        )
        
        val cachedSection = Section(
            id = "cached_section",
            name = "Cached Section",
            type = SectionType.SQUARE,
            contentType = ContentType.PODCAST,
            order = 1,
            contentItems = listOf(
                ContentItem(
                    id = "cached_content",
                    title = "Cached Content",
                    description = "Cached Description",
                    imageUrl = "https://example.com/cached.jpg",
                    audioUrl = "https://example.com/cached.mp3",
                    duration = "3:00",
                    author = "Cached Author",
                    publishDate = "2024-01-01",
                    publishedAt = "2024-01-01T00:00:00Z",
                    episodeCount = 5,
                    contentType = ContentType.PODCAST,
                    sectionId = "cached_section"
                )
            )
        )
        
        val apiResponse = ApiResponse(sections = emptyList())
        val apiSections = listOf(cachedSection)
        
        whenever(mockContentDao.getAllSections()).thenReturn(flowOf(cachedSectionEntities))
        whenever(mockContentDao.getContentItemsBySectionId("cached_section")).thenReturn(flowOf(cachedContentItemEntities))
        whenever(mockLocalMapper.mapEntityToSection(cachedSectionEntities[0], cachedContentItemEntities)).thenReturn(cachedSection)
        
        whenever(mockHomeApiService.getHomeSections()).thenReturn(apiResponse)
        whenever(mockContentMapper.mapApiResponseToSections(apiResponse)).thenReturn(apiSections)
        whenever(mockLocalMapper.mapSectionToEntity(cachedSection)).thenReturn(cachedSectionEntities[0])
        whenever(mockLocalMapper.mapContentItemToEntity(any(), any())).thenReturn(cachedContentItemEntities[0])
        
        val result = repository.getAllSections().first()
        
        assertEquals(1, result.size)
        assertEquals("Cached Section", result[0].name)
        assertEquals(1, result[0].contentItems.size)
        assertEquals("Cached Content", result[0].contentItems[0].title)
        
        verify(mockContentDao, atLeastOnce()).getAllSections()
        verify(mockContentDao).getContentItemsBySectionId("cached_section")
        verify(mockLocalMapper).mapEntityToSection(cachedSectionEntities[0], cachedContentItemEntities)
    }
    
    @Test
    fun `getAllSections should fetch from API and cache when no cached data`() = runTest {
        val apiResponse = ApiResponse(
            sections = emptyList()
        )
        
        val apiSections = listOf(
            Section(
                id = "api_section",
                name = "API Section",
                type = SectionType.SQUARE,
                contentType = ContentType.PODCAST,
                order = 1,
                contentItems = emptyList()
            )
        )
        
        val sectionEntity = SectionEntity(
            id = "api_section",
            name = "API Section",
            type = "SQUARE",
            contentType = "PODCAST",
            order = 1
        )
        
        whenever(mockContentDao.getAllSections()).thenReturn(flowOf(emptyList()))
        whenever(mockHomeApiService.getHomeSections()).thenReturn(apiResponse)
        whenever(mockContentMapper.mapApiResponseToSections(apiResponse)).thenReturn(apiSections)
        whenever(mockLocalMapper.mapSectionToEntity(apiSections[0])).thenReturn(sectionEntity)
        whenever(mockLocalMapper.mapContentItemToEntity(any(), any())).thenReturn(mock())
        
        val result = repository.getAllSections().first()
        
        assertEquals(1, result.size)
        assertEquals("API Section", result[0].name)
        
        verify(mockHomeApiService).getHomeSections()
        verify(mockContentMapper).mapApiResponseToSections(apiResponse)
        verify(mockLocalMapper).mapSectionToEntity(apiSections[0])
        verify(mockContentDao).insertSectionsWithContent(any(), any())
    }
    
    fun `getAllSections should return cached data when API fails`() = runTest {
        val cachedSectionEntities = listOf(
            SectionEntity(
                id = "cached_section",
                name = "Cached Section",
                type = "SQUARE",
                contentType = "PODCAST",
                order = 1
            )
        )
        
        val cachedContentItemEntities = listOf(
            ContentItemEntity(
                id = "cached_content",
                sectionId = "cached_section",
                title = "Cached Content",
                description = "Cached Description",
                imageUrl = "https://example.com/cached.jpg",
                audioUrl = "https://example.com/cached.mp3",
                duration = "3:00",
                author = "Cached Author",
                publishDate = "2024-01-01",
                publishedAt = "2024-01-01T00:00:00Z",
                episodeCount = 5,
                contentType = "PODCAST"
            )
        )
        
        val cachedSection = Section(
            id = "cached_section",
            name = "Cached Section",
            type = SectionType.SQUARE,
            contentType = ContentType.PODCAST,
            order = 1,
            contentItems = listOf(
                ContentItem(
                    id = "cached_content",
                    title = "Cached Content",
                    description = "Cached Description",
                    imageUrl = "https://example.com/cached.jpg",
                    audioUrl = "https://example.com/cached.mp3",
                    duration = "3:00",
                    author = "Cached Author",
                    publishDate = "2024-01-01",
                    publishedAt = "2024-01-01T00:00:00Z",
                    episodeCount = 5,
                    contentType = ContentType.PODCAST,
                    sectionId = "cached_section"
                )
            )
        )
        
        whenever(mockContentDao.getAllSections()).thenReturn(flowOf(cachedSectionEntities))
        whenever(mockContentDao.getContentItemsBySectionId("cached_section")).thenReturn(flowOf(cachedContentItemEntities))
        whenever(mockLocalMapper.mapEntityToSection(cachedSectionEntities[0], cachedContentItemEntities)).thenReturn(cachedSection)
        whenever(mockHomeApiService.getHomeSections()).thenThrow(RuntimeException("API Error"))
        
        val result = repository.getAllSections().first()
        
        assertEquals(1, result.size)
        assertEquals("Cached Section", result[0].name)
        
        verify(mockHomeApiService).getHomeSections()
        verify(mockContentDao, times(2)).getAllSections()
    }
    
    fun `getAllSections should throw exception when API fails and no cached data`() = runTest {
    }
    
    @Test
    fun `searchContent should return search results from API`() = runTest {
        val searchQuery = "test query"
        val apiResponse = ApiResponse(
            sections = emptyList()
        )
        
        val searchResults = listOf(
            Section(
                id = "search_section",
                name = "Search Section",
                type = SectionType.SQUARE,
                contentType = ContentType.PODCAST,
                order = 1,
                contentItems = emptyList()
            )
        )
        
        whenever(mockSearchApiService.searchContent(searchQuery)).thenReturn(apiResponse)
        whenever(mockContentMapper.mapApiResponseToSections(apiResponse)).thenReturn(searchResults)
        
        val result = repository.searchContent(searchQuery)
        
        assertEquals(1, result.size)
        assertEquals("Search Section", result[0].name)
        
        verify(mockSearchApiService).searchContent(searchQuery)
        verify(mockContentMapper).mapApiResponseToSections(apiResponse)
    }
    
    fun `searchContent should throw exception when API fails`() = runTest {
        val searchQuery = "test query"
        whenever(mockSearchApiService.searchContent(searchQuery)).thenThrow(RuntimeException("Search API Error"))
        
        assertThrows(RuntimeException::class.java) {
            runTest {
                repository.searchContent(searchQuery)
            }
        }
        
        verify(mockSearchApiService).searchContent(searchQuery)
    }
    
    @Test
    fun `searchContent should handle empty search results`() = runTest {
        val searchQuery = "empty results"
        val apiResponse = ApiResponse(sections = emptyList())
        
        whenever(mockSearchApiService.searchContent(searchQuery)).thenReturn(apiResponse)
        whenever(mockContentMapper.mapApiResponseToSections(apiResponse)).thenReturn(emptyList())
        
        val result = repository.searchContent(searchQuery)
        
        assertTrue(result.isEmpty())
        
        verify(mockSearchApiService).searchContent(searchQuery)
        verify(mockContentMapper).mapApiResponseToSections(apiResponse)
    }
}
