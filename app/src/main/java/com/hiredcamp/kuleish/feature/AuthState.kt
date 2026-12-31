package com.hiredcamp.kuleish.feature

sealed interface AuthState {
    data object Loading : AuthState
    data class SignedIn(val uid: String) : AuthState
    data class Error(val message: String) : AuthState
}