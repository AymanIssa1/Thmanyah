package com.ayman.issa.thmanyah.data.model

import org.junit.Assert.*
import org.junit.Test

class ApiResponseTest {
    
    @Test
    fun `ApiResponse should be created with correct values`() {
        val apiContentItem = ApiContentItem(
            podcastId = "podcast_123",
            episodeId = null,
            audiobookId = null,
            articleId = null,
            name = "Test Content",
            description = "Test Description",
            avatarUrl = "https://example.com/avatar.jpg",
            audioUrl = "https://example.com/audio.mp3",
            authorName = "Test Author",
            podcastName = "Test Podcast",
            duration = "5:30",
            releaseDate = "2024-01-01"
        )
        
        val apiSection = ApiSection(
            name = "Test Section",
            type = "square",
            contentType = "podcast",
            order = "1",
            content = listOf(apiContentItem)
        )
        
        val apiResponse = ApiResponse(
            sections = listOf(apiSection)
        )
        
        assertEquals(1, apiResponse.sections.size)
        assertEquals("Test Section", apiResponse.sections[0].name)
        assertEquals("square", apiResponse.sections[0].type)
        assertEquals("podcast", apiResponse.sections[0].contentType)
        assertEquals("1", apiResponse.sections[0].order)
        assertEquals(1, apiResponse.sections[0].content.size)
        assertEquals("podcast_123", apiResponse.sections[0].content[0].podcastId)
        assertEquals("Test Content", apiResponse.sections[0].content[0].name)
    }
    
    @Test
    fun `ApiResponse should be created with empty sections by default`() {
        val apiResponse = ApiResponse()
        
        assertTrue(apiResponse.sections.isEmpty())
    }
    
    @Test
    fun `ApiResponse should support copy operations`() {
        val original = ApiResponse(
            sections = listOf(
                ApiSection(
                    name = "Original Section",
                    type = "square",
                    contentType = "podcast",
                    order = "1",
                    content = emptyList()
                )
            )
        )
        
        val copied = original.copy(
            sections = listOf(
                ApiSection(
                    name = "Updated Section",
                    type = "queue",
                    contentType = "episode",
                    order = "2",
                    content = emptyList()
                )
            )
        )
        
        assertEquals(1, copied.sections.size)
        assertEquals("Updated Section", copied.sections[0].name)
        assertEquals("queue", copied.sections[0].type)
        assertEquals("episode", copied.sections[0].contentType)
        assertEquals("2", copied.sections[0].order)
    }
    
    @Test
    fun `ApiSection should handle null optional fields`() {
        val apiSection = ApiSection(
            name = null,
            type = null,
            contentType = null,
            order = null,
            content = emptyList()
        )
        
        assertNull(apiSection.name)
        assertNull(apiSection.type)
        assertNull(apiSection.contentType)
        assertNull(apiSection.order)
        assertTrue(apiSection.content.isEmpty())
    }
    
    @Test
    fun `ApiContentItem should handle all content types`() {
        val podcastItem = ApiContentItem(
            podcastId = "podcast_123",
            episodeId = null,
            audiobookId = null,
            articleId = null,
            name = "Podcast Item",
            description = "Podcast Description",
            avatarUrl = "https://example.com/podcast.jpg",
            audioUrl = "https://example.com/podcast.mp3",
            authorName = "Podcast Author",
            podcastName = "Podcast Name",
            duration = "10:00",
            releaseDate = "2024-01-01"
        )
        
        val episodeItem = ApiContentItem(
            podcastId = null,
            episodeId = "episode_456",
            audiobookId = null,
            articleId = null,
            name = "Episode Item",
            description = "Episode Description",
            avatarUrl = "https://example.com/episode.jpg",
            audioUrl = "https://example.com/episode.mp3",
            authorName = "Episode Author",
            podcastName = "Episode Podcast",
            duration = "15:00",
            releaseDate = "2024-01-02"
        )
        
        val audiobookItem = ApiContentItem(
            podcastId = null,
            episodeId = null,
            audiobookId = "audiobook_789",
            articleId = null,
            name = "Audiobook Item",
            description = "Audiobook Description",
            avatarUrl = "https://example.com/audiobook.jpg",
            audioUrl = "https://example.com/audiobook.mp3",
            authorName = "Audiobook Author",
            podcastName = null,
            duration = "2:00:00",
            releaseDate = "2024-01-03"
        )
        
        val articleItem = ApiContentItem(
            podcastId = null,
            episodeId = null,
            audiobookId = null,
            articleId = "article_101",
            name = "Article Item",
            description = "Article Description",
            avatarUrl = "https://example.com/article.jpg",
            audioUrl = "https://example.com/article.mp3",
            authorName = "Article Author",
            podcastName = null,
            duration = "5:00",
            releaseDate = "2024-01-04"
        )
        
        assertEquals("podcast_123", podcastItem.podcastId)
        assertEquals("episode_456", episodeItem.episodeId)
        assertEquals("audiobook_789", audiobookItem.audiobookId)
        assertEquals("article_101", articleItem.articleId)
    }
    
    @Test
    fun `ApiContentItem should support copy operations`() {
        val original = ApiContentItem(
            podcastId = "original_podcast",
            episodeId = null,
            audiobookId = null,
            articleId = null,
            name = "Original Name",
            description = "Original Description",
            avatarUrl = "https://example.com/original.jpg",
            audioUrl = "https://example.com/original.mp3",
            authorName = "Original Author",
            podcastName = "Original Podcast",
            duration = "3:00",
            releaseDate = "2024-01-01"
        )
        
        val copied = original.copy(
            name = "Updated Name",
            authorName = "Updated Author"
        )
        
        assertEquals("original_podcast", copied.podcastId)
        assertEquals("Updated Name", copied.name)
        assertEquals("Original Description", copied.description)
        assertEquals("Updated Author", copied.authorName)
        assertEquals("Original Podcast", copied.podcastName)
    }
    
    @Test
    fun `ApiResponse should have correct equality`() {
        val section1 = ApiSection(
            name = "Same Section",
            type = "square",
            contentType = "podcast",
            order = "1",
            content = emptyList()
        )
        
        val section2 = ApiSection(
            name = "Same Section",
            type = "square",
            contentType = "podcast",
            order = "1",
            content = emptyList()
        )
        
        val response1 = ApiResponse(sections = listOf(section1))
        val response2 = ApiResponse(sections = listOf(section2))
        
        assertEquals(response1, response2)
        assertEquals(response1.hashCode(), response2.hashCode())
    }
    
    @Test
    fun `ApiResponse should have different equality for different values`() {
        val response1 = ApiResponse(
            sections = listOf(
                ApiSection(
                    name = "Section 1",
                    type = "square",
                    contentType = "podcast",
                    order = "1",
                    content = emptyList()
                )
            )
        )
        
        val response2 = ApiResponse(
            sections = listOf(
                ApiSection(
                    name = "Section 2",
                    type = "queue",
                    contentType = "episode",
                    order = "2",
                    content = emptyList()
                )
            )
        )
        
        assertNotEquals(response1, response2)
        assertNotEquals(response1.hashCode(), response2.hashCode())
    }
}
