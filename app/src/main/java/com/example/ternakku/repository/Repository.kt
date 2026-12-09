package com.example.ternakku.repository

import com.example.ternakku.local.TokenManager
import com.example.ternakku.model.*
import com.example.ternakku.remote.ApiService

class Repository(private val api: ApiService, val tokenManager: TokenManager) {

    suspend fun login(email: String, password: String): LoginResponse {
        val res = api.login(LoginRequest(email, password))
        res.token?.let { tokenManager.save(it) }
        return res
    }

    suspend fun register(username: String, email: String, password: String) =
        api.register(RegisterRequest(username, email, password))

    suspend fun logout() = tokenManager.clear()
    suspend fun hasToken() = !tokenManager.get().isNullOrBlank()

    suspend fun getHewan(): List<Hewan> = api.getHewan().data ?: emptyList()
    suspend fun createHewan(h: Hewan) = api.createHewan(h)
    suspend fun updateHewan(id: Int, h: Hewan) = api.updateHewan(id, h)
    suspend fun deleteHewan(id: Int) = api.deleteHewan(id)
}