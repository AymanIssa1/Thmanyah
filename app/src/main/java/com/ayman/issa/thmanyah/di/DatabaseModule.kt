package com.ayman.issa.thmanyah.di

import android.content.Context
import androidx.room.Room
import com.ayman.issa.thmanyah.data.local.ThmanyahDatabase
import com.ayman.issa.thmanyah.data.local.dao.ContentDao
import com.ayman.issa.thmanyah.data.mapper.LocalMapper
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): ThmanyahDatabase {
        return Room.databaseBuilder(
            context,
            ThmanyahDatabase::class.java,
            "thmanyah_database"
        ).build()
    }
    
    @Provides
    @Singleton
    fun provideContentDao(database: ThmanyahDatabase): ContentDao {
        return database.contentDao()
    }
    
    @Provides
    @Singleton
    fun provideLocalMapper(): LocalMapper {
        return LocalMapper()
    }
}
