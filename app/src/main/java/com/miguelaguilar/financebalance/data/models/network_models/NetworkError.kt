package com.miguelaguilar.financebalance.data.models.network_models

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

data class APIError(
    val code: String,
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