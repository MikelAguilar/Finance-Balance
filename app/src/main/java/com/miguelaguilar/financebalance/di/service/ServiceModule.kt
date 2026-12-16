package com.miguelaguilar.financebalance.di.service

import com.miguelaguilar.financebalance.data.service.login.LoginService
import com.miguelaguilar.financebalance.data.service.login.LoginServiceImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ServiceModule {
    
     @Provides
     @Singleton
     fun provideLoginService(service : LoginServiceImpl) : LoginService = service
}