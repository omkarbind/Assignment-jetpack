package com.om.kotlinappassessment.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.om.kotlinappassessment.ui.dashboard.DashboardScreen
import com.om.kotlinappassessment.ui.login.LoginScreen
import com.om.kotlinappassessment.ui.posts.PostsScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "login") {
        composable("login") { LoginScreen(navController) }
        composable("dashboard") { DashboardScreen(navController) }
        composable("posts") { PostsScreen(navController) }
    }
}
