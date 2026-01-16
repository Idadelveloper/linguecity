package com.example.linguecity.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.toObject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

data class UserProfile(
    val name: String = "",
    val email: String = "",
    val city: String? = null,
    val level: String? = null,
    val goal: String? = null,
    val profileDefined: Boolean = false
)

data class AuthUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val isAuthenticated: Boolean = false,
    val userProfile: UserProfile? = null,
    val startDestination: String? = null,
    val error: String? = null,
    val isLoading: Boolean = true
)

class AuthViewModel : ViewModel() {

    private val _auth = FirebaseAuth.getInstance()
    private val _firestore = FirebaseFirestore.getInstance()

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState = _uiState.asStateFlow()

    init {
        checkCurrentUserState()
    }

    private fun checkCurrentUserState() {
        viewModelScope.launch {
            val currentUser = _auth.currentUser
            if (currentUser == null) {
                _uiState.value = _uiState.value.copy(startDestination = "auth/true", isLoading = false)
            } else {
                try {
                    val userProfile = _firestore.collection("users").document(currentUser.uid).get().await().toObject<UserProfile>()
                    _uiState.value = _uiState.value.copy(isAuthenticated = true, userProfile = userProfile)

                    val destination = when {
                        userProfile?.city == null -> "destination_select"
                        !userProfile.profileDefined -> "define_profile"
                        else -> "home"
                    }
                    _uiState.value = _uiState.value.copy(startDestination = destination, isLoading = false)
                } catch (e: Exception) {
                    _uiState.value = _uiState.value.copy(error = e.message, isLoading = false, startDestination = "auth/true")
                }
            }
        }
    }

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
        viewModelScope.launch {
            try {
                val result = _auth.createUserWithEmailAndPassword(_uiState.value.email, _uiState.value.password).await()
                val user = UserProfile(name = _uiState.value.name, email = _uiState.value.email)
                _firestore.collection("users").document(result.user!!.uid).set(user).await()
                _uiState.value = _uiState.value.copy(isAuthenticated = true, userProfile = user, error = null)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message)
            }
        }
    }

    fun signIn() {
        if (_uiState.value.email.isBlank() || _uiState.value.password.isBlank()) {
            _uiState.value = _uiState.value.copy(error = "All fields are required.")
            return
        }
        viewModelScope.launch {
            try {
                val result = _auth.signInWithEmailAndPassword(_uiState.value.email, _uiState.value.password).await()
                val userProfile = _firestore.collection("users").document(result.user!!.uid).get().await().toObject<UserProfile>()
                _uiState.value = _uiState.value.copy(isAuthenticated = true, userProfile = userProfile, error = null)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message)
            }
        }
    }

    fun saveCity(cityName: String) {
        val userId = _auth.currentUser?.uid ?: return
        viewModelScope.launch {
            try {
                _firestore.collection("users").document(userId).update("city", cityName).await()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message)
            }
        }
    }

    fun saveProfile(level: String, goal: String) {
        val userId = _auth.currentUser?.uid ?: return
        viewModelScope.launch {
            try {
                val updates = mapOf(
                    "level" to level,
                    "goal" to goal,
                    "profileDefined" to true
                )
                _firestore.collection("users").document(userId).update(updates).await()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message)
            }
        }
    }
}