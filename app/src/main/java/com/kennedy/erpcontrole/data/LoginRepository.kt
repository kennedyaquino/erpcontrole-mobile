package com.kennedy.erpcontrole.data

import com.kennedy.erpcontrole.data.api.RetrofitClient
import com.kennedy.erpcontrole.data.model.LoginRequest
import com.kennedy.erpcontrole.data.model.LoginResponse
import com.kennedy.erpcontrole.data.model.Usuario

/**
 * Class that requests authentication and user information from the remote data source and
 * maintains an in-memory cache of login status and user credentials information.
 */

class LoginRepository(val tokenManager: TokenManager) {

    private val api = RetrofitClient.create(tokenManager)

    suspend fun login(email: String, password: String): Result<LoginResponse> {
        val loginResponse = api.login(LoginRequest(email, password))
        tokenManager.saveToken(loginResponse.accessToken)
        return Result.Success(loginResponse)
    }

    suspend fun getUsuarioLogado(): Usuario {
        return api.getUsuarioLogado()
    }

    fun logout() {
        tokenManager.clearToken()
    }
}