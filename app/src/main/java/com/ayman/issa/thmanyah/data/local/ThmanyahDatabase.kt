package com.ayman.issa.thmanyah.data.local

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import android.content.Context
import com.ayman.issa.thmanyah.data.local.dao.ContentDao
import com.ayman.issa.thmanyah.data.local.entity.ContentItemEntity
import com.ayman.issa.thmanyah.data.local.entity.SectionEntity

@Database(
    entities = [SectionEntity::class, ContentItemEntity::class],
    version = 1,
    exportSchema = false
)
abstract class ThmanyahDatabase : RoomDatabase() {
    
    abstract fun contentDao(): ContentDao
    
    companion object {
        @Volatile
        private var INSTANCE: ThmanyahDatabase? = null
        
        fun getDatabase(context: Context): ThmanyahDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ThmanyahDatabase::class.java,
                    "thmanyah_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
