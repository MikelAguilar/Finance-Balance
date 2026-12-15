package com.miguelaguilar.financebalance.utils

import com.miguelaguilar.financebalance.data.network.network_models.NetworkErrorType
import com.miguelaguilar.financebalance.data.server_response.ServerResponse
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject

/**
 * Construye un ServerResponse de error intentando extraer de forma robusta
 * los errores a partir de la cadena `rawError`. Esta función intentará
 * parsear JSON en distintas formas y convertirlo a la estructura
 * esperada por `ServerResponse.errors`: MutableMap<String, Array<String?>>?
 */
fun <T : Any> genericErrorServerResponse(
    code: Int?,
    errorType: NetworkErrorType?,
    rawError: String?
): ServerResponse<T> {
    val parsedErrors = tryParseErrors(rawError)

    // obtener la cadena concatenada del map devuelto por tryParseErrors
    val concatenated: String? = parsedErrors?.values?.firstOrNull()?.firstOrNull() ?: rawError

    return ServerResponse(
        success = false,
        message = concatenated,
        errors = parsedErrors,
        data = null,
        code = code,
        networkMessage = errorType?.name,
        error = concatenated,
    )
}

inline fun <reified T : Any> genericResponseRepositoryData(data: T? = null): ServerResponse<T> {
    return ServerResponse(
        success = true,
        message = "Retrieved from DB",
        errors = null,
        data = data,
        code = 200,
        networkMessage = "Retrieved from DB"
    )
}

inline fun <reified T : Any> genericErrorRepositoryResponseData(): ServerResponse<T> {
    return ServerResponse(
        success = false,
        message = "No data in DB",
        errors = null,
        data = null,
        code = 404,
        networkMessage = "No data in DB"
    )
}

/**
 * Intenta parsear `raw` en varias formas y extraer preferentemente
 * - el campo "errors" (objeto con arrays/strings)
 * - o el campo "error" (string o array)
 * - o el campo "message"
 * Devuelve un MutableMap con una única entrada "error" cuyo valor es
 * un Array<String?> con un único elemento: la concatenación de todos los
 * mensajes encontrados (una sola línea), o null si no hay contenido.
 */
private fun tryParseErrors(raw: String?): MutableMap<String, Array<String?>>? {
    if (raw.isNullOrBlank()) return null

    // helper para concatenar una lista de strings en una sola línea
    fun concatMessages(list: List<String?>): String {
        return list.filterNotNull().filter { it.isNotBlank() }.joinToString(" | ")
    }

    // Intentar parsear como JSONObject y extraer 'errors' o 'error' o 'message'
    try {
        val obj = JSONObject(raw)

        // 1) Si tiene 'errors' y es un objeto, extraer todos los mensajes
        if (obj.has("errors") && !obj.isNull("errors")) {
            val errorsVal = obj.opt("errors")
            val collected = mutableListOf<String?>()

            if (errorsVal is JSONObject) {
                val keys = errorsVal.keys()
                while (keys.hasNext()) {
                    val k = keys.next()
                    val v = errorsVal.opt(k)
                    when (v) {
                        is JSONArray -> {
                            for (i in 0 until v.length()) {
                                val s: String? = if (v.isNull(i)) null else v.optString(i)
                                if (!s.isNullOrBlank()) collected.add(s)
                            }
                        }
                        is JSONObject -> {
                            // recoger valores del objeto anidado
                            val nk = v.keys()
                            while (nk.hasNext()) {
                                val inner = nk.next()
                                val s: String? = if (v.isNull(inner)) null else v.optString(inner)
                                if (!s.isNullOrBlank()) collected.add(s)
                            }
                        }
                        else -> {
                            val s = v?.toString()
                            if (!s.isNullOrBlank()) collected.add(s)
                        }
                    }
                }
            }

            if (collected.isNotEmpty()) {
                return mutableMapOf("error" to arrayOf(concatMessages(collected)))
            }
        }

        // 2) Si tiene 'error' (string o array)
        if (obj.has("error") && !obj.isNull("error")) {
            val err = obj.opt("error")
            val collected = mutableListOf<String?>()
            when (err) {
                is JSONArray -> {
                    for (i in 0 until err.length()) {
                        val s: String? = if (err.isNull(i)) null else err.optString(i)
                        if (!s.isNullOrBlank()) collected.add(s)
                    }
                }
                is JSONObject -> {
                    val keys = err.keys()
                    while (keys.hasNext()) {
                        val k = keys.next()
                        val s: String? = if (err.isNull(k)) null else err.optString(k)
                        if (!s.isNullOrBlank()) collected.add(s)
                    }
                }
                else -> {
                    val s = err?.toString()
                    if (!s.isNullOrBlank()) collected.add(s)
                }
            }

            if (collected.isNotEmpty()) {
                return mutableMapOf("error" to arrayOf(concatMessages(collected)))
            }
        }

        // 3) Si tiene 'message'
        if (obj.has("message") && !obj.isNull("message")) {
            val msg: String? = if (obj.isNull("message")) null else obj.optString("message")
            if (!msg.isNullOrBlank()) {
                return mutableMapOf("error" to arrayOf(msg))
            }
        }

        // Si no se encontró 'errors'/'error'/'message', continuar con parsing más genérico
    } catch (_: JSONException) {
        // no es un objeto JSON -> intentaremos otras estrategias
    }

    // Intentar parsear como JSONArray (array de objetos o strings)
    try {
        val arr = JSONArray(raw)
        val collected = mutableListOf<String?>()
        for (i in 0 until arr.length()) {
            val item = arr.opt(i)
            when (item) {
                is JSONObject -> {
                    val keys = item.keys()
                    while (keys.hasNext()) {
                        val key = keys.next()
                        val s: String? = if (item.isNull(key)) null else item.optString(key)
                        if (!s.isNullOrBlank()) collected.add(s)
                    }
                }
                else -> {
                    val s = item?.toString()
                    if (!s.isNullOrBlank()) collected.add(s)
                }
            }
        }
        if (collected.isNotEmpty()) {
            return mutableMapOf("error" to arrayOf(concatMessages(collected)))
        }
    } catch (_: JSONException) {
        // no es un array JSON
    }

    // Si todo falla, devolver un mapa con la cadena cruda bajo la clave "error"
    return mutableMapOf("error" to arrayOf(raw))
}
