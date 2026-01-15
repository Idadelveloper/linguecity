package com.example.linguecity.ui

import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class AuthViewModel : ViewModel() {

    private val _auth = FirebaseAuth.getInstance()
    private val _firestore = FirebaseFirestore.getInstance()

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState = _uiState.asStateFlow()

    fun onNameChange(name: String) {
        _uiState.value = _uiState.value.copy(name = name)
    }

    fun onEmailChange(email: String) {
        _uiState.value = _uiState.value.copy(email = email)
    }

    fun onPasswordChange(password: String) {
        _uiState.value = _uiState.value.copy(password = password)
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    fun signUp() {
        if (_uiState.value.name.isBlank() || _uiState.value.email.isBlank() || _uiState.value.password.isBlank()) {
            _uiState.value = _uiState.value.copy(error = "All fields are required.")
            return
        }

        _auth.createUserWithEmailAndPassword(_uiState.value.email, _uiState.value.password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val user = hashMapOf(
                        "name" to _uiState.value.name,
                        "email" to _uiState.value.email
                    )
                    _firestore.collection("users").document(task.result?.user?.uid ?: "").set(user)
                        .addOnSuccessListener {
                            _uiState.value = _uiState.value.copy(isAuthenticated = true, error = null)
                        }
                        .addOnFailureListener { e ->
                            _uiState.value = _uiState.value.copy(error = e.message)
                        }
                } else {
                    _uiState.value = _uiState.value.copy(error = task.exception?.message)
                }
            }
    }

    fun signIn() {
        if (_uiState.value.email.isBlank() || _uiState.value.password.isBlank()) {
            _uiState.value = _uiState.value.copy(error = "All fields are required.")
            return
        }

        _auth.signInWithEmailAndPassword(_uiState.value.email, _uiState.value.password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    _uiState.value = _uiState.value.copy(isAuthenticated = true, error = null)
                } else {
                    _uiState.value = _uiState.value.copy(error = task.exception?.message)
                }
            }
    }
}

data class AuthUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val isAuthenticated: Boolean = false,
    val error: String? = null
)
