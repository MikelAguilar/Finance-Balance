package com.miguelaguilar.financebalance.data.network.network_models

import kotlinx.serialization.Serializable

enum class NetworkErrorType {
    CONNECTION_ERROR,
    API_ERROR,
    UNKNOWN_ERROR,
    TIMEOUT_ERROR,
    FAILED_TO_CONNECT_ERROR,
    WEB_PAGE_ERROR,
    BAD_RESPONSE_JSON_ERROR,
    UNAVAILABLE_ERROR,
    ILLEGAL_ARGUMENT_ERROR
}

// Se lee del cuerpo de error del backend: {success, code, data, message, errors}; code es entero.
@Serializable
data class APIError(
    val code: Int,
    val message: String
)

data class NetworkError(
    var type: NetworkErrorType,
    var rawError: String? = null,
    var errorCode: String? = null,
    var apiError: APIError? = null,
    var code : Int? = null
) {
    val ensureErrorMessage: String
        get() {
            apiError?.let {
                return it.message
            }

            rawError?.let {
                return it
            }
            errorCode?.let {
                return it
            }

            return type.name
        }
}