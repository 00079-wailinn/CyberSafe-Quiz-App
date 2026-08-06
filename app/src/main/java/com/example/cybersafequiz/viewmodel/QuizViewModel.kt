package com.example.cybersafequiz.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.cybersafequiz.data.repository.QuizRepository
import com.example.cybersafequiz.model.Question

class QuizViewModel : ViewModel() {

    private val repository = QuizRepository()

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

        val selectedIndex = selectedAnswerIndex ?: return

        if (!answerSubmitted) {

            isCurrentAnswerCorrect =
                selectedIndex == currentQuestion.correctAnswerIndex

            if (isCurrentAnswerCorrect == true) {
                score++
            }

            answerSubmitted = true

        } else {

            moveToNextQuestion()

        }
    }

    private fun moveToNextQuestion() {

        if (currentQuestionIndex < questions.lastIndex) {

            currentQuestionIndex++

            selectedAnswerIndex = null
            answerSubmitted = false
            isCurrentAnswerCorrect = null

        } else {

            quizFinished = true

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