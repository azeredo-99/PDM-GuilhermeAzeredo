package com.example.taskmanager.ui.login

import android.content.ContentValues.TAG
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import android.util.Log

data class LoginState(
    var email: String? = null,
    var password: String? = null,
    var error: String? = null,
    var isLoading: Boolean = false
)

class LoginViewModel : ViewModel() {

    var uiState = mutableStateOf(LoginState())
        private set

    private var auth: FirebaseAuth = Firebase.auth

    fun updateEmail(email: String) {
        uiState.value = uiState.value.copy(email = email)
    }

    fun updatePassword(password: String) {
        uiState.value = uiState.value.copy(password = password)
    }

    fun login(onLoginSuccess: () -> Unit) {
        uiState.value = uiState.value.copy(isLoading = true)

        if (uiState.value.email.isNullOrEmpty()) {
            uiState.value = uiState.value.copy(
                isLoading = false,
                error = "Email is required"
            )
            return
        }

        if (uiState.value.password.isNullOrEmpty()) {
            uiState.value = uiState.value.copy(
                isLoading = false,
                error = "Password is required"
            )
            return
        }

        auth.signInWithEmailAndPassword(
            uiState.value.email!!,
            uiState.value.password!!
        ).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Log.d(TAG, "signInWithEmail:success")
                uiState.value = uiState.value.copy(
                    isLoading = false,
                    error = null
                )
                onLoginSuccess()
            } else {
                Log.w(TAG, "signInWithEmail:failure", task.exception)
                uiState.value = uiState.value.copy(
                    isLoading = false,
                    error = "Wrong password or no internet connection"
                )
            }
        }
    }
}
