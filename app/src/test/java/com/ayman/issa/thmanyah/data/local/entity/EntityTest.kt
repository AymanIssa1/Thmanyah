package com.ayman.issa.thmanyah.data.local.entity

import org.junit.Assert.*
import org.junit.Test

class EntityTest {
    
    @Test
    fun `SectionEntity should be created with correct values`() {
        val sectionEntity = SectionEntity(
            id = "test_section",
            name = "Test Section",
            type = "SQUARE",
            contentType = "PODCAST",
            order = 1
        )
        
        assertEquals("test_section", sectionEntity.id)
        assertEquals("Test Section", sectionEntity.name)
        assertEquals("SQUARE", sectionEntity.type)
        assertEquals("PODCAST", sectionEntity.contentType)
        assertEquals(1, sectionEntity.order)
        assertTrue(sectionEntity.timestamp > 0)
    }
    
    @Test
    fun `SectionEntity should support copy operations`() {
        val original = SectionEntity(
            id = "original_section",
            name = "Original Section",
            type = "SQUARE",
            contentType = "PODCAST",
            order = 1
        )
        
        val copied = original.copy(
            name = "Updated Section",
            order = 2
        )
        
        assertEquals("original_section", copied.id)
        assertEquals("Updated Section", copied.name)
        assertEquals("SQUARE", copied.type)
        assertEquals("PODCAST", copied.contentType)
        assertEquals(2, copied.order)
        assertEquals(original.timestamp, copied.timestamp)
    }
    
    @Test
    fun `SectionEntity should have correct equality`() {
        val entity1 = SectionEntity(
            id = "same_section",
            name = "Same Section",
            type = "SQUARE",
            contentType = "PODCAST",
            order = 1
        )
        
        val entity2 = SectionEntity(
            id = "same_section",
            name = "Same Section",
            type = "SQUARE",
            contentType = "PODCAST",
            order = 1
        )
        
        assertEquals(entity1, entity2)
        assertEquals(entity1.hashCode(), entity2.hashCode())
    }
    
    @Test
    fun `ContentItemEntity should be created with correct values`() {
        val contentItemEntity = ContentItemEntity(
            id = "test_content",
            sectionId = "test_section",
            title = "Test Content",
            description = "Test Description",
            imageUrl = "https://example.com/test.jpg",
            audioUrl = "https://example.com/test.mp3",
            duration = "3:00",
            author = "Test Author",
            publishDate = "2024-01-01",
            publishedAt = "2024-01-01T00:00:00Z",
            episodeCount = 5,
            contentType = "PODCAST"
        )
        
        assertEquals("test_content", contentItemEntity.id)
        assertEquals("test_section", contentItemEntity.sectionId)
        assertEquals("Test Content", contentItemEntity.title)
        assertEquals("Test Description", contentItemEntity.description)
        assertEquals("https://example.com/test.jpg", contentItemEntity.imageUrl)
        assertEquals("https://example.com/test.mp3", contentItemEntity.audioUrl)
        assertEquals("3:00", contentItemEntity.duration)
        assertEquals("Test Author", contentItemEntity.author)
        assertEquals("2024-01-01", contentItemEntity.publishDate)
        assertEquals("2024-01-01T00:00:00Z", contentItemEntity.publishedAt)
        assertEquals(5, contentItemEntity.episodeCount)
        assertEquals("PODCAST", contentItemEntity.contentType)
        assertTrue(contentItemEntity.timestamp > 0)
    }
    
    @Test
    fun `ContentItemEntity should handle null optional fields`() {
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
        
        assertEquals("test_content", contentItemEntity.id)
        assertEquals("test_section", contentItemEntity.sectionId)
        assertEquals("Test Content", contentItemEntity.title)
        assertNull(contentItemEntity.description)
        assertNull(contentItemEntity.imageUrl)
        assertNull(contentItemEntity.audioUrl)
        assertNull(contentItemEntity.duration)
        assertNull(contentItemEntity.author)
        assertNull(contentItemEntity.publishDate)
        assertNull(contentItemEntity.publishedAt)
        assertNull(contentItemEntity.episodeCount)
        assertEquals("PODCAST", contentItemEntity.contentType)
    }
    
    @Test
    fun `ContentItemEntity should support copy operations`() {
        val original = ContentItemEntity(
            id = "original_content",
            sectionId = "original_section",
            title = "Original Title",
            description = "Original Description",
            imageUrl = "https://example.com/original.jpg",
            audioUrl = "https://example.com/original.mp3",
            duration = "3:00",
            author = "Original Author",
            publishDate = "2024-01-01",
            publishedAt = "2024-01-01T00:00:00Z",
            episodeCount = 5,
            contentType = "PODCAST"
        )
        
        val copied = original.copy(
            title = "Updated Title",
            author = "Updated Author"
        )
        
        assertEquals("original_content", copied.id)
        assertEquals("original_section", copied.sectionId)
        assertEquals("Updated Title", copied.title)
        assertEquals("Original Description", copied.description)
        assertEquals("Updated Author", copied.author)
        assertEquals(original.timestamp, copied.timestamp)
    }
    
    @Test
    fun `ContentItemEntity should have correct equality`() {
        val entity1 = ContentItemEntity(
            id = "same_content",
            sectionId = "same_section",
            title = "Same Content",
            description = "Same Description",
            imageUrl = "https://example.com/same.jpg",
            audioUrl = "https://example.com/same.mp3",
            duration = "3:00",
            author = "Same Author",
            publishDate = "2024-01-01",
            publishedAt = "2024-01-01T00:00:00Z",
            episodeCount = 5,
            contentType = "PODCAST"
        )
        
        val entity2 = ContentItemEntity(
            id = "same_content",
            sectionId = "same_section",
            title = "Same Content",
            description = "Same Description",
            imageUrl = "https://example.com/same.jpg",
            audioUrl = "https://example.com/same.mp3",
            duration = "3:00",
            author = "Same Author",
            publishDate = "2024-01-01",
            publishedAt = "2024-01-01T00:00:00Z",
            episodeCount = 5,
            contentType = "PODCAST"
        )
        
        assertEquals(entity1, entity2)
        assertEquals(entity1.hashCode(), entity2.hashCode())
    }
    
    @Test
    fun `entities should have different equality for different values`() {
        val entity1 = SectionEntity(
            id = "section_1",
            name = "Section 1",
            type = "SQUARE",
            contentType = "PODCAST",
            order = 1
        )
        
        val entity2 = SectionEntity(
            id = "section_2",
            name = "Section 2",
            type = "TWO_LINES_GRID",
            contentType = "EPISODE",
            order = 2
        )
        
        assertNotEquals(entity1, entity2)
        assertNotEquals(entity1.hashCode(), entity2.hashCode())
    }
}
