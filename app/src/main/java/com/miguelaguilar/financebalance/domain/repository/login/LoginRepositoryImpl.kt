package com.miguelaguilar.financebalance.domain.repository.login

import com.miguelaguilar.financebalance.data.models.login.LoginRequestModel
import com.miguelaguilar.financebalance.data.service.login.LoginService
import com.miguelaguilar.financebalance.domain.entities.LoginDomain
import com.miguelaguilar.financebalance.domain.error_manage.DomainResult
import com.miguelaguilar.financebalance.domain.error_manage.ErrorMapper
import com.miguelaguilar.financebalance.domain.mappers.toDomain.toDomain
import com.miguelaguilar.financebalance.domain.mappers.toDomainResult
import javax.inject.Inject

class LoginRepositoryImpl @Inject constructor(
    private val service : LoginService,
    private val mapper : ErrorMapper
) : LoginRepository {
    override suspend fun doLogin(request: LoginRequestModel): DomainResult<LoginDomain> {
       return try{
           val res = service.doLogin(request)
           res.toDomainResult { it?.toDomain() }
       }
       catch (e : Exception){
           mapper.map(e)
       }
    }
}