package com.example.ternakku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.ternakku.repository.Repository

class VMFactory(private val repo: Repository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = when {
        modelClass.isAssignableFrom(AuthViewModel::class.java) -> AuthViewModel(repo) as T
        modelClass.isAssignableFrom(KatalogViewModel::class.java) -> KatalogViewModel(repo) as T
        else -> throw IllegalArgumentException("Unknown VM")
    }
}