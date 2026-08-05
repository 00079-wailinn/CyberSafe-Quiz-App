package com.example.cybersafequiz.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.cybersafequiz.data.repository.QuizRepository
import com.example.cybersafequiz.model.Question

class QuizViewModel : ViewModel() {

    private val repository = QuizRepository()

    val questions: List<Question> = repository.getQuestions()

    var currentQuestionIndex by mutableStateOf(0)
        private set

    var score by mutableStateOf(0)
        private set

    var selectedAnswerIndex by mutableStateOf<Int?>(null)
        private set

    var quizFinished by mutableStateOf(false)
        private set

    val currentQuestion: Question
        get() = questions[currentQuestionIndex]

    fun selectAnswer(index: Int) {
        selectedAnswerIndex = index
    }

    fun submitAnswer() {
        val selectedIndex = selectedAnswerIndex ?: return

        if (selectedIndex == currentQuestion.correctAnswerIndex) {
            score++
        }

        if (currentQuestionIndex < questions.lastIndex) {
            currentQuestionIndex++
            selectedAnswerIndex = null
        } else {
            quizFinished = true
        }
    }

    fun resetQuiz() {
        currentQuestionIndex = 0
        score = 0
        selectedAnswerIndex = null
        quizFinished = false
    }
}