package com.miguelaguilar.financebalance.data.network.network_models

import kotlinx.serialization.Serializable

@Serializable
data class ApiResponse<T>(val data: T?)
