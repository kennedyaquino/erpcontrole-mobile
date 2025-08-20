package com.kennedy.erpcontrole.data

import android.content.Context
import androidx.core.content.edit

class TokenManager(context: Context) {
    private val sharedPreferences = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val ACCESS_TOKEN_KEY = "access_token"
    }

    fun saveToken(token: String) {
        sharedPreferences.edit { putString(ACCESS_TOKEN_KEY, token) }
    }

    fun getToken(): String? {
        return sharedPreferences.getString(ACCESS_TOKEN_KEY, null)
    }

    fun clearToken() {
        sharedPreferences.edit { remove(ACCESS_TOKEN_KEY) }
    }
}