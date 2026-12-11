package com.miguelaguilar.financebalance.di.retrofit

import com.miguelaguilar.financebalance.data.security.TokenVault
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class HeaderInterceptor @Inject constructor(
    private val tokenVault: TokenVault
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val builder = chain.request().newBuilder()
            .addHeader(ACCEPT, ACCEPT_TYPE)
            .addHeader(CONTENT, CONTENT_TYPE)
            .addHeader("Cache-Control", "no-cache, no-store, max-age=0, must-revalidate")
            .addHeader("Pragma", "no-cache")

        tokenVault.accessToken()?.let { builder.header(AUTHORIZATION, "Bearer $it") }

        return chain.proceed(builder.build())
    }

    companion object {
        const val AUTHORIZATION = "Authorization"
        private const val ACCEPT = "accept"
        private const val ACCEPT_TYPE = "application/json"
        private const val CONTENT_TYPE = "application/json"
        private const val CONTENT = "Content-Type"
    }
}
