package com.miguelaguilar.financebalance.di.repository

import com.miguelaguilar.financebalance.domain.error_manage.ErrorMapper
import com.miguelaguilar.financebalance.domain.error_manage.ErrorMapperImpl
import com.miguelaguilar.financebalance.domain.repository.login.LoginRepository
import com.miguelaguilar.financebalance.domain.repository.login.LoginRepositoryImpl
import com.miguelaguilar.financebalance.domain.repository.register.RegisterRepository
import com.miguelaguilar.financebalance.domain.repository.register.RegisterRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

// Conecta cada interfaz con su implementación (mismo patrón que provideIdempotencyStore en NetworkModule).
@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    
    @Provides
    @Singleton
    fun provideErrorMapper(mapper: ErrorMapperImpl): ErrorMapper = mapper

    @Provides
    @Singleton
    fun provideLoginRepository(repository: LoginRepositoryImpl): LoginRepository = repository
    
    @Provides
    @Singleton
    fun provideRegisterRepository(repo : RegisterRepositoryImpl) : RegisterRepository = repo
}
