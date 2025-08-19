package com.ayman.issa.thmanyah.data.mapper

import com.ayman.issa.thmanyah.data.model.*
import com.ayman.issa.thmanyah.domain.model.Section
import com.ayman.issa.thmanyah.domain.model.ContentItem
import com.ayman.issa.thmanyah.domain.model.ContentType
import com.ayman.issa.thmanyah.domain.model.SectionType

class ContentMapper {
    
    fun mapApiResponseToSections(apiResponse: ApiResponse): List<Section> {
        return apiResponse.sections.mapIndexedNotNull { idx, apiSection ->
            mapApiSectionToSection(apiSection, idx)
        }
    }
    
    private fun mapApiSectionToSection(apiSection: ApiSection, index: Int): Section? {
        val name = apiSection.name ?: return null
        val typeString = apiSection.type ?: "unknown"
        val type = SectionType.fromString(typeString)
        val contentType = ContentType.fromString(apiSection.contentType)
        val order = parseOrderToInt(apiSection.order) ?: index
        val sectionId = "section_${index}_${typeString}_${contentType.value}"
        
        val items = apiSection.content.mapNotNull { content ->
            mapApiContentItemToContentItem(content, contentType, sectionId)
        }
        
        return Section(
            id = sectionId,
            name = name,
            type = type,
            contentType = contentType,
            order = order,
            contentItems = items
        )
    }
    
    private fun mapApiContentItemToContentItem(apiContent: ApiContentItem, sectionContentType: ContentType, sectionId: String): ContentItem? {
        val contentId = when (sectionContentType) {
            ContentType.PODCAST -> apiContent.podcastId
            ContentType.EPISODE -> apiContent.episodeId
            ContentType.AUDIO_BOOK -> apiContent.audiobookId
            ContentType.AUDIO_ARTICLE -> apiContent.articleId
            ContentType.UNKNOWN -> apiContent.podcastId
                ?: apiContent.episodeId
                ?: apiContent.audiobookId
                ?: apiContent.articleId
        }
        
        if (contentId.isNullOrBlank()) return null
        
        return ContentItem(
            id = contentId,
            title = apiContent.name ?: "Untitled",
            description = apiContent.description,
            imageUrl = apiContent.avatarUrl,
            audioUrl = apiContent.audioUrl,
            author = apiContent.authorName ?: apiContent.podcastName,
            duration = apiContent.duration?.let { durationStr -> 
                parseDurationToSeconds(durationStr)?.let { seconds -> formatDuration(seconds) }
            },
            publishDate = apiContent.releaseDate,
            publishedAt = apiContent.releaseDate?.let { formatTimeAgo(it) },
            episodeCount = null,
            contentType = sectionContentType,
            sectionId = sectionId
        )
    }
    
    private fun parseDurationToSeconds(duration: String?): Int? {
        return try {
            duration?.trim()?.toInt()
        } catch (e: Exception) {
            null
        }
    }
    
    private fun parseOrderToInt(order: String?): Int? {
        return try {
            order?.trim()?.toInt()
        } catch (e: Exception) {
            null
        }
    }
    
    private fun formatDuration(seconds: Int): String = when {
        seconds < 60 -> "${seconds}s"
        seconds < 3600 -> "${seconds / 60}m ${seconds % 60}s"
        else -> "${seconds / 3600}h ${(seconds % 3600) / 60}m"
    }
    
    private fun formatTimeAgo(dateString: String): String {
        return try {
            when {
                dateString.contains("week") -> "a week ago"
                dateString.contains("month") -> "a month ago"
                dateString.contains("year") -> "a year ago"
                else -> "recently"
            }
        } catch (e: Exception) {
            "recently"
        }
    }
}
