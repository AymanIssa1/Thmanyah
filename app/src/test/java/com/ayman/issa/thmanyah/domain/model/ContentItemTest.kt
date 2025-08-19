package com.ayman.issa.thmanyah.domain.model

import org.junit.Assert.*
import org.junit.Test

class ContentItemTest {
    
    @Test
    fun `ContentItem should be created with correct values`() {
        val contentItem = ContentItem(
            id = "test_id",
            title = "Test Title",
            description = "Test Description",
            imageUrl = "https://example.com/image.jpg",
            audioUrl = "https://example.com/audio.mp3",
            duration = "5:30",
            author = "Test Author",
            publishDate = "2024-01-01",
            publishedAt = "2024-01-01T00:00:00Z",
            episodeCount = 10,
            contentType = ContentType.PODCAST,
            sectionId = "section_1"
        )
        
        assertEquals("test_id", contentItem.id)
        assertEquals("Test Title", contentItem.title)
        assertEquals("Test Description", contentItem.description)
        assertEquals("https://example.com/image.jpg", contentItem.imageUrl)
        assertEquals("https://example.com/audio.mp3", contentItem.audioUrl)
        assertEquals("5:30", contentItem.duration)
        assertEquals("Test Author", contentItem.author)
        assertEquals("2024-01-01", contentItem.publishDate)
        assertEquals("2024-01-01T00:00:00Z", contentItem.publishedAt)
        assertEquals(10, contentItem.episodeCount)
        assertEquals(ContentType.PODCAST, contentItem.contentType)
        assertEquals("section_1", contentItem.sectionId)
    }
    
    @Test
    fun `ContentItem should handle null optional fields`() {
        val contentItem = ContentItem(
            id = "test_id",
            title = "Test Title",
            description = null,
            imageUrl = null,
            audioUrl = null,
            duration = null,
            author = null,
            publishDate = null,
            publishedAt = null,
            episodeCount = null,
            contentType = ContentType.EPISODE,
            sectionId = "section_2"
        )
        
        assertEquals("test_id", contentItem.id)
        assertEquals("Test Title", contentItem.title)
        assertNull(contentItem.description)
        assertNull(contentItem.imageUrl)
        assertNull(contentItem.audioUrl)
        assertNull(contentItem.duration)
        assertNull(contentItem.author)
        assertNull(contentItem.publishDate)
        assertNull(contentItem.publishedAt)
        assertNull(contentItem.episodeCount)
        assertEquals(ContentType.EPISODE, contentItem.contentType)
        assertEquals("section_2", contentItem.sectionId)
    }
    
    @Test
    fun `ContentItem should support copy operations`() {
        val original = ContentItem(
            id = "original_id",
            title = "Original Title",
            description = "Original Description",
            imageUrl = "https://example.com/original.jpg",
            audioUrl = "https://example.com/original.mp3",
            duration = "3:00",
            author = "Original Author",
            publishDate = "2024-01-01",
            publishedAt = "2024-01-01T00:00:00Z",
            episodeCount = 5,
            contentType = ContentType.AUDIO_BOOK,
            sectionId = "original_section"
        )
        
        val copied = original.copy(
            title = "Updated Title",
            author = "Updated Author"
        )
        
        assertEquals("original_id", copied.id)
        assertEquals("Updated Title", copied.title)
        assertEquals("Original Description", copied.description)
        assertEquals("https://example.com/original.jpg", copied.imageUrl)
        assertEquals("https://example.com/original.mp3", copied.audioUrl)
        assertEquals("3:00", copied.duration)
        assertEquals("Updated Author", copied.author)
        assertEquals("2024-01-01", copied.publishDate)
        assertEquals("2024-01-01T00:00:00Z", copied.publishedAt)
        assertEquals(5, copied.episodeCount)
        assertEquals(ContentType.AUDIO_BOOK, copied.contentType)
        assertEquals("original_section", copied.sectionId)
    }
    
    @Test
    fun `ContentItem should have correct equality`() {
        val item1 = ContentItem(
            id = "same_id",
            title = "Same Title",
            description = "Same Description",
            imageUrl = "https://example.com/same.jpg",
            audioUrl = "https://example.com/same.mp3",
            duration = "4:00",
            author = "Same Author",
            publishDate = "2024-01-01",
            publishedAt = "2024-01-01T00:00:00Z",
            episodeCount = 8,
            contentType = ContentType.AUDIO_ARTICLE,
            sectionId = "same_section"
        )
        
        val item2 = ContentItem(
            id = "same_id",
            title = "Same Title",
            description = "Same Description",
            imageUrl = "https://example.com/same.jpg",
            audioUrl = "https://example.com/same.mp3",
            duration = "4:00",
            author = "Same Author",
            publishDate = "2024-01-01",
            publishedAt = "2024-01-01T00:00:00Z",
            episodeCount = 8,
            contentType = ContentType.AUDIO_ARTICLE,
            sectionId = "same_section"
        )
        
        assertEquals(item1, item2)
        assertEquals(item1.hashCode(), item2.hashCode())
    }
    
    @Test
    fun `ContentItem should have different equality for different values`() {
        val item1 = ContentItem(
            id = "id_1",
            title = "Title 1",
            description = "Description 1",
            imageUrl = "https://example.com/1.jpg",
            audioUrl = "https://example.com/1.mp3",
            duration = "1:00",
            author = "Author 1",
            publishDate = "2024-01-01",
            publishedAt = "2024-01-01T00:00:00Z",
            episodeCount = 1,
            contentType = ContentType.PODCAST,
            sectionId = "section_1"
        )
        
        val item2 = ContentItem(
            id = "id_2",
            title = "Title 2",
            description = "Description 2",
            imageUrl = "https://example.com/2.jpg",
            audioUrl = "https://example.com/2.mp3",
            duration = "2:00",
            author = "Author 2",
            publishDate = "2024-01-02",
            publishedAt = "2024-01-02T00:00:00Z",
            episodeCount = 2,
            contentType = ContentType.EPISODE,
            sectionId = "section_2"
        )
        
        assertNotEquals(item1, item2)
        assertNotEquals(item1.hashCode(), item2.hashCode())
    }
}
