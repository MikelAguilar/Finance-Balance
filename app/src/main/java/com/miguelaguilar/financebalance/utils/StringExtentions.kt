package com.miguelaguilar.financebalance.utils

import org.json.JSONObject
import java.text.SimpleDateFormat
import java.time.Instant
import java.time.OffsetDateTime
import java.time.format.DateTimeParseException
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlin.collections.iterator

fun String.toRequiredServerDate(): String {
    val inputDateFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())
    val outputDateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
    val date = inputDateFormat.parse(this)
    return date?.let { outputDateFormat.format(it) }.toString()
}
fun String. toLatinFromEnglishDateFormat(): String {
    val inputDateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
    val outputDateFormat = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())
    val date = inputDateFormat.parse(this)
    return date?.let { outputDateFormat.format(it) }.toString()
}

fun String.toTimeInMillis(): Long? {
    if (this.isBlank()) return null
    
    try {
        val inst = try { Instant.parse(this) } catch (_: DateTimeParseException) {
            // si Instant.parse falla, intentar OffsetDateTime (maneja sin 'Z')
            try { OffsetDateTime.parse(this).toInstant() } catch (_: DateTimeParseException) { null }
        }
        if (inst != null) return inst.toEpochMilli()
    } catch (_: Throwable) {
        // Ignorar y probar otros formatos
    }

    // 2) Fallback a varios patrones más simples
    val formatList = listOf(
        "yyyy-MM-dd HH:mm:ss",
        "yyyy-MM-dd'T'HH:mm:ss",
        "yyyy-MM-dd'T'HH:mm:ss.SSS",
        "yyyy-MM-dd'T'HH:mm:ss.SSSSSS",
        "yyyy-MM-dd'T'HH:mm:ss'Z'"
    )
    for (fmt in formatList) {
        try {
            val sdf = SimpleDateFormat(fmt, Locale.getDefault())
            // For Z pattern, set timezone to UTC
            if (fmt.endsWith("'Z'")) sdf.timeZone = TimeZone.getTimeZone("UTC")
            val date: Date? = sdf.parse(this)
            if (date != null) return date.time
        } catch (ignored: Exception) {
            // intentar siguiente formato
        }
    }
    return null
}

fun Date.toFormattedString(): String {
    val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
    return sdf.format(this)
}

/**
 * Convierte cadenas con formatos ISO/UTC (por ejemplo:
 *  - 2026-05-19T22:29:40.000000Z
 *  - 2026-05-19T22:29:40.000Z
 *  - 2026-05-19T22:29:40Z
 * ) a un String con formato "dd-MM-yyyy HH:mm" en la zona horaria local.
 * Si no puede parsearse devuelve cadena vacía.
 */
fun String.toDDMMYYYYFormat(): String {
    val raw = this.trim().trim('"')
    val epoch = raw.toTimeInMillis() ?: return ""
    return try {
        val sdf = SimpleDateFormat("dd-MM-yyyy HH:mm", Locale.getDefault())
        sdf.timeZone = TimeZone.getDefault()
        sdf.format(Date(epoch))
    } catch (e: Exception) {
        "Fecha no disponible"
    }
}

fun extraerIndicesDeMessage(message: String?): List<Int> {
    if (message.isNullOrEmpty()) return emptyList()
    val indices = mutableListOf<Int>()
    try {
        val json = JSONObject(message)
        val errors = json.optJSONObject("errors") ?: return emptyList()
        val regex = Regex("""Records\[(\d+)]""")
        for (key in errors.keys()) {
            val match = regex.find(key)
            if (match != null) {
                indices.add(match.groupValues[1].toInt())
            }
        }
    } catch (e: Exception) {
        // No es un JSON válido, retorna vacío
    }
    return indices
}