package com.ayman.issa.thmanyah.domain.usecase

import com.ayman.issa.thmanyah.domain.model.Section
import com.ayman.issa.thmanyah.domain.repository.ContentRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SearchContentUseCase @Inject constructor(
    private val contentRepository: ContentRepository
) {
    suspend operator fun invoke(query: String): List<Section> {
        return contentRepository.searchContent(query)
    }
}
