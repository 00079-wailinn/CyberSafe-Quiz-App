package com.example.cybersafequiz.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cybersafequiz.data.api.CisaVulnerability
import com.example.cybersafequiz.data.api.RetrofitInstance
import kotlinx.coroutines.launch

class CyberAlertViewModel : ViewModel() {

    var latestAlert by mutableStateOf<CisaVulnerability?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    init {
        loadLatestAlert()
    }

    fun loadLatestAlert() {
        viewModelScope.launch {

            isLoading = true
            errorMessage = null

            try {
                val response =
                    RetrofitInstance.api.getVulnerabilities()

                latestAlert =
                    response.vulnerabilities.firstOrNull()

            } catch (e: Exception) {

                errorMessage =
                    "Unable to load cybersecurity alert"

            } finally {

                isLoading = false
            }
        }
    }
}