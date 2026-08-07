package com.example.cybersafequiz.data.api

import retrofit2.http.GET

interface CisaApiService {

    @GET("sites/default/files/feeds/known_exploited_vulnerabilities.json")
    suspend fun getVulnerabilities(): CisaResponse
}
