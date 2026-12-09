package com.example.ternakku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.ternakku.local.TokenManager
import com.example.ternakku.navigation.AppNavigation
import com.example.ternakku.remote.RetrofitClient
import com.example.ternakku.repository.Repository
import com.example.ternakku.ui.theme.TernakKuTheme
import com.example.ternakku.viewmodel.AuthViewModel
import com.example.ternakku.viewmodel.KatalogViewModel
import com.example.ternakku.viewmodel.VMFactory

class MainActivity : ComponentActivity() {

    private val repository by lazy {
        val tokenManager = TokenManager(applicationContext)
        Repository(RetrofitClient.create(tokenManager), tokenManager)
    }

    private val factory by lazy { VMFactory(repository) }

    private val authVm: AuthViewModel by viewModels { factory }
    private val katalogVm: KatalogViewModel by viewModels { factory }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TernakKuTheme {
                AppNavigation(auth = authVm, katalog = katalogVm)
            }
        }
    }
}