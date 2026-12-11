package com.miguelaguilar.financebalance.di.retrofit

import com.miguelaguilar.financebalance.data.models.auth.RefreshRequest
import com.miguelaguilar.financebalance.data.network.api.APIService
import com.miguelaguilar.financebalance.data.security.TokenVault
import com.miguelaguilar.financebalance.data.security.Tokens
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import javax.inject.Inject
import javax.inject.Provider

class TokenAuthenticator @Inject constructor(
    private val tokenVault: TokenVault,
    private val apiService: Provider<APIService>
) : Authenticator {

    override fun authenticate(route: Route?, response: Response): Request? {
        val request = response.request
        if (response.priorResponse != null || request.url.encodedPath.endsWith(APIService.REFRESH_PATH)) return null

        // synchronized: el refresh token rota en cada uso; gastarlo dos veces revoca la sesión.
        synchronized(this) {
            val current = tokenVault.accessToken() ?: return null
            if (request.header(HeaderInterceptor.AUTHORIZATION) != bearer(current)) {
                return request.withToken(current)
            }

            val refresh = tokenVault.refreshToken() ?: return null
            val newTokens = runCatching {
                apiService.get().refresh(RefreshRequest(refresh)).execute().body()?.data
            }.getOrNull() ?: return null

            runBlocking { tokenVault.save(Tokens(newTokens.accessToken, newTokens.refreshToken)) }
            return request.withToken(newTokens.accessToken)
        }
    }

    private fun Request.withToken(token: String) =
        newBuilder().header(HeaderInterceptor.AUTHORIZATION, bearer(token)).build()

    private fun bearer(token: String) = "Bearer $token"
}
