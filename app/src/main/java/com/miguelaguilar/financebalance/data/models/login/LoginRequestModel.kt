package com.miguelaguilar.financebalance.data.models.login

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequestModel(
    val email : String? = null,
    val password : String? = null,
    var device_id : String? = null,
    var device_name : String? = null
)
