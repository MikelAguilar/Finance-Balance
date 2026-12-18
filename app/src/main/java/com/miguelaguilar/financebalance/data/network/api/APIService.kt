package com.miguelaguilar.financebalance.data.network.api

import com.miguelaguilar.financebalance.data.models.auth.RefreshRequest
import com.miguelaguilar.financebalance.data.models.auth.TokenResponse
import com.miguelaguilar.financebalance.data.network.network_models.ApiResponse
import com.miguelaguilar.financebalance.data.models.login.LoginRequestModel
import com.miguelaguilar.financebalance.data.models.login.LoginResponseModel
import com.miguelaguilar.financebalance.data.models.register.RegisterRequestModel
import com.miguelaguilar.financebalance.data.models.register.RegisterResponseModel
import com.miguelaguilar.financebalance.data.server_response.ServerResponse
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface APIService {

    companion object {
        const val REFRESH_PATH = "auth/sessions/refresh"
        const val LOGIN = "auth/sessions"
        const val REGISTER = "auth/register"
    }

    // Síncrono: lo llama TokenAuthenticator, que ya corre en un hilo de OkHttp.
    @POST(REFRESH_PATH)
    fun refresh(@Body body: RefreshRequest): Call<ApiResponse<TokenResponse>>

    // Comprueba la sesión guardada; un 401 lo resuelve TokenAuthenticator.
    @GET("auth/me")
    suspend fun me(): Response<Unit>
    
    @POST(LOGIN)
    suspend fun doLogin(@Body request : LoginRequestModel) : ServerResponse<LoginResponseModel>

    @POST(REGISTER)
    suspend fun doRegister(@Body request : RegisterRequestModel) : ServerResponse<RegisterResponseModel>
}
