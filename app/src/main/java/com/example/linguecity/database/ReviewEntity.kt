package com.example.linguecity.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mission_reviews")
data class ReviewEntity(
    @PrimaryKey val missionId: String,
    val grade: String,
    val reportText: String,
    val totalCoinsEarned: Int,
    val timestamp: Long = System.currentTimeMillis()
)
