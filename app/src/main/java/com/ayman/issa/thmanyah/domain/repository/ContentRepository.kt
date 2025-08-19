package com.ayman.issa.thmanyah.domain.repository

import com.ayman.issa.thmanyah.domain.model.Section
import kotlinx.coroutines.flow.Flow

interface ContentRepository {
    fun getAllSections(): Flow<List<Section>>
    suspend fun searchContent(query: String): List<Section>
}
