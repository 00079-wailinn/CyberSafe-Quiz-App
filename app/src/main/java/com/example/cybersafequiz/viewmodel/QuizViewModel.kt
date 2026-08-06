package com.example.cybersafequiz.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.cybersafequiz.data.database.AppDatabase
import com.example.cybersafequiz.data.database.QuizResult
import com.example.cybersafequiz.data.repository.QuizRepository
import com.example.cybersafequiz.model.Question
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class QuizViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = QuizRepository()

    private val quizResultDao =
        AppDatabase.getDatabase(application).quizResultDao()

    val quizHistory: Flow<List<QuizResult>> =
        quizResultDao.getAllResults()

    val questions: List<Question> = repository.getQuestions()

    var currentQuestionIndex by mutableIntStateOf(0)
        private set

    var score by mutableIntStateOf(0)
        private set

    var selectedAnswerIndex by mutableStateOf<Int?>(null)
        private set

    var answerSubmitted by mutableStateOf(false)
        private set

    var isCurrentAnswerCorrect by mutableStateOf<Boolean?>(null)
        private set

    var quizFinished by mutableStateOf(false)
        private set

    val currentQuestion: Question
        get() = questions[currentQuestionIndex]

    fun selectAnswer(index: Int) {
        if (!answerSubmitted) {
            selectedAnswerIndex = index
        }
    }

    fun submitAnswer() {
        val selected = selectedAnswerIndex ?: return

        if (!answerSubmitted) {

            isCurrentAnswerCorrect =
                selected == currentQuestion.correctAnswerIndex

            if (isCurrentAnswerCorrect == true) {
                score++
            }

            answerSubmitted = true

        } else {

            if (currentQuestionIndex < questions.lastIndex) {

                currentQuestionIndex++
                selectedAnswerIndex = null
                answerSubmitted = false
                isCurrentAnswerCorrect = null

            } else {

                quizFinished = true
            }
        }
    }

    fun saveQuizResult() {
        viewModelScope.launch {
            quizResultDao.insertResult(
                QuizResult(
                    score = score,
                    totalQuestions = questions.size
                )
            )
        }
    }

    fun clearQuizHistory() {
        viewModelScope.launch {
            quizResultDao.deleteAllResults()
        }
    }

    fun resetQuiz() {
        currentQuestionIndex = 0
        score = 0
        selectedAnswerIndex = null
        answerSubmitted = false
        isCurrentAnswerCorrect = null
        quizFinished = false
    }
}