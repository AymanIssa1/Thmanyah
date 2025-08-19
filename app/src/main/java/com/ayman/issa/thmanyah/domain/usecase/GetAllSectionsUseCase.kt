package com.ayman.issa.thmanyah.domain.usecase

import com.ayman.issa.thmanyah.domain.model.Section
import com.ayman.issa.thmanyah.domain.repository.ContentRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GetAllSectionsUseCase @Inject constructor(
    private val contentRepository: ContentRepository
) {
    operator fun invoke(): Flow<List<Section>> {
        return contentRepository.getAllSections()
    }
}
