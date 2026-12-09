package com.example.ternakku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.repository.Repository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class AuthState(
    val loading: Boolean = false,
    val error: String? = null,
    val success: Boolean = false,
    val message: String? = null
)

class AuthViewModel(private val repo: Repository) : ViewModel() {
    private val _state = MutableStateFlow(AuthState())
    val state: StateFlow<AuthState> = _state

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _state.value = AuthState(error = "Email dan password wajib diisi")
            return
        }
        viewModelScope.launch {
            _state.value = AuthState(loading = true)
            _state.value = try {
                val res = repo.login(email.trim(), password)
                if (res.token != null) AuthState(success = true)
                else AuthState(error = res.message ?: "Login gagal")
            } catch (e: Exception) {
                AuthState(error = parseError(e))
            }
        }
    }

    fun register(username: String, email: String, password: String) {
        if (username.isBlank() || email.isBlank() || password.isBlank()) {
            _state.value = AuthState(error = "Semua kolom wajib diisi")
            return
        }
        viewModelScope.launch {
            _state.value = AuthState(loading = true)
            _state.value = try {
                val res = repo.register(username.trim(), email.trim(), password)
                AuthState(success = true, message = res.message ?: "Registrasi berhasil")
            } catch (e: Exception) {
                AuthState(error = parseError(e))
            }
        }
    }

    fun resetState() { _state.value = AuthState() }
    suspend fun isLoggedIn() = repo.hasToken()
    fun logout(onDone: () -> Unit) = viewModelScope.launch { repo.logout(); onDone() }
}