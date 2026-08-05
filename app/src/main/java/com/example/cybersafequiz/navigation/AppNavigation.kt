package com.example.cybersafequiz.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cybersafequiz.ui.home.HomeScreen
import com.example.cybersafequiz.ui.quiz.QuizScreen
import com.example.cybersafequiz.ui.settings.SettingsScreen
import com.example.cybersafequiz.ui.statistics.StatisticsScreen
import com.example.cybersafequiz.viewmodel.QuizViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun AppNavigation() {

    val navController = rememberNavController()
    val quizViewModel: QuizViewModel = viewModel()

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

            val quizViewModel: QuizViewModel = viewModel()

            QuizScreen(
                viewModel = quizViewModel,
                onFinishQuiz = {
                    navController.navigate(Screen.Statistics.route)
                }
            )
        }

        composable(Screen.Statistics.route) {
            StatisticsScreen(
                score = quizViewModel.score,
                totalQuestions = quizViewModel.questions.size,
                onBackHome = {
                    quizViewModel.resetQuiz()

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

