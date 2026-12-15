package com.miguelaguilar.financebalance.domain.mappers.toDomain

import com.miguelaguilar.financebalance.data.models.login.LoginResponseModel
import com.miguelaguilar.financebalance.domain.entities.LoginDomain
import com.miguelaguilar.financebalance.utils.toDDMMYYYYFormat

fun LoginResponseModel.toDomain() : LoginDomain{
    return LoginDomain(
        accessToken = this.accessToken,
        accessTokenExpiresAt = this.accessTokenExpiresAt?.toDDMMYYYYFormat(),
        refreshToken = this.refreshToken,
        refreshTokenExpiresAt = this.refreshTokenExpiresAt?.toDDMMYYYYFormat()
    )
}