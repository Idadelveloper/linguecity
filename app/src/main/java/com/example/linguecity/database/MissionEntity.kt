package com.example.linguecity.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "missions")
data class MissionEntity(
    @PrimaryKey val missionId: String,
    val userId: String,
    val title: String,
    val description: String,
    val city: String,
    val state: MissionState = MissionState.NOT_STARTED,
    val generatedAt: Long = System.currentTimeMillis(),
    val isArchived: Boolean = false
)

enum class MissionState { NOT_STARTED, IN_PROGRESS, COMPLETED, ARCHIVED }
