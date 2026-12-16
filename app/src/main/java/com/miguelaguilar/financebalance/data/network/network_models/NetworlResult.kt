package com.miguelaguilar.financebalance.data.network.network_models

import android.util.Log
import android.view.KeyCharacterMap.UnavailableException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import java.util.concurrent.TimeoutException

/**
 * Configuración única de JSON para la red: la usan Retrofit (ProvideRetrofit) y parseErrorBody.
 * - ignoreUnknownKeys: el backend puede mandar campos que la app no usa (por ejemplo token_type o errors).
 * - explicitNulls = false: un campo nullable que no llega se lee como null, y los null no se envían.
 */
val networkJson: Json = Json {
    ignoreUnknownKeys = true
    explicitNulls = false
}

// Wrapper class to manage different states
class NetworkResult<T>(val result: T? = null, val networkError: NetworkError? = null, ) {
    val isError: Boolean
        get() = networkError != null

    val requiredResult: T
        get() = result!!

    val requiredError: NetworkError
        get() = networkError!!
}

/**
 * safeApiCall ejecuta una llamada de red en el dispatcher IO y encapsula errores.
 * Para permitir extensión (OCP) aceptamos un parámetro opcional `errorCreator`
 * que puede transformar el Throwable en NetworkError sin modificar esta función.
 */
suspend fun <T> safeApiCall(
    apiCall: suspend () -> T,
    errorCreator: (Throwable) -> NetworkError = { createError(it) }
): NetworkResult<T> {
    return withContext(Dispatchers.IO) {
        try {
            val response = apiCall.invoke()
            return@withContext NetworkResult(result = response)
        } catch (throwable: Throwable) {
            return@withContext NetworkResult<T>(networkError = errorCreator(throwable))
        }
    }
}

private fun createError(throwable: Throwable): NetworkError {
    Log.e("THROWABLE", throwable.message ?: "")
    return when (throwable) {
        is IOException -> {
            if (throwable is SocketTimeoutException) {
                NetworkError(
                    NetworkErrorType.CONNECTION_ERROR,
                    "No se ha establecido una conexión estable con el servidor\n\nPor favor, inténtelo más tarde y con mejor calidad de internet.\n\nCódigo de error${NetworkErrorType.CONNECTION_ERROR}"
                )
            }
            else if(throwable is UnknownHostException) {
                NetworkError(
                    NetworkErrorType.FAILED_TO_CONNECT_ERROR,
                    "No tiene conexión a internet o el servidor está caído.\n\nPor favor, inténtelo más tarde y con mejor calidad de internet"
                )
            }
            else {
                NetworkError(NetworkErrorType.CONNECTION_ERROR, throwable.message)
            }
        }
        is HttpException -> {
            val bodyResponse: String? = throwable.response()?.errorBody()?.string()
            //val apiError = parseErrorBody(bodyResponse)
            val isHtmlResponse =
                bodyResponse?.contains("<html>") == true && bodyResponse.contains("<head>") && bodyResponse.contains(
                    "<body>"
                )
            var errorMessage = ""
            if (isHtmlResponse) {
                // La respuesta es una página web
                Log.e("HTTPEXCEPTION", "${throwable.message ?: ""}\n\n${throwable.response()?.errorBody()?.string()}")
                NetworkError(
                    NetworkErrorType.WEB_PAGE_ERROR,
                    "No se ha obtenido una respuesta correcta del servidor",
                    "200",
                    null,
                    200
                )
            }
            else {
                errorMessage = if(bodyResponse.isNullOrEmpty()){
                    when(throwable.code()) {
                        401 -> "La sesión ha expirado. Por favor, vuelva a iniciar sesión"
                        403 -> "No tiene permisos para acceder a este recurso"
                        404 -> "La página no se ha encontrado"
                        405 -> "El método de solicitud no es válido"
                        500 -> "El servidor no puede aceptar solicitudes por el momento.\n\nPor favor, póngase en contacto con los desarrolladores del sistema para obtener ayuda."
                        502 -> "El servidor no puede aceptar solicitudes por el momento.\n\nPor favor, póngase en contacto con los desarrolladores del sistema para obtener ayuda."
                        503 -> "El servidor no puede aceptar solicitudes por el momento.\n\nPor favor, póngase en contacto con los desarrolladores del sistema para obtener ayuda."
                        504 -> "El servidor no puede aceptar solicitudes por el momento.\n\nPor favor, póngase en contacto con los desarrolladores del sistema para obtener ayuda."
                        else -> "Error desconocido"
                    }
                }
                else bodyResponse

                if(throwable.code() == 400){
                    NetworkError(
                        NetworkErrorType.API_ERROR,
                        bodyResponse,
                        throwable.code().toString(),
                        parseErrorBody(bodyResponse),
                        throwable.code()
                    )
                }
                else {
                    NetworkError(
                        NetworkErrorType.API_ERROR,
                        "${errorMessage}.\n\nCódigo de error: ${throwable.code()}, Type: ${NetworkErrorType.API_ERROR}",
                        throwable.code().toString(),
                        parseErrorBody(bodyResponse),
                        throwable.code()
                    )
                }
            }
        }
        // Va antes de IllegalArgumentException: SerializationException hereda de ella.
        is SerializationException -> {
            NetworkError(
                NetworkErrorType.BAD_RESPONSE_JSON_ERROR,
                "La respuesta no ha sido correctamente procesada.\n\nPor favor, póngase en contacto con los desarrolladores del sistema para obtener ayuda.\n\nCódigo de error: ${NetworkErrorType.BAD_RESPONSE_JSON_ERROR}"
            )
        }
        is TimeoutException -> {
            NetworkError(
                NetworkErrorType.TIMEOUT_ERROR,
                "No se ha establecido una conexión estable con el servidor\n\nPor favor, inténtelo más tarde y con mejor calidad de internet.\n\nCódigo de error${NetworkErrorType.TIMEOUT_ERROR}"
            )
        }
        is UnavailableException -> {
            NetworkError(
                NetworkErrorType.UNAVAILABLE_ERROR,
                "Por el momento, el servicio está inactivo.\n\nPor favor, inténtelo más tarde y con mejor calidad de internet.\n\nCódigo de error${NetworkErrorType.UNAVAILABLE_ERROR}. Response: ${throwable.message ?: ""}"
            )
        }
        is IllegalArgumentException -> {
            NetworkError(
                NetworkErrorType.UNAVAILABLE_ERROR,
                "Por el momento, el servicio está inactivo.\n\nPor favor, inténtelo más tarde y con mejor calidad de internet.\n\nCódigo de error${NetworkErrorType.ILLEGAL_ARGUMENT_ERROR}. Response: ${throwable.message ?: ""}"
            )
        }
        else -> {
            Log.e("INTO NETWORK RESULT", throwable.message ?: "")
            NetworkError(NetworkErrorType.UNKNOWN_ERROR, throwable.message ?: "")
        }
    }
}

fun parseErrorBody(bodyResponse: String?): APIError? {
    return try {
        bodyResponse?.let { networkJson.decodeFromString<APIError>(it) }
    } catch (exception: Exception) {
        //Log.e("exception", exception.message ?: "")
        null
    }
}