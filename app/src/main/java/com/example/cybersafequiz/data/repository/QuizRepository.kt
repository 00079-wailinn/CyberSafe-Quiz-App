package com.example.cybersafequiz.data.repository

import com.example.cybersafequiz.model.Question

class QuizRepository {

    fun getQuestions(): List<Question> {
        return listOf(
            Question(
                id = 1,
                questionText = "Which password is the strongest?",
                options = listOf(
                    "password123",
                    "Wai2000",
                    "P@9x!Lm#72",
                    "12345678"
                ),
                correctAnswerIndex = 2,
                explanation = "A strong password contains uppercase and lowercase letters, numbers, and symbols."
            ),

            Question(
                id = 2,
                questionText = "What is phishing?",
                options = listOf(
                    "A computer game",
                    "A fake message used to steal information",
                    "A password manager",
                    "A software update"
                ),
                correctAnswerIndex = 1,
                explanation = "Phishing uses fake emails or messages to trick users into sharing sensitive information."
            ),

            Question(
                id = 3,
                questionText = "What does two-factor authentication provide?",
                options = listOf(
                    "A second security check",
                    "A faster internet connection",
                    "A free password",
                    "More storage space"
                ),
                correctAnswerIndex = 0,
                explanation = "Two-factor authentication adds another verification step to protect an account."
            ),

            Question(
                id = 4,
                questionText = "What should you do with a suspicious email link?",
                options = listOf(
                    "Click it immediately",
                    "Send it to everyone",
                    "Avoid clicking and verify the sender",
                    "Reply with your password"
                ),
                correctAnswerIndex = 2,
                explanation = "Do not click suspicious links. Verify the sender before taking any action."
            ),

            Question(
                id = 5,
                questionText = "Why should software be updated regularly?",
                options = listOf(
                    "To make the device heavier",
                    "To fix security weaknesses",
                    "To remove the internet",
                    "To delete every file"
                ),
                correctAnswerIndex = 1,
                explanation = "Software updates often fix security vulnerabilities and improve protection."
            )
        )
    }
}