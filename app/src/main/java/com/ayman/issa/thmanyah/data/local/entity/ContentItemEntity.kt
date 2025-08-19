package com.ayman.issa.thmanyah.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "content_items",
    foreignKeys = [
        ForeignKey(
            entity = SectionEntity::class,
            parentColumns = ["id"],
            childColumns = ["sectionId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("sectionId")]
)
data class ContentItemEntity(
    @PrimaryKey
    val id: String,
    val sectionId: String,
    val title: String,
    val description: String?,
    val imageUrl: String?,
    val audioUrl: String?,
    val duration: String?,
    val author: String?,
    val publishDate: String?,
    val publishedAt: String?,
    val episodeCount: Int?,
    val contentType: String,
    val timestamp: Long = System.currentTimeMillis()
)
