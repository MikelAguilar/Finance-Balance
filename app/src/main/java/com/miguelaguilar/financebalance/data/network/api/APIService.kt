package com.miguelaguilar.financebalance.data.network.api

import com.miguelaguilar.financebalance.data.models.auth.RefreshRequest
import com.miguelaguilar.financebalance.data.models.auth.TokenResponse
import com.miguelaguilar.financebalance.data.models.network_models.ApiResponse
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface APIService {

    // Síncrono: lo llama TokenAuthenticator, que ya corre en un hilo de OkHttp.
    @POST(REFRESH_PATH)
    fun refresh(@Body body: RefreshRequest): Call<ApiResponse<TokenResponse>>

    // Comprueba la sesión guardada; un 401 lo resuelve TokenAuthenticator.
    @GET("auth/me")
    suspend fun me(): Response<Unit>

    companion object {
        const val REFRESH_PATH = "auth/sessions/refresh"
    }
}
