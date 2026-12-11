package com.miguelaguilar.financebalance.di.retrofit

import com.miguelaguilar.financebalance.BuildConfig
import com.miguelaguilar.financebalance.data.prefs.DataStoreIdempotencyStore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideIdempotencyStore(store: DataStoreIdempotencyStore): IdempotencyStore = store

    @Provides
    @Singleton
    fun provideIdempotencyInterceptor(store: IdempotencyStore): IdempotencyInterceptor =
        IdempotencyInterceptor(store)

    @Provides
    @Singleton
    fun provideOkHttpClient(
        headerInterceptor: HeaderInterceptor,
        idempotencyInterceptor: IdempotencyInterceptor,
        tokenAuthenticator: TokenAuthenticator
    ): OkHttpClient {
        val builder = OkHttpClient.Builder()
            .connectTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .retryOnConnectionFailure(false)
            .addInterceptor(headerInterceptor)
            .addInterceptor(idempotencyInterceptor)
            .authenticator(tokenAuthenticator)

        if (BuildConfig.DEBUG) {
            builder.addInterceptor(
                HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BODY
                    redactHeader(HeaderInterceptor.AUTHORIZATION)
                }
            )
        }

        return builder.build()
    }
}
