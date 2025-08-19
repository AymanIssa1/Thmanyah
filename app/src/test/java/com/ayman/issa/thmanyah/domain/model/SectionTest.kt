package com.ayman.issa.thmanyah.domain.model

import org.junit.Assert.*
import org.junit.Test

class SectionTest {
    
    @Test
    fun `Section should be created with correct values`() {
        val contentItem = ContentItem(
            id = "content_1",
            title = "Content Title",
            description = "Content Description",
            imageUrl = "https://example.com/content.jpg",
            audioUrl = "https://example.com/content.mp3",
            duration = "3:30",
            author = "Content Author",
            publishDate = "2024-01-01",
            publishedAt = "2024-01-01T00:00:00Z",
            episodeCount = 5,
            contentType = ContentType.PODCAST,
            sectionId = "section_1"
        )
        
        val section = Section(
            id = "section_1",
            name = "Test Section",
            type = SectionType.SQUARE,
            contentType = ContentType.PODCAST,
            order = 1,
            contentItems = listOf(contentItem)
        )
        
        assertEquals("section_1", section.id)
        assertEquals("Test Section", section.name)
        assertEquals(SectionType.SQUARE, section.type)
        assertEquals(ContentType.PODCAST, section.contentType)
        assertEquals(1, section.order)
        assertEquals(1, section.contentItems.size)
        assertEquals("content_1", section.contentItems[0].id)
        assertEquals("Content Title", section.contentItems[0].title)
    }
    
    @Test
    fun `Section should be created with empty content items by default`() {
        val section = Section(
            id = "empty_section",
            name = "Empty Section",
            type = SectionType.TWO_LINES_GRID,
            contentType = ContentType.EPISODE,
            order = 2
        )
        
        assertEquals("empty_section", section.id)
        assertEquals("Empty Section", section.name)
        assertEquals(SectionType.TWO_LINES_GRID, section.type)
        assertEquals(ContentType.EPISODE, section.contentType)
        assertEquals(2, section.order)
        assertTrue(section.contentItems.isEmpty())
    }
    
    @Test
    fun `Section should support copy operations`() {
        val original = Section(
            id = "original_section",
            name = "Original Section",
            type = SectionType.QUEUE,
            contentType = ContentType.AUDIO_BOOK,
            order = 3,
            contentItems = emptyList()
        )
        
        val copied = original.copy(
            name = "Updated Section",
            order = 4
        )
        
        assertEquals("original_section", copied.id)
        assertEquals("Updated Section", copied.name)
        assertEquals(SectionType.QUEUE, copied.type)
        assertEquals(ContentType.AUDIO_BOOK, copied.contentType)
        assertEquals(4, copied.order)
        assertTrue(copied.contentItems.isEmpty())
    }
    
    @Test
    fun `Section should have correct equality`() {
        val contentItem1 = ContentItem(
            id = "content_1",
            title = "Content 1",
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
        
        val contentItem2 = ContentItem(
            id = "content_2",
            title = "Content 2",
            description = "Description 2",
            imageUrl = "https://example.com/2.jpg",
            audioUrl = "https://example.com/2.mp3",
            duration = "2:00",
            author = "Author 2",
            publishDate = "2024-01-02",
            publishedAt = "2024-01-02T00:00:00Z",
            episodeCount = 2,
            contentType = ContentType.EPISODE,
            sectionId = "section_1"
        )
        
        val section1 = Section(
            id = "same_section",
            name = "Same Section",
            type = SectionType.SQUARE,
            contentType = ContentType.PODCAST,
            order = 1,
            contentItems = listOf(contentItem1, contentItem2)
        )
        
        val section2 = Section(
            id = "same_section",
            name = "Same Section",
            type = SectionType.SQUARE,
            contentType = ContentType.PODCAST,
            order = 1,
            contentItems = listOf(contentItem1, contentItem2)
        )
        
        assertEquals(section1, section2)
        assertEquals(section1.hashCode(), section2.hashCode())
    }
    
    @Test
    fun `Section should have different equality for different values`() {
        val section1 = Section(
            id = "section_1",
            name = "Section 1",
            type = SectionType.SQUARE,
            contentType = ContentType.PODCAST,
            order = 1,
            contentItems = emptyList()
        )
        
        val section2 = Section(
            id = "section_2",
            name = "Section 2",
            type = SectionType.TWO_LINES_GRID,
            contentType = ContentType.EPISODE,
            order = 2,
            contentItems = emptyList()
        )
        
        assertNotEquals(section1, section2)
        assertNotEquals(section1.hashCode(), section2.hashCode())
    }
    
    @Test
    fun `Section should handle different section types`() {
        val squareSection = Section(
            id = "square_section",
            name = "Square Section",
            type = SectionType.SQUARE,
            contentType = ContentType.PODCAST,
            order = 1
        )
        
        val queueSection = Section(
            id = "queue_section",
            name = "Queue Section",
            type = SectionType.QUEUE,
            contentType = ContentType.EPISODE,
            order = 2
        )
        
        val twoLinesSection = Section(
            id = "two_lines_section",
            name = "Two Lines Section",
            type = SectionType.TWO_LINES_GRID,
            contentType = ContentType.AUDIO_BOOK,
            order = 3
        )
        
        assertEquals(SectionType.SQUARE, squareSection.type)
        assertEquals(SectionType.QUEUE, queueSection.type)
        assertEquals(SectionType.TWO_LINES_GRID, twoLinesSection.type)
    }
}
