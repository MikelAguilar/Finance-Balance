package com.miguelaguilar.financebalance.data.models.network_models

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ApiResponse<T>(val data: T?)
