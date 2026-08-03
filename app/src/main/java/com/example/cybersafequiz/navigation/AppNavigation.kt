package com.example.cybersafequiz.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cybersafequiz.ui.home.HomeScreen
import com.example.cybersafequiz.ui.quiz.QuizScreen
import com.example.cybersafequiz.ui.settings.SettingsScreen
import com.example.cybersafequiz.ui.statistics.StatisticsScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {

        composable(Screen.Home.route) {
            HomeScreen(
                onStartQuiz = {
                    navController.navigate(Screen.Quiz.route)
                },
                onOpenStatistics = {
                    navController.navigate(Screen.Statistics.route)
                },
                onOpenSettings = {
                    navController.navigate(Screen.Settings.route)
                }
            )
        }

        composable(Screen.Quiz.route) {
            QuizScreen(
                onFinishQuiz = {
                    navController.navigate(Screen.Statistics.route)
                }
            )
        }

        composable(Screen.Statistics.route) {
            StatisticsScreen(
                onBackHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Screen.Settings.route) {
            SettingsScreen()
        }
    }
}

