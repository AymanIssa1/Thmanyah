package com.ayman.issa.thmanyah.domain.model

data class Section(
    val id: String,
    val name: String,
    val type: SectionType,
    val contentType: ContentType,
    val order: Int,
    val contentItems: List<ContentItem> = emptyList()
)
