package com.miguelaguilar.financebalance.domain.usecase

import com.miguelaguilar.financebalance.data.models.register.RegisterRequestModel
import com.miguelaguilar.financebalance.domain.error_manage.DomainResult
import com.miguelaguilar.financebalance.domain.repository.register.RegisterRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository : RegisterRepository
){
    suspend operator fun invoke(request : RegisterRequestModel) : DomainResult<Any>{
        return repository.doRegister(request)
    }
}