package com.miguelaguilar.financebalance.domain.repository.register

import com.miguelaguilar.financebalance.data.models.register.RegisterRequestModel
import com.miguelaguilar.financebalance.domain.error_manage.DomainResult

interface RegisterRepository {
    suspend fun doRegister(request : RegisterRequestModel) : DomainResult<Any>
}