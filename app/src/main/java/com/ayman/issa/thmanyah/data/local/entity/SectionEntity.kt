package com.ayman.issa.thmanyah.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sections")
data class SectionEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val type: String,
    val contentType: String,
    val order: Int,
    val timestamp: Long = System.currentTimeMillis()
)
