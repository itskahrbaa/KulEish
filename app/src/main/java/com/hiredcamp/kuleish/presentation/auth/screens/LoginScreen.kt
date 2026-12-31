package com.hiredcamp.kuleish.presentation.auth.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun LoginScreen(
    onBack: () -> Unit,
    onRegister: () -> Unit,
    onSignedIn: () -> Unit,
) {
    Text("Login Screen")
}