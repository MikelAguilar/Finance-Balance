package com.miguelaguilar.financebalance.domain.repository.register

import com.miguelaguilar.financebalance.data.models.register.RegisterRequestModel
import com.miguelaguilar.financebalance.data.service.register.RegisterService
import com.miguelaguilar.financebalance.domain.error_manage.DomainResult
import com.miguelaguilar.financebalance.domain.error_manage.ErrorMapper
import com.miguelaguilar.financebalance.domain.mappers.toDomainResult
import javax.inject.Inject

class RegisterRepositoryImpl @Inject constructor(
    private val service : RegisterService,
    private val errorMapper : ErrorMapper
) : RegisterRepository{
    override suspend fun doRegister(request: RegisterRequestModel): DomainResult<Any> {
        val response = service.doRegister(request)
        return try {
           response.toDomainResult { it?.toString() ?: "" }
        }
        catch (e : Exception){
            errorMapper.map(e)
        }
    }
}