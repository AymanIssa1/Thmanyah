package com.ayman.issa.thmanyah.data.mapper

import com.ayman.issa.thmanyah.data.model.*
import com.ayman.issa.thmanyah.domain.model.ContentType
import com.ayman.issa.thmanyah.domain.model.SectionType
import org.junit.Assert.*
import org.junit.Test

class ContentMapperTest {
    
    private val mapper = ContentMapper()
    
    @Test
    fun `mapApiResponseToSections should map podcast section correctly`() {
        val apiResponse = ApiResponse(
            sections = listOf(
                ApiSection(
                    name = "Top Podcasts",
                    type = "square",
                    contentType = "podcast",
                    order = "1",
                    content = listOf(
                        ApiContentItem(
                            podcastId = "podcast_123",
                            episodeId = null,
                            audiobookId = null,
                            articleId = null,
                            name = "Test Podcast",
                            description = "A test podcast",
                            avatarUrl = "https://example.com/image.jpg",
                            audioUrl = null,
                            authorName = "Test Author",
                            podcastName = null,
                            duration = "300",
                            releaseDate = "2024-01-01"
                        )
                    )
                )
            )
        )
        
        val result = mapper.mapApiResponseToSections(apiResponse)
        
        assertEquals(1, result.size)
        assertEquals("Top Podcasts", result[0].name)
        assertEquals(SectionType.SQUARE, result[0].type)
        assertEquals(ContentType.PODCAST, result[0].contentType)
        assertEquals(1, result[0].order)
        assertEquals(1, result[0].contentItems.size)
        assertEquals("podcast_123", result[0].contentItems[0].id)
        assertEquals("Test Podcast", result[0].contentItems[0].title)
        assertEquals("A test podcast", result[0].contentItems[0].description)
        assertEquals("https://example.com/image.jpg", result[0].contentItems[0].imageUrl)
        assertEquals("Test Author", result[0].contentItems[0].author)
        assertEquals("5m 0s", result[0].contentItems[0].duration)
        assertEquals("2024-01-01", result[0].contentItems[0].publishDate)
        assertEquals(ContentType.PODCAST, result[0].contentItems[0].contentType)
    }
    
    @Test
    fun `mapApiResponseToSections should map episode section correctly`() {
        val apiResponse = ApiResponse(
            sections = listOf(
                ApiSection(
                    name = "Latest Episodes",
                    type = "2_lines_grid",
                    contentType = "episode",
                    order = "2",
                    content = listOf(
                        ApiContentItem(
                            podcastId = null,
                            episodeId = "episode_456",
                            audiobookId = null,
                            articleId = null,
                            name = "Test Episode",
                            description = "A test episode",
                            avatarUrl = "https://example.com/episode.jpg",
                            audioUrl = null,
                            authorName = "Test Host",
                            podcastName = null,
                            duration = "600",
                            releaseDate = "2024-01-02"
                        )
                    )
                )
            )
        )
        
        val result = mapper.mapApiResponseToSections(apiResponse)
        
        assertEquals(1, result.size)
        assertEquals("Latest Episodes", result[0].name)
        assertEquals(SectionType.TWO_LINES_GRID, result[0].type)
        assertEquals(ContentType.EPISODE, result[0].contentType)
        assertEquals(2, result[0].order)
        assertEquals(1, result[0].contentItems.size)
        assertEquals("episode_456", result[0].contentItems[0].id)
        assertEquals("Test Episode", result[0].contentItems[0].title)
        assertEquals("A test episode", result[0].contentItems[0].description)
        assertEquals("https://example.com/episode.jpg", result[0].contentItems[0].imageUrl)
        assertEquals("Test Host", result[0].contentItems[0].author)
        assertEquals("10m 0s", result[0].contentItems[0].duration)
        assertEquals("2024-01-02", result[0].contentItems[0].publishDate)
        assertEquals(ContentType.EPISODE, result[0].contentItems[0].contentType)
    }
    
    @Test
    fun `mapApiResponseToSections should handle missing optional fields`() {
        val apiResponse = ApiResponse(
            sections = listOf(
                ApiSection(
                    name = "Minimal Section",
                    type = "queue",
                    contentType = "podcast",
                    order = null,
                    content = listOf(
                        ApiContentItem(
                            podcastId = "podcast_789",
                            episodeId = null,
                            audiobookId = null,
                            articleId = null,
                            name = "Minimal Podcast",
                            description = null,
                            avatarUrl = null,
                            audioUrl = null,
                            authorName = null,
                            podcastName = null,
                            duration = null,
                            releaseDate = null
                        )
                    )
                )
            )
        )
        
        val result = mapper.mapApiResponseToSections(apiResponse)
        
        assertEquals(1, result.size)
        assertEquals("Minimal Section", result[0].name)
        assertEquals(SectionType.QUEUE, result[0].type)
        assertEquals(ContentType.PODCAST, result[0].contentType)
        assertEquals(0, result[0].order)
        assertEquals(1, result[0].contentItems.size)
        assertEquals("podcast_789", result[0].contentItems[0].id)
        assertEquals("Minimal Podcast", result[0].contentItems[0].title)
        assertNull(result[0].contentItems[0].description)
        assertNull(result[0].contentItems[0].imageUrl)
        assertNull(result[0].contentItems[0].author)
        assertNull(result[0].contentItems[0].duration)
        assertNull(result[0].contentItems[0].publishDate)
        assertEquals(ContentType.PODCAST, result[0].contentItems[0].contentType)
    }
    
    @Test
    fun `mapApiResponseToSections should handle unknown content type`() {
        val apiResponse = ApiResponse(
            sections = listOf(
                ApiSection(
                    name = "Unknown Type",
                    type = "unknown",
                    contentType = "unknown_type",
                    order = "1",
                    content = listOf(
                        ApiContentItem(
                            podcastId = "item_999",
                            episodeId = null,
                            audiobookId = null,
                            articleId = null,
                            name = "Unknown Item",
                            description = "Unknown content type",
                            avatarUrl = "https://example.com/unknown.jpg",
                            audioUrl = null,
                            authorName = "Unknown Author",
                            podcastName = null,
                            duration = "120",
                            releaseDate = "2024-01-03"
                        )
                    )
                )
            )
        )
        
        val result = mapper.mapApiResponseToSections(apiResponse)
        
        assertEquals(1, result.size)
        assertEquals("Unknown Type", result[0].name)
        assertEquals(SectionType.QUEUE, result[0].type)
        assertEquals(ContentType.UNKNOWN, result[0].contentType)
        assertEquals(1, result[0].order)
        assertEquals(1, result[0].contentItems.size)
        assertEquals("item_999", result[0].contentItems[0].id)
        assertEquals("Unknown Item", result[0].contentItems[0].title)
        assertEquals("Unknown content type", result[0].contentItems[0].description)
        assertEquals("https://example.com/unknown.jpg", result[0].contentItems[0].imageUrl)
        assertEquals("Unknown Author", result[0].contentItems[0].author)
        assertEquals("2m 0s", result[0].contentItems[0].duration)
        assertEquals("2024-01-03", result[0].contentItems[0].publishDate)
        assertEquals(ContentType.UNKNOWN, result[0].contentItems[0].contentType)
    }
}
