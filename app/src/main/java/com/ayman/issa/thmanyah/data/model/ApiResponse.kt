package com.ayman.issa.thmanyah.data.model

import com.google.gson.annotations.SerializedName

data class ApiResponse(
    @SerializedName("sections")
    val sections: List<ApiSection> = emptyList()
)

data class ApiSection(
    @SerializedName("name")
    val name: String?,
    
    @SerializedName("type")
    val type: String?,
    
    @SerializedName("content_type")
    val contentType: String?,
    
    @SerializedName("order")
    val order: String?,
    
    @SerializedName("content")
    val content: List<ApiContentItem> = emptyList()
)

data class ApiContentItem(
    @SerializedName("podcast_id")
    val podcastId: String?,
    
    @SerializedName("episode_id")
    val episodeId: String?,
    
    @SerializedName("audiobook_id")
    val audiobookId: String?,
    
    @SerializedName("article_id")
    val articleId: String?,
    
    @SerializedName("name")
    val name: String?,
    
    @SerializedName("description")
    val description: String?,
    
    @SerializedName("avatar_url")
    val avatarUrl: String?,
    
    @SerializedName("audio_url")
    val audioUrl: String?,
    
    @SerializedName("author_name")
    val authorName: String?,
    
    @SerializedName("podcast_name")
    val podcastName: String?,
    
    @SerializedName("duration")
    val duration: String?,
    
    @SerializedName("release_date")
    val releaseDate: String?
)
