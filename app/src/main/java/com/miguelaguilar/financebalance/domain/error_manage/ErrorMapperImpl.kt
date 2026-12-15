package com.miguelaguilar.financebalance.domain.error_manage

import com.miguelaguilar.financebalance.domain.mappers.toDomainFailure
import javax.inject.Inject

class ErrorMapperImpl @Inject constructor() : ErrorMapper {
    override fun map(throwable: Throwable): DomainResult.Failure = throwable.toDomainFailure()
}
