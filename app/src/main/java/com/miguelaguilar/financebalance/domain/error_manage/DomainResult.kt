package com.miguelaguilar.financebalance.domain.error_manage

sealed class DomainResult<out T> {
    data class Success<out T>(val data: T) : DomainResult<T>()
    data class Failure(
        val message: String? = null,
        val code: Int? = null,
        val throwable: Throwable? = null
    ) : DomainResult<Nothing>()
}

