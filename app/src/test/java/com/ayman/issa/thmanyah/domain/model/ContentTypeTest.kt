package com.ayman.issa.thmanyah.domain.model

import org.junit.Assert.*
import org.junit.Test

class ContentTypeTest {
    
    @Test
    fun `fromString should return PODCAST for podcast`() {
        assertEquals(ContentType.PODCAST, ContentType.fromString("podcast"))
        assertEquals(ContentType.PODCAST, ContentType.fromString("PODCAST"))
        assertEquals(ContentType.PODCAST, ContentType.fromString("Podcast"))
    }
    
    @Test
    fun `fromString should return EPISODE for episode`() {
        assertEquals(ContentType.EPISODE, ContentType.fromString("episode"))
        assertEquals(ContentType.EPISODE, ContentType.fromString("EPISODE"))
        assertEquals(ContentType.EPISODE, ContentType.fromString("Episode"))
    }
    
    @Test
    fun `fromString should return AUDIO_BOOK for audio_book`() {
        assertEquals(ContentType.AUDIO_BOOK, ContentType.fromString("audio_book"))
        assertEquals(ContentType.AUDIO_BOOK, ContentType.fromString("AUDIO_BOOK"))
        assertEquals(ContentType.AUDIO_BOOK, ContentType.fromString("Audio_Book"))
    }
    
    @Test
    fun `fromString should return AUDIO_ARTICLE for audio_article`() {
        assertEquals(ContentType.AUDIO_ARTICLE, ContentType.fromString("audio_article"))
        assertEquals(ContentType.AUDIO_ARTICLE, ContentType.fromString("AUDIO_ARTICLE"))
        assertEquals(ContentType.AUDIO_ARTICLE, ContentType.fromString("Audio_Article"))
    }
    
    @Test
    fun `fromString should return UNKNOWN for unknown values`() {
        assertEquals(ContentType.UNKNOWN, ContentType.fromString("unknown"))
        assertEquals(ContentType.UNKNOWN, ContentType.fromString("random"))
        assertEquals(ContentType.UNKNOWN, ContentType.fromString(""))
        assertEquals(ContentType.UNKNOWN, ContentType.fromString(null))
    }
    
    @Test
    fun `enum values should have correct string values`() {
        assertEquals("podcast", ContentType.PODCAST.value)
        assertEquals("episode", ContentType.EPISODE.value)
        assertEquals("audio_book", ContentType.AUDIO_BOOK.value)
        assertEquals("audio_article", ContentType.AUDIO_ARTICLE.value)
        assertEquals("unknown", ContentType.UNKNOWN.value)
    }
}
