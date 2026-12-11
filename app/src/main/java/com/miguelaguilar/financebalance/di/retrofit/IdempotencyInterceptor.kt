package com.miguelaguilar.financebalance.di.retrofit

import okhttp3.Interceptor
import okhttp3.Response
import okio.Buffer
import java.nio.charset.StandardCharsets
import java.security.MessageDigest

class IdempotencyInterceptor(
    private val store : IdempotencyStore
) : Interceptor{
    override fun intercept(chain: Interceptor.Chain): Response {
        val original = chain.request()
        val path = original.url.encodedPath
        
        if(original.method.equals("POST", true) && (path.contains("/api/saveMovement"))){
            val signature = computeSignature(original.method, original.url.toString(), original.body)
            val key = store.getOrCreate(signature)
            
            val req = original.newBuilder()
                .header("Idempotency-Key", key)
                .build()
            
            val response = chain.proceed(req)
            if (response.isSuccessful) store.remove(signature)
            
            return response
        }
        
        return chain.proceed(original)
    }

    private fun computeSignature(method: String, url: String, body: okhttp3.RequestBody?): String {
        val bodyString = try {
            if (body == null) "" else {
                val buffer = Buffer()
                body.writeTo(buffer)
                buffer.readString(StandardCharsets.UTF_8)
            }
        } catch (e: Exception) {
            ""
        }
        val input = "$method|$url|$bodyString"
        return sha256(input)
    }

    private fun sha256(input: String): String {
        val md = MessageDigest.getInstance("SHA-256")
        val hash = md.digest(input.toByteArray(StandardCharsets.UTF_8))
        return hash.joinToString("") { "%02x".format(it) }
    }
}