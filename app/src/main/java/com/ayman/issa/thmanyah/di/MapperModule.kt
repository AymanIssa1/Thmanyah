package com.ayman.issa.thmanyah.di

import com.ayman.issa.thmanyah.data.mapper.ContentMapper
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MapperModule {
    
    @Provides
    @Singleton
    fun provideContentMapper(): ContentMapper {
        return ContentMapper()
    }
}
