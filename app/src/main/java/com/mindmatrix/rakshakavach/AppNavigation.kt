package com.mindmatrix.rakshakavach

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mindmatrix.rakshakavach.ui.screens.HomeScreen
import com.mindmatrix.rakshakavach.ui.screens.ChecklistScreen
import com.mindmatrix.rakshakavach.ui.screens.IncidentLogScreen
import com.mindmatrix.rakshakavach.ui.screens.QuizScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                onNavigateToChecklist = { task -> navController.navigate("checklist/$task") },
                onNavigateToIncidents = { navController.navigate("incidents") },
                onNavigateToQuiz = { navController.navigate("quiz") }
            )
        }
        composable("checklist/{task}") { backStackEntry ->
            val task = backStackEntry.arguments?.getString("task") ?: ""
            ChecklistScreen(
                task = task,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable("incidents") {
            IncidentLogScreen(onNavigateBack = { navController.popBackStack() })
        }
        composable("quiz") {
            QuizScreen(onNavigateBack = { navController.popBackStack() })
        }
    }
}
