package com.ayman.issa.thmanyah.data.mapper

import com.ayman.issa.thmanyah.data.local.entity.ContentItemEntity
import com.ayman.issa.thmanyah.data.local.entity.SectionEntity
import com.ayman.issa.thmanyah.domain.model.ContentItem
import com.ayman.issa.thmanyah.domain.model.ContentType
import com.ayman.issa.thmanyah.domain.model.Section
import com.ayman.issa.thmanyah.domain.model.SectionType

class LocalMapper {
    
    fun mapSectionToEntity(section: Section): SectionEntity {
        return SectionEntity(
            id = section.id,
            name = section.name,
            type = section.type.name,
            contentType = section.contentType.name,
            order = section.order
        )
    }
    
    fun mapContentItemToEntity(contentItem: ContentItem, sectionId: String): ContentItemEntity {
        return ContentItemEntity(
            id = contentItem.id,
            sectionId = sectionId,
            title = contentItem.title,
            description = contentItem.description,
            imageUrl = contentItem.imageUrl,
            audioUrl = contentItem.audioUrl,
            duration = contentItem.duration,
            author = contentItem.author,
            publishDate = contentItem.publishDate,
            publishedAt = contentItem.publishedAt,
            episodeCount = contentItem.episodeCount,
            contentType = contentItem.contentType.name
        )
    }
    
    fun mapEntityToSection(sectionEntity: SectionEntity, contentItems: List<ContentItemEntity>): Section {
        return Section(
            id = sectionEntity.id,
            name = sectionEntity.name,
            type = SectionType.valueOf(sectionEntity.type),
            contentType = ContentType.valueOf(sectionEntity.contentType),
            order = sectionEntity.order,
            contentItems = contentItems.map { mapEntityToContentItem(it) }
        )
    }
    
    fun mapEntityToContentItem(contentItemEntity: ContentItemEntity): ContentItem {
        return ContentItem(
            id = contentItemEntity.id,
            title = contentItemEntity.title,
            description = contentItemEntity.description,
            imageUrl = contentItemEntity.imageUrl,
            audioUrl = contentItemEntity.audioUrl,
            duration = contentItemEntity.duration,
            author = contentItemEntity.author,
            publishDate = contentItemEntity.publishDate,
            publishedAt = contentItemEntity.publishedAt,
            episodeCount = contentItemEntity.episodeCount,
            contentType = ContentType.valueOf(contentItemEntity.contentType),
            sectionId = contentItemEntity.sectionId
        )
    }
}
