package com.example.cybersafequiz.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cybersafequiz.ui.home.HomeScreen
import com.example.cybersafequiz.ui.quiz.QuizScreen
import com.example.cybersafequiz.ui.settings.SettingsScreen
import com.example.cybersafequiz.ui.statistics.StatisticsScreen
import com.example.cybersafequiz.viewmodel.QuizViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue


@Composable
fun AppNavigation(
    darkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit
) {

    val navController = rememberNavController()

    // Create only one shared QuizViewModel
    val quizViewModel: QuizViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {

        composable(Screen.Home.route) {
            HomeScreen(
                onStartQuiz = {
                    quizViewModel.resetQuiz()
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
                viewModel = quizViewModel,
                onFinishQuiz = {
                    quizViewModel.saveQuizResult()
                    navController.navigate(Screen.Statistics.route)
                }
            )
        }

        composable(Screen.Statistics.route) {

            val quizHistory by quizViewModel.quizHistory.collectAsState(
                initial = emptyList()
            )

            StatisticsScreen(
                score = quizViewModel.score,
                totalQuestions = quizViewModel.questions.size,
                quizHistory = quizHistory,
                onClearHistory = {
                    quizViewModel.clearQuizHistory()
                },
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
            SettingsScreen(
                darkMode = darkMode,
                onDarkModeChange = onDarkModeChange
            )
        }
    }
}