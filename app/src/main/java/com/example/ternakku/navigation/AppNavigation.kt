package com.example.ternakku.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.ternakku.uiscreen.*
import com.example.ternakku.viewmodel.*

@Composable
fun AppNavigation(auth: AuthViewModel, katalog: KatalogViewModel) {
    val nav = rememberNavController()
    NavHost(nav, startDestination = "login") {
        composable("login") {
            LoginScreen(
                vm = auth,
                onRegister = { nav.navigate("register") },
                onSuccess = {
                    nav.navigate("list") { popUpTo("login") { inclusive = true } }
                }
            )
        }
        composable("register") {
            RegisterScreen(
                vm = auth,
                onSuccess = { nav.popBackStack() },
                onBack = { nav.popBackStack() }
            )
        }
        composable("list") {
            KatalogListScreen(
                vm = katalog,
                onAdd = { nav.navigate("form/-1") },
                onEdit = { nav.navigate("form/$it") },
                onLogout = {
                    auth.logout { nav.navigate("login") { popUpTo("list") { inclusive = true } } }
                }
            )
        }
        composable(
            route = "form/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { entry ->
            val id = entry.arguments?.getInt("id") ?: -1
            KatalogFormScreen(
                katalog,
                id.takeIf { it != -1 },
                onDone = { nav.popBackStack() }
            )
        }
    }
}