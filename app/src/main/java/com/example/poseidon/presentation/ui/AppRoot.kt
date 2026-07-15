package com.example.poseidon.presentation.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.example.poseidon.navigation.AppNavigation

@Composable
fun AppRoot() {
    val navController = rememberNavController()
    AppNavigation(navController)
}