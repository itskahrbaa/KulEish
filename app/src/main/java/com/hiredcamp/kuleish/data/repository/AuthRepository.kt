package com.hiredcamp.kuleish.data.repository

import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.tasks.await

class AuthRepository(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
) {
    suspend fun signInAsGuest(): String {
        val user = auth.currentUser
            ?: auth.signInAnonymously().await().user!!
        return user.uid
    }
}