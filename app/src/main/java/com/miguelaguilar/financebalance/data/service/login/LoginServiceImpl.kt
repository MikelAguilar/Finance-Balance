package com.miguelaguilar.financebalance.data.service.login

import com.miguelaguilar.financebalance.data.network.network_models.safeApiCall
import com.miguelaguilar.financebalance.data.models.login.LoginRequestModel
import com.miguelaguilar.financebalance.data.models.login.LoginResponseModel
import com.miguelaguilar.financebalance.data.network.api.APIService
import com.miguelaguilar.financebalance.data.server_response.ServerResponse
import com.miguelaguilar.financebalance.utils.genericErrorServerResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class LoginServiceImpl @Inject constructor(
    private val api: APIService
) : LoginService {
    override suspend fun doLogin(request: LoginRequestModel): ServerResponse<LoginResponseModel> {
        val response = safeApiCall(apiCall = { api.doLogin(request) })
        return if (response.isError) {
            genericErrorServerResponse<LoginResponseModel>(
                response.requiredError.code,
                response.requiredError.type,
                response.requiredError.rawError ?: ""
            )
        } else response.requiredResult
    }
}