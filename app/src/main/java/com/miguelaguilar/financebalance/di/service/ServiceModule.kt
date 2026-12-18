package com.miguelaguilar.financebalance.di.service

import com.miguelaguilar.financebalance.data.service.login.LoginService
import com.miguelaguilar.financebalance.data.service.login.LoginServiceImpl
import com.miguelaguilar.financebalance.data.service.register.RegisterService
import com.miguelaguilar.financebalance.data.service.register.RegisterServiceImpl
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
     
     @Provides
     @Singleton
     fun provideRegisterService(service : RegisterServiceImpl) : RegisterService = service
}