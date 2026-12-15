package com.miguelaguilar.financebalance.data.models.login


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginResponseModel(
    @SerialName("token_type")
    val tokenType: String? = null,
    @SerialName("access_token")
    val accessToken: String? = null,
    @SerialName("access_token_expires_at")
    val accessTokenExpiresAt: String? = null,
    @SerialName("refresh_token")
    val refreshToken: String? = null,
    @SerialName("refresh_token_expires_at")
    val refreshTokenExpiresAt: String? = null,
    @SerialName("session_id")
    val sessionId: String? = null
)