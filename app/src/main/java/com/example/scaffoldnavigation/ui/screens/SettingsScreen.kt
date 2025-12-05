package com.example.scaffoldnavigation.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.scaffoldnavigation.ui.components.TopBar

@Composable
fun SettingsScreen(navController: NavController) {
    Scaffold(
        topBar = { TopBar("Settings", navController) },
    ) { innerPadding ->
        Text(
            text = "Settings screen", modifier = Modifier.padding(innerPadding)
        )
    }
}