package com.miguelaguilar.financebalance.data.service.register

import com.miguelaguilar.financebalance.data.models.register.RegisterRequestModel
import com.miguelaguilar.financebalance.data.models.register.RegisterResponseModel
import com.miguelaguilar.financebalance.data.network.api.APIService
import com.miguelaguilar.financebalance.data.network.network_models.safeApiCall
import com.miguelaguilar.financebalance.data.server_response.ServerResponse
import com.miguelaguilar.financebalance.utils.genericErrorServerResponse
import javax.inject.Inject

class RegisterServiceImpl @Inject constructor(
    private val api : APIService
) : RegisterService {
    override suspend fun doRegister(request: RegisterRequestModel): ServerResponse<RegisterResponseModel> {
        val response = safeApiCall(apiCall = { api.doRegister(request) } )
        return if(response.isError) genericErrorServerResponse(
            response.requiredError.code,
            response.requiredError.type,
            response.requiredError.rawError ?: ""
        )
        else response.requiredResult
    }
}