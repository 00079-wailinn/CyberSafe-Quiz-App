package com.example.cybersafequiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.cybersafequiz.ui.theme.CyberSafeQuizTheme
import com.example.cybersafequiz.navigation.AppNavigation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CyberSafeQuizTheme {
                AppNavigation()
            }
        }
    }
}

