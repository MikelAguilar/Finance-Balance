package com.miguelaguilar.financebalance.di.retrofit

import com.miguelaguilar.financebalance.data.models.network_models.networkJson
import com.miguelaguilar.financebalance.data.network.api.APIService
import com.miguelaguilar.financebalance.utils.BASE_URL
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

@Module
@InstallIn(SingletonComponent::class)
object ProvideRetrofit {
    
    @Provides
    fun provideAPIService(retrofit : Retrofit) : APIService{
        return retrofit.create(APIService::class.java)
    }

    // La misma configuración que usa parseErrorBody para leer los errores.
    @Provides
    @Singleton
    fun provideJson(): Json = networkJson

    @Provides
    @Singleton
    fun provideRetrofit(json: Json, okHttpClient: OkHttpClient) : Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
    }
}