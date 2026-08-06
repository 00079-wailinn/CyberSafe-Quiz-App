package com.example.cybersafequiz.ui.statistics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.HorizontalDivider
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cybersafequiz.data.database.QuizResult
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun StatisticsScreen(
    score: Int,
    totalQuestions: Int,
    quizHistory: List<QuizResult>,
    onClearHistory: () -> Unit,
    onBackHome: () -> Unit
) {
    val percentage =
        if (totalQuestions > 0) {
            (score * 100) / totalQuestions
        } else {
            0
        }

    val message = when {
        percentage >= 80 -> "Excellent!"
        percentage >= 60 -> "Good job!"
        else -> "Keep practising!"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = "Quiz Completed!",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Your Score",
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = "$score / $totalQuestions",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Percentage: $percentage%",
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = message,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(24.dp))

        HorizontalDivider()

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Quiz History",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (quizHistory.isEmpty()) {
            Text("No previous quiz results")
        } else {
            quizHistory.take(5).forEach { result ->

                val dateText = SimpleDateFormat(
                    "dd MMM yyyy, HH:mm",
                    Locale.getDefault()
                ).format(Date(result.completedAt))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = dateText,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Text(
                            text = "Attempt #${result.id}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Text(
                        text = "${result.score} / ${result.totalQuestions}",
                        style = MaterialTheme.typography.titleMedium
                    )
                }

                HorizontalDivider()
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (quizHistory.isNotEmpty()) {
            OutlinedButton(
                onClick = onClearHistory
            ) {
                Text("Clear History")
            }

            Spacer(modifier = Modifier.height(12.dp))
        }

        Button(
            onClick = onBackHome
        ) {
            Text("Back Home")
        }
    }
}