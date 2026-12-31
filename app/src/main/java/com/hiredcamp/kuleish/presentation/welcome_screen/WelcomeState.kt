package com.hiredcamp.kuleish.presentation.welcome_screen

sealed interface WelcomeState {
    data object Loading : WelcomeState
    data class SignedIn(val uid: String) : WelcomeState
    data class Error(val message: String) : WelcomeState
}