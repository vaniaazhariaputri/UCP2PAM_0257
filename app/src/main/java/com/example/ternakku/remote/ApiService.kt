package com.example.ternakku.remote

import com.example.ternakku.model.*
import retrofit2.http.*

interface ApiService {
    @POST("api/v1/auth/register")
    suspend fun register(@Body body: RegisterRequest): MessageResponse

    @POST("api/v1/auth/login")
    suspend fun login(@Body body: LoginRequest): LoginResponse

    @GET("api/v1/hewan")
    suspend fun getHewan(): ApiResponse<List<Hewan>>

    @POST("api/v1/hewan")
    suspend fun createHewan(@Body body: Hewan): ApiResponse<Hewan>

    @PUT("api/v1/hewan/{id}")
    suspend fun updateHewan(@Path("id") id: Int, @Body body: Hewan): ApiResponse<Hewan>

    @DELETE("api/v1/hewan/{id}")
    suspend fun deleteHewan(@Path("id") id: Int): MessageResponse
}