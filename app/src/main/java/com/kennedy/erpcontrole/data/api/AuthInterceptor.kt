package com.kennedy.erpcontrole.data.api

import com.kennedy.erpcontrole.data.TokenManager
import okhttp3.Interceptor
import okhttp3.Response
import java.net.HttpURLConnection

class AuthInterceptor(private val sessionManager: TokenManager) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val requestBuilder = chain.request().newBuilder()

        sessionManager.getToken()?.let {
            token -> requestBuilder.addHeader("Authorization", token)
        }

        val response = chain.proceed(requestBuilder.build())

        if (response.code() == HttpURLConnection.HTTP_UNAUTHORIZED) {
            sessionManager.clearToken()
        }

        return response
    }
}