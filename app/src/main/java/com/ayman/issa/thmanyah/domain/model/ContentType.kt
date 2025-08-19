package com.ayman.issa.thmanyah.domain.model

enum class ContentType(val value: String) {
    PODCAST("podcast"),
    EPISODE("episode"),
    AUDIO_BOOK("audio_book"),
    AUDIO_ARTICLE("audio_article"),
    UNKNOWN("unknown");
    
    companion object {
        fun fromString(value: String?): ContentType {
            return when (value?.lowercase()) {
                "podcast" -> PODCAST
                "episode" -> EPISODE
                "audio_book" -> AUDIO_BOOK
                "audio_article" -> AUDIO_ARTICLE
                else -> UNKNOWN
            }
        }
    }
}
