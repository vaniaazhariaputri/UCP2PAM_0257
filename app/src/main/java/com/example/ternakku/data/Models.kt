package com.example.ternakku.model

import com.google.gson.annotations.SerializedName

data class ApiResponse<T>(
    val success: Boolean = false,
    val message: String? = null,
    val data: T? = null
)

data class Hewan(
    val id: Int? = null,
    val nama: String = "",
    val jenis: String = "",
    @SerializedName("tanggal_lahir") val tanggalLahir: String? = null,
    val harga: Long = 0,
    val status: String = "tersedia"
)

data class RegisterRequest(
    val username: String,
    val email: String,
    val password: String
)

data class LoginRequest(
    val email: String,
    val password: String
)

data class UserInfo(
    val id: String? = null,
    val username: String? = null
)

data class LoginResponse(
    val message: String? = null,
    val token: String? = null,
    val user: UserInfo? = null
)

data class MessageResponse(
    val success: Boolean = false,
    val message: String? = null
)