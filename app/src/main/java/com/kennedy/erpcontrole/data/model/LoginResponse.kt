package com.kennedy.erpcontrole.data.model

/**
 * Data class that captures user information for logged in users retrieved from LoginRepository
 */
data class LoginResponse(
    val accessToken: String,
)