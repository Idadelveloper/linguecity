package com.example.linguecity.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val userId: String,
    val name: String,
    val email: String,
    val currentCity: String? = null,
    val targetLanguage: String? = null,
    val userGoal: String? = null,
    val difficultyLevel: String? = null,
    val walletBalance: Int = 100,
    val totalXp: Int = 0
)
