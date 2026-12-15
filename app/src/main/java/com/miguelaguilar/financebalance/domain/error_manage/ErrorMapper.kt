package com.miguelaguilar.financebalance.domain.error_manage

interface ErrorMapper {
    fun map(throwable: Throwable): DomainResult.Failure

}