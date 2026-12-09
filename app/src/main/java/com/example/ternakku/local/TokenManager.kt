package com.example.ternakku.local

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.ds by preferencesDataStore("auth")

class TokenManager(private val context: Context) {
    private val KEY = stringPreferencesKey("token")

    suspend fun save(token: String) = context.ds.edit { it[KEY] = token }
    suspend fun get(): String? = context.ds.data.map { it[KEY] }.first()
    suspend fun clear() = context.ds.edit { it.remove(KEY) }
}