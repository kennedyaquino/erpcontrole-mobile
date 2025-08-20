package com.kennedy.erpcontrole.data.api

import com.kennedy.erpcontrole.data.model.LoginRequest
import com.kennedy.erpcontrole.data.model.LoginResponse
import com.kennedy.erpcontrole.data.model.Usuario
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    @POST("/api/auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @GET("/api/v1/usuarios/me")
    suspend fun getUsuarioLogado(): Usuario
}