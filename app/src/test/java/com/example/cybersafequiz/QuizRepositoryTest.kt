package com.example.cybersafequiz

import com.example.cybersafequiz.data.repository.QuizRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizRepositoryTest {

    private val repository = QuizRepository()

    @Test
    fun getQuestions_returnsQuestions() {
        val questions = repository.getQuestions()
        assertTrue(questions.isNotEmpty())
    }

    @Test
    fun everyQuestion_hasFourOptions() {
        val questions = repository.getQuestions()

        questions.forEach {
            assertEquals(4, it.options.size)
        }
    }

    @Test
    fun everyCorrectAnswerIndex_isValid() {
        val questions = repository.getQuestions()

        questions.forEach {
            assertTrue(it.correctAnswerIndex in it.options.indices)
        }
    }
}
