package com.example.ternakku.viewmodel

import org.json.JSONObject
import retrofit2.HttpException
import java.io.IOException

fun parseError(e: Throwable): String = when (e) {
    is HttpException -> try {
        val body = e.response()?.errorBody()?.string().orEmpty()
        val json = JSONObject(body)
        when {
            json.has("errors") -> json.getJSONArray("errors").getJSONObject(0).optString("msg")
            json.has("message") -> json.optString("message")
            else -> "Error ${e.code()}"
        }
    } catch (x: Exception) {
        "Error ${e.code()}"
    }
    is IOException -> "Tidak dapat terhubung ke server"
    else -> e.message ?: "Terjadi kesalahan"
}