package com.miguelaguilar.financebalance.domain.usecase

import com.miguelaguilar.financebalance.data.models.login.LoginRequestModel
import com.miguelaguilar.financebalance.domain.entities.LoginDomain
import com.miguelaguilar.financebalance.domain.error_manage.DomainResult
import com.miguelaguilar.financebalance.domain.login.LoginRepository
import com.miguelaguilar.financebalance.domain.login.LoginRepositoryImpl
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repo : LoginRepository
) {
    suspend operator fun invoke(request: LoginRequestModel): DomainResult<LoginDomain> {
        return repo.doLogin(request)
    }
}