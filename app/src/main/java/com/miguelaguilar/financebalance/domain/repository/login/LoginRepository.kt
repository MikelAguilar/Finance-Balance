package com.miguelaguilar.financebalance.domain.repository.login

import com.miguelaguilar.financebalance.data.models.login.LoginRequestModel
import com.miguelaguilar.financebalance.domain.error_manage.DomainResult
import com.miguelaguilar.financebalance.domain.entities.LoginDomain

interface LoginRepository {
    suspend fun doLogin(request : LoginRequestModel) : DomainResult<LoginDomain>
}