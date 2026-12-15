package com.miguelaguilar.financebalance.data.models.network_models

import kotlinx.serialization.Serializable

@Serializable
data class ApiResponse<T>(val data: T?)
