package com.miguelaguilar.financebalance.domain.mappers

import com.miguelaguilar.financebalance.data.server_response.ServerResponse
import com.miguelaguilar.financebalance.domain.error_manage.DomainResult
import retrofit2.HttpException

fun <T, R> ServerResponse<T>.toDomainResult(mapper: (T?) -> R?): DomainResult<R> {
    return if (this.success == true) {
            val mapped = try { mapper(this.data) } catch (_: Throwable) { null }
        if (mapped != null) DomainResult.Success(mapped)
        else DomainResult.Failure(message = "Empty or un-mappable data", code = this.code)
    } else {
        DomainResult.Failure(message = this.message, code = this.code)
    }
}

fun Throwable.toDomainFailure(): DomainResult.Failure {
    val code = (this as? HttpException)?.code()
    return DomainResult.Failure(message = this.message, code = code, throwable = this)
}

