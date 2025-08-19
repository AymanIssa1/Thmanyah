package com.ayman.issa.thmanyah.data.repository

import com.ayman.issa.thmanyah.data.mapper.ContentMapper
import com.ayman.issa.thmanyah.data.mapper.LocalMapper
import com.ayman.issa.thmanyah.data.local.dao.ContentDao
import com.ayman.issa.thmanyah.data.local.entity.ContentItemEntity
import com.ayman.issa.thmanyah.data.local.entity.SectionEntity
import com.ayman.issa.thmanyah.domain.model.Section
import com.ayman.issa.thmanyah.domain.repository.ContentRepository
import com.ayman.issa.thmanyah.data.remote.HomeApiService
import com.ayman.issa.thmanyah.data.remote.SearchApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ContentRepositoryImpl @Inject constructor(
    private val homeApiService: HomeApiService,
    private val searchApiService: SearchApiService,
    private val contentMapper: ContentMapper,
    private val localMapper: LocalMapper,
    private val contentDao: ContentDao
) : ContentRepository {
    
    override fun getAllSections(): Flow<List<Section>> = flow {
        try {
            val cachedSections = contentDao.getAllSections().first()
            if (cachedSections.isNotEmpty()) {
                val sections = cachedSections.map { sectionEntity ->
                    val contentItems = contentDao.getContentItemsBySectionId(sectionEntity.id).first()
                    localMapper.mapEntityToSection(sectionEntity, contentItems)
                }
                emit(sections)
            }
            
            val apiResponse = homeApiService.getHomeSections()
            val sections = contentMapper.mapApiResponseToSections(apiResponse)
            
            val sectionEntities = sections.map { localMapper.mapSectionToEntity(it) }
            val contentItemEntities = sections.flatMap { section ->
                section.contentItems.map { contentItem ->
                    localMapper.mapContentItemToEntity(contentItem, section.id)
                }
            }
            
            contentDao.insertSectionsWithContent(sectionEntities, contentItemEntities)
            emit(sections)
            
        } catch (e: Exception) {
            val cachedSections = contentDao.getAllSections().first()
            if (cachedSections.isNotEmpty()) {
                val sections = cachedSections.map { sectionEntity ->
                    val contentItems = contentDao.getContentItemsBySectionId(sectionEntity.id).first()
                    localMapper.mapEntityToSection(sectionEntity, contentItems)
                }
                emit(sections)
            } else {
                throw e
            }
        }
    }

    override suspend fun searchContent(query: String): List<Section> {
        return try {
            val apiResponse = searchApiService.searchContent(query)
            contentMapper.mapApiResponseToSections(apiResponse)
        } catch (e: Exception) {
            throw e
        }
    }
}
