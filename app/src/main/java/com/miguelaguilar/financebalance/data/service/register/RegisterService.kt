package com.miguelaguilar.financebalance.data.service.register

import com.miguelaguilar.financebalance.data.models.register.RegisterRequestModel
import com.miguelaguilar.financebalance.data.models.register.RegisterResponseModel
import com.miguelaguilar.financebalance.data.server_response.ServerResponse

interface RegisterService {
    suspend fun doRegister(request : RegisterRequestModel) : ServerResponse<RegisterResponseModel>
}