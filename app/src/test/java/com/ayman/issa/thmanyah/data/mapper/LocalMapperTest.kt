package com.ayman.issa.thmanyah.data.mapper

import com.ayman.issa.thmanyah.data.local.entity.ContentItemEntity
import com.ayman.issa.thmanyah.data.local.entity.SectionEntity
import com.ayman.issa.thmanyah.domain.model.ContentItem
import com.ayman.issa.thmanyah.domain.model.ContentType
import com.ayman.issa.thmanyah.domain.model.Section
import com.ayman.issa.thmanyah.domain.model.SectionType
import org.junit.Assert.*
import org.junit.Test

class LocalMapperTest {
    
    private val mapper = LocalMapper()
    
    @Test
    fun `mapSectionToEntity should map section to entity correctly`() {
        val section = Section(
            id = "test_section",
            name = "Test Section",
            type = SectionType.SQUARE,
            contentType = ContentType.PODCAST,
            order = 1,
            contentItems = emptyList()
        )
        
        val result = mapper.mapSectionToEntity(section)
        
        assertEquals("test_section", result.id)
        assertEquals("Test Section", result.name)
        assertEquals("SQUARE", result.type)
        assertEquals("PODCAST", result.contentType)
        assertEquals(1, result.order)
    }
    
    @Test
    fun `mapContentItemToEntity should map content item to entity correctly`() {
        val contentItem = ContentItem(
            id = "test_content",
            title = "Test Content",
            description = "Test Description",
            imageUrl = "https://example.com/image.jpg",
            audioUrl = "https://example.com/audio.mp3",
            duration = "5:30",
            author = "Test Author",
            publishDate = "2024-01-01",
            publishedAt = "2024-01-01T00:00:00Z",
            episodeCount = 10,
            contentType = ContentType.EPISODE,
            sectionId = "test_section"
        )
        
        val result = mapper.mapContentItemToEntity(contentItem, "test_section")
        
        assertEquals("test_content", result.id)
        assertEquals("test_section", result.sectionId)
        assertEquals("Test Content", result.title)
        assertEquals("Test Description", result.description)
        assertEquals("https://example.com/image.jpg", result.imageUrl)
        assertEquals("https://example.com/audio.mp3", result.audioUrl)
        assertEquals("5:30", result.duration)
        assertEquals("Test Author", result.author)
        assertEquals("2024-01-01", result.publishDate)
        assertEquals("2024-01-01T00:00:00Z", result.publishedAt)
        assertEquals(10, result.episodeCount)
        assertEquals("EPISODE", result.contentType)
    }
    
    @Test
    fun `mapContentItemToEntity should handle null optional fields`() {
        val contentItem = ContentItem(
            id = "test_content",
            title = "Test Content",
            description = null,
            imageUrl = null,
            audioUrl = null,
            duration = null,
            author = null,
            publishDate = null,
            publishedAt = null,
            episodeCount = null,
            contentType = ContentType.AUDIO_BOOK,
            sectionId = "test_section"
        )
        
        val result = mapper.mapContentItemToEntity(contentItem, "test_section")
        
        assertEquals("test_content", result.id)
        assertEquals("test_section", result.sectionId)
        assertEquals("Test Content", result.title)
        assertNull(result.description)
        assertNull(result.imageUrl)
        assertNull(result.audioUrl)
        assertNull(result.duration)
        assertNull(result.author)
        assertNull(result.publishDate)
        assertNull(result.publishedAt)
        assertNull(result.episodeCount)
        assertEquals("AUDIO_BOOK", result.contentType)
    }
    
    @Test
    fun `mapEntityToSection should map entity to section correctly`() {
        val sectionEntity = SectionEntity(
            id = "test_section",
            name = "Test Section",
            type = "SQUARE",
            contentType = "PODCAST",
            order = 1
        )
        
        val contentItemEntities = listOf(
            ContentItemEntity(
                id = "test_content",
                sectionId = "test_section",
                title = "Test Content",
                description = "Test Description",
                imageUrl = "https://example.com/image.jpg",
                audioUrl = "https://example.com/audio.mp3",
                duration = "5:30",
                author = "Test Author",
                publishDate = "2024-01-01",
                publishedAt = "2024-01-01T00:00:00Z",
                episodeCount = 10,
                contentType = "EPISODE"
            )
        )
        
        val result = mapper.mapEntityToSection(sectionEntity, contentItemEntities)
        
        assertEquals("test_section", result.id)
        assertEquals("Test Section", result.name)
        assertEquals(SectionType.SQUARE, result.type)
        assertEquals(ContentType.PODCAST, result.contentType)
        assertEquals(1, result.order)
        assertEquals(1, result.contentItems.size)
        assertEquals("test_content", result.contentItems[0].id)
        assertEquals("Test Content", result.contentItems[0].title)
    }
    
    @Test
    fun `mapEntityToSection should handle empty content items`() {
        val sectionEntity = SectionEntity(
            id = "empty_section",
            name = "Empty Section",
            type = "QUEUE",
            contentType = "EPISODE",
            order = 2
        )
        
        val result = mapper.mapEntityToSection(sectionEntity, emptyList())
        
        assertEquals("empty_section", result.id)
        assertEquals("Empty Section", result.name)
        assertEquals(SectionType.QUEUE, result.type)
        assertEquals(ContentType.EPISODE, result.contentType)
        assertEquals(2, result.order)
        assertTrue(result.contentItems.isEmpty())
    }
    
    @Test
    fun `mapEntityToContentItem should map entity to content item correctly`() {
        val contentItemEntity = ContentItemEntity(
            id = "test_content",
            sectionId = "test_section",
            title = "Test Content",
            description = "Test Description",
            imageUrl = "https://example.com/image.jpg",
            audioUrl = "https://example.com/audio.mp3",
            duration = "5:30",
            author = "Test Author",
            publishDate = "2024-01-01",
            publishedAt = "2024-01-01T00:00:00Z",
            episodeCount = 10,
            contentType = "AUDIO_ARTICLE"
        )
        
        val result = mapper.mapEntityToContentItem(contentItemEntity)
        
        assertEquals("test_content", result.id)
        assertEquals("test_section", result.sectionId)
        assertEquals("Test Content", result.title)
        assertEquals("Test Description", result.description)
        assertEquals("https://example.com/image.jpg", result.imageUrl)
        assertEquals("https://example.com/audio.mp3", result.audioUrl)
        assertEquals("5:30", result.duration)
        assertEquals("Test Author", result.author)
        assertEquals("2024-01-01", result.publishDate)
        assertEquals("2024-01-01T00:00:00Z", result.publishedAt)
        assertEquals(10, result.episodeCount)
        assertEquals(ContentType.AUDIO_ARTICLE, result.contentType)
    }
    
    @Test
    fun `mapEntityToContentItem should handle null optional fields`() {
        val contentItemEntity = ContentItemEntity(
            id = "test_content",
            sectionId = "test_section",
            title = "Test Content",
            description = null,
            imageUrl = null,
            audioUrl = null,
            duration = null,
            author = null,
            publishDate = null,
            publishedAt = null,
            episodeCount = null,
            contentType = "PODCAST"
        )
        
        val result = mapper.mapEntityToContentItem(contentItemEntity)
        
        assertEquals("test_content", result.id)
        assertEquals("test_section", result.sectionId)
        assertEquals("Test Content", result.title)
        assertNull(result.description)
        assertNull(result.imageUrl)
        assertNull(result.audioUrl)
        assertNull(result.duration)
        assertNull(result.author)
        assertNull(result.publishDate)
        assertNull(result.publishedAt)
        assertNull(result.episodeCount)
        assertEquals(ContentType.PODCAST, result.contentType)
    }
    
    @Test
    fun `mapper should handle all content types correctly`() {
        val contentItem = ContentItem(
            id = "test_content",
            title = "Test Content",
            description = "Test Description",
            imageUrl = "https://example.com/image.jpg",
            audioUrl = "https://example.com/audio.mp3",
            duration = "5:30",
            author = "Test Author",
            publishDate = "2024-01-01",
            publishedAt = "2024-01-01T00:00:00Z",
            episodeCount = 10,
            contentType = ContentType.UNKNOWN,
            sectionId = "test_section"
        )
        
        val entity = mapper.mapContentItemToEntity(contentItem, "test_section")
        val mappedBack = mapper.mapEntityToContentItem(entity)
        
        assertEquals(contentItem.id, mappedBack.id)
        assertEquals(contentItem.title, mappedBack.title)
        assertEquals(contentItem.description, mappedBack.description)
        assertEquals(contentItem.imageUrl, mappedBack.imageUrl)
        assertEquals(contentItem.audioUrl, mappedBack.audioUrl)
        assertEquals(contentItem.duration, mappedBack.duration)
        assertEquals(contentItem.author, mappedBack.author)
        assertEquals(contentItem.publishDate, mappedBack.publishDate)
        assertEquals(contentItem.publishedAt, mappedBack.publishedAt)
        assertEquals(contentItem.episodeCount, mappedBack.episodeCount)
        assertEquals(contentItem.contentType, mappedBack.contentType)
        assertEquals(contentItem.sectionId, mappedBack.sectionId)
    }
    
    @Test
    fun `mapper should handle all section types correctly`() {
        val section = Section(
            id = "test_section",
            name = "Test Section",
            type = SectionType.BIG_SQUARE_UNDERSCORE,
            contentType = ContentType.AUDIO_BOOK,
            order = 3,
            contentItems = emptyList()
        )
        
        val entity = mapper.mapSectionToEntity(section)
        val mappedBack = mapper.mapEntityToSection(entity, emptyList())
        
        assertEquals(section.id, mappedBack.id)
        assertEquals(section.name, mappedBack.name)
        assertEquals(section.type, mappedBack.type)
        assertEquals(section.contentType, mappedBack.contentType)
        assertEquals(section.order, mappedBack.order)
        assertEquals(section.contentItems.size, mappedBack.contentItems.size)
    }
}
