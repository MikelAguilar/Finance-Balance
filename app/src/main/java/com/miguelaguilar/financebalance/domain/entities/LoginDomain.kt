package com.miguelaguilar.financebalance.domain.entities

data class LoginDomain(
    val accessToken: String? = null,
    val accessTokenExpiresAt: String? = null,
    val refreshToken: String? = null,
    val refreshTokenExpiresAt: String? = null,
    
)
