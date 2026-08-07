package com.example.cybersafequiz.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cybersafequiz.viewmodel.CyberAlertViewModel

@Composable
fun HomeScreen(
    cyberAlertViewModel: CyberAlertViewModel,
    onStartQuiz: () -> Unit,
    onOpenStatistics: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val alert = cyberAlertViewModel.latestAlert

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "CyberSafe Quiz",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Latest Cybersecurity Alert",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                when {
                    cyberAlertViewModel.isLoading -> {
                        Text("Loading latest alert...")
                    }

                    cyberAlertViewModel.errorMessage != null -> {
                        Text(
                            text = cyberAlertViewModel.errorMessage
                                ?: "Unable to load alert"
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedButton(
                            onClick = {
                                cyberAlertViewModel.loadLatestAlert()
                            }
                        ) {
                            Text("Retry")
                        }
                    }

                    alert != null -> {
                        Text(
                            text = alert.cveID,
                            style = MaterialTheme.typography.titleSmall
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = alert.vulnerabilityName,
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = alert.shortDescription,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Date Added: ${alert.dateAdded}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    else -> {
                        Text("No cybersecurity alert available")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onStartQuiz,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Start Quiz")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onOpenStatistics,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Statistics")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onOpenSettings,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Settings")
        }
    }
}