package com.miguelaguilar.financebalance.data.service.login

import com.miguelaguilar.financebalance.data.models.login.LoginRequestModel
import com.miguelaguilar.financebalance.data.models.login.LoginResponseModel
import com.miguelaguilar.financebalance.data.server_response.ServerResponse

interface LoginService {
    suspend fun doLogin(request : LoginRequestModel) : ServerResponse<LoginResponseModel>
}