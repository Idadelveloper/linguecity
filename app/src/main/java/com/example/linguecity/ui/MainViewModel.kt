package com.example.linguecity.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.linguecity.database.ChallengeEntity
import com.example.linguecity.database.ChallengeState
import com.example.linguecity.database.LingueCityRepository
import com.example.linguecity.database.MissionEntity
import com.example.linguecity.database.MissionState
import com.example.linguecity.database.MissionWithChallenges
import com.example.linguecity.database.UserEntity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.toObject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

data class MainUiState(
    val isLoading: Boolean = true,
    val startDestination: String? = null,
    val currentUser: UserEntity? = null,
    val activeMission: MissionWithChallenges? = null,
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val error: String? = null
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = LingueCityRepository(application)
    private val _auth = FirebaseAuth.getInstance()
    private val _firestore = FirebaseFirestore.getInstance()

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState = _uiState.asStateFlow()

    init {
        checkCurrentUserState()
    }

    private fun checkCurrentUserState() {
        _uiState.value = MainUiState(isLoading = true)
        viewModelScope.launch {
            val firebaseUser = _auth.currentUser
            if (firebaseUser == null) {
                _uiState.value = MainUiState(isLoading = false, startDestination = "auth/true")
                return@launch
            }

            var user = repository.getUser(firebaseUser.uid)
            if (user == null) {
                // This case is unlikely if sign-up is correct, but good to handle
                user = UserEntity(userId = firebaseUser.uid, name = firebaseUser.displayName ?: "Agent", email = firebaseUser.email ?: "")
                repository.insertUser(user)
            }

            val mission = repository.getActiveMission(firebaseUser.uid)
            val destination = when {
                user.currentCity == null -> "destination_select"
                user.userGoal == null -> "define_profile"
                else -> "home"
            }

            _uiState.value = MainUiState(
                isLoading = false,
                startDestination = destination,
                currentUser = user,
                activeMission = mission
            )
        }
    }

    fun onNameChange(name: String) {
        _uiState.update { it.copy(name = name) }
    }

    fun onEmailChange(email: String) {
        _uiState.update { it.copy(email = email) }
    }

    fun onPasswordChange(password: String) {
        _uiState.update { it.copy(password = password) }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }

    fun signUp() {
        val name = _uiState.value.name
        val email = _uiState.value.email
        val password = _uiState.value.password

        if (name.isBlank() || email.isBlank() || password.isBlank()) {
            _uiState.update { it.copy(error = "All fields are required.") }
            return
        }

        viewModelScope.launch {
            try {
                val result = _auth.createUserWithEmailAndPassword(email, password).await()
                val newUser = UserEntity(userId = result.user!!.uid, name = name, email = email)
                repository.insertUser(newUser)
                _firestore.collection("users").document(newUser.userId).set(newUser).await()
                checkCurrentUserState() // Re-check state to navigate correctly
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message) }
            }
        }
    }

    fun signIn() {
        val email = _uiState.value.email
        val password = _uiState.value.password

        if (email.isBlank() || password.isBlank()) {
            _uiState.update { it.copy(error = "All fields are required.") }
            return
        }

        viewModelScope.launch {
            try {
                _auth.signInWithEmailAndPassword(email, password).await()
                checkCurrentUserState() // Re-check state to navigate correctly
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message) }
            }
        }
    }

    fun saveCity(cityName: String) {
        val user = _uiState.value.currentUser ?: return
        val updatedUser = user.copy(currentCity = cityName, targetLanguage = getLanguageForCity(cityName))
        viewModelScope.launch {
            repository.updateUser(updatedUser)
            _firestore.collection("users").document(user.userId).set(updatedUser).await()
            _uiState.update { it.copy(currentUser = updatedUser) }
        }
    }

    fun saveProfile(level: String, goal: String) {
        val user = _uiState.value.currentUser ?: return
        val updatedUser = user.copy(difficultyLevel = level, userGoal = goal)
        viewModelScope.launch {
            repository.updateUser(updatedUser)
            _firestore.collection("users").document(user.userId).set(updatedUser).await()
            _uiState.update { it.copy(currentUser = updatedUser) }
        }
    }

    fun generateNewMission() {
        val user = _uiState.value.currentUser ?: return
        viewModelScope.launch {
            val missionId = "mission_${System.currentTimeMillis()}"
            val newMission = MissionEntity(
                missionId = missionId,
                userId = user.userId,
                title = "THE PARISIAN NOMAD",
                description = "Goal: Navigate the city and secure survival essentials.",
                city = user.currentCity ?: "Paris"
            )
            val challenges = listOf(
                ChallengeEntity(challengeId = "challenge_1", missionId = missionId, orderIndex = 0, title = "Le Petit Boulangerie", goal = "Negotiate a breakfast order", locationName = "Le Petit Boulangerie", latitude = 48.8566, longitude = 2.3522, npcPersona = "Baker", maxReward = 150, state = ChallengeState.ACTIVE),
                ChallengeEntity(challengeId = "challenge_2", missionId = missionId, orderIndex = 1, title = "Metro: Bastille", goal = "Purchase a multi-day transit pass", locationName = "Bastille Station", latitude = 48.8533, longitude = 2.3693, npcPersona = "Ticket Agent", maxReward = 200, state = ChallengeState.LOCKED),
                ChallengeEntity(challengeId = "challenge_3", missionId = missionId, orderIndex = 2, title = "L’Appel Uber", goal = "Successfully call a ride-share", locationName = "Anywhere", latitude = 48.8584, longitude = 2.2945, npcPersona = "Driver", maxReward = 250, state = ChallengeState.LOCKED)
            )
            repository.insertMission(newMission, challenges)
            val missionWithChallenges = MissionWithChallenges(newMission, challenges, null)
            _uiState.update { it.copy(activeMission = missionWithChallenges) }
        }
    }
    
    fun updateMissionState(missionId: String, newState: MissionState) {
        viewModelScope.launch {
            repository.updateMissionState(missionId, newState)
            val updatedMission = repository.getActiveMission(_uiState.value.currentUser!!.userId)
            _uiState.update { it.copy(activeMission = updatedMission) }
        }
    }
    
    fun updateChallengeState(challengeId: String, newState: ChallengeState) {
        viewModelScope.launch {
            repository.updateChallengeState(challengeId, newState)
            val updatedMission = repository.getActiveMission(_uiState.value.currentUser!!.userId)
            _uiState.update { it.copy(activeMission = updatedMission) }
        }
    }

    private fun getLanguageForCity(city: String): String {
        return when (city) {
            "Paris", "Yaoundé" -> "French"
            "Madrid" -> "Spanish"
            else -> "Unknown"
        }
    }
}