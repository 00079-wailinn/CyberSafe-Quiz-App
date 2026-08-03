package com.example.cybersafequiz.navigation

sealed class Screen(val route: String) {

    object Home : Screen("home")

    object Quiz : Screen("quiz")

    object Statistics : Screen("statistics")

    object Settings : Screen("settings")
}

