package com.ayman.issa.thmanyah.domain.model

data class ContentItem(
    val id: String,
    val title: String,
    val description: String?,
    val imageUrl: String?,
    val audioUrl: String?,
    val duration: String?,
    val author: String?,
    val publishDate: String?,
    val publishedAt: String?,
    val episodeCount: Int?,
    val contentType: ContentType,
    val sectionId: String
)
