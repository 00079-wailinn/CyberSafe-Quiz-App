package com.example.cybersafequiz.data.api

data class CisaResponse(
    val vulnerabilities: List<CisaVulnerability>
)

data class CisaVulnerability(
    val cveID: String,
    val vendorProject: String,
    val product: String,
    val vulnerabilityName: String,
    val shortDescription: String,
    val dateAdded: String
)
