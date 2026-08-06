package com.example.cybersafequiz.ui.quiz

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cybersafequiz.viewmodel.QuizViewModel

@Composable
fun QuizScreen(
    viewModel: QuizViewModel,
    onFinishQuiz: () -> Unit
) {
    val question = viewModel.currentQuestion
    val selectedAnswer = viewModel.selectedAnswerIndex

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = "Question ${viewModel.currentQuestionIndex + 1} of ${viewModel.questions.size}",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = question.questionText,
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(24.dp))

        question.options.forEachIndexed { index, option ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .clickable {
                        viewModel.selectAnswer(index)
                    }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = selectedAnswer == index,
                        onClick = {
                            viewModel.selectAnswer(index)
                        }
                    )

                    Text(
                        text = option,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        }

        if (viewModel.answerSubmitted) {

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = if (viewModel.isCurrentAnswerCorrect == true) {
                    "Correct!"
                } else {
                    "Incorrect"
                },
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = question.explanation,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                viewModel.submitAnswer()

                if (viewModel.quizFinished) {
                    onFinishQuiz()
                }
            },
            enabled = selectedAnswer != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = when {
                    !viewModel.answerSubmitted -> "Submit Answer"

                    viewModel.currentQuestionIndex ==
                            viewModel.questions.lastIndex -> "Finish Quiz"

                    else -> "Next Question"
                }
            )
        }
    }
}