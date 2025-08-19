package com.ayman.issa.thmanyah.data.local.dao

import androidx.room.*
import com.ayman.issa.thmanyah.data.local.entity.ContentItemEntity
import com.ayman.issa.thmanyah.data.local.entity.SectionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ContentDao {
    
    @Query("SELECT * FROM sections ORDER BY `order` ASC")
    fun getAllSections(): Flow<List<SectionEntity>>
    
    @Query("SELECT * FROM content_items WHERE sectionId = :sectionId ORDER BY timestamp ASC")
    fun getContentItemsBySectionId(sectionId: String): Flow<List<ContentItemEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSections(sections: List<SectionEntity>)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertContentItems(contentItems: List<ContentItemEntity>)
    
    @Query("DELETE FROM sections")
    suspend fun clearAllSections()
    
    @Query("DELETE FROM content_items")
    suspend fun clearAllContentItems()
    
    @Transaction
    suspend fun clearAllData() {
        clearAllContentItems()
        clearAllSections()
    }
    
    @Transaction
    suspend fun insertSectionsWithContent(
        sections: List<SectionEntity>,
        contentItems: List<ContentItemEntity>
    ) {
        clearAllData()
        insertSections(sections)
        insertContentItems(contentItems)
    }
}
