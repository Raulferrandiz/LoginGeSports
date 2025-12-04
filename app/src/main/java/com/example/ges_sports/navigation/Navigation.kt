package com.example.ges_sports.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ges_sports.registro.RegisterScreen
import com.example.ges_sports.ui.backend.ges_user.AddUserScreen
import com.example.ges_sports.ui.backend.ges_user.GesUserScreen
import com.example.ges_sports.ui.home.HomeScreen
import com.example.ges_sports.ui.login.LoginScreen
import com.example.ges_sports.ui.dashboard.DashboardScreen

@Composable
fun Navigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") { LoginScreen(navController) }
        composable("registro") { RegisterScreen(navController) }
        // Dashboard del admin
        composable("dashboard") { DashboardScreen(navController) }
        // Lista de usuarios
        composable("usuarios") { GesUserScreen(navController) }
        // Crear usuario
        composable("usuarioForm") { AddUserScreen(navController = navController, userId = null) }

        //Editar usuario (con id)
        composable(
            route = "usuarioForm/{userId}",
            arguments = listOf(navArgument("userId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("userId")
            AddUserScreen(navController = navController, userId = id)
        }
        //Home screen
        composable(
            route = "home/{nombre}",
            arguments = listOf(navArgument("nombre") { type = NavType.StringType })
        ) { backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("nombre")
            HomeScreen(navController, nombre)
        }
    }
}