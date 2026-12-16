package com.miguelaguilar.financebalance.data.server_response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient

// Los campos con @Transient no vienen del backend: los llena la app (genericErrorServerResponse).
// "errors" del backend es una lista de {code, field, message}; aquí se guarda como mapa propio,
// así que no se lee del JSON (networkJson ignora la clave porque tiene ignoreUnknownKeys).
@Serializable
data class ServerResponse<T>(
    @SerialName("success")
    var success: Boolean? = null,
    @SerialName("message")
    var message: String? = null,
    @Transient
    var errors : MutableMap<String, Array<String?>>? = mutableMapOf(),
    @SerialName("data")
    var data: T? = null,
    var code: Int? = null,
    @Transient
    var networkMessage: String? = null,
    @Transient
    val networkError : String? = null,
    @Transient
    val error : String? = null
)
