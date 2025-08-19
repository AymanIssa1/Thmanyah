package com.ayman.issa.thmanyah.di

import com.ayman.issa.thmanyah.data.remote.SearchApiService
import com.google.gson.Gson
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SearchApiModule {
    
    @Provides
    @Singleton
    @Named(NetworkConstants.SEARCH_API_QUALIFIER)
    fun provideSearchRetrofit(
        @Named(NetworkConstants.SEARCH_API_QUALIFIER) baseUrl: String,
        okHttpClient: OkHttpClient,
        gson: Gson
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
    }
    
    @Provides
    @Singleton
    @Named(NetworkConstants.SEARCH_API_QUALIFIER)
    fun provideSearchBaseUrl(): String = NetworkConstants.SEARCH_API_BASE_URL
    
    @Provides
    @Singleton
    fun provideSearchApiService(
        @Named(NetworkConstants.SEARCH_API_QUALIFIER) retrofit: Retrofit
    ): SearchApiService {
        return retrofit.create(SearchApiService::class.java)
    }
}
