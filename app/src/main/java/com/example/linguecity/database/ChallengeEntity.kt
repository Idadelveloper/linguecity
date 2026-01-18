package com.example.linguecity.database

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "challenges",
    foreignKeys = [ForeignKey(entity = MissionEntity::class, parentColumns = ["missionId"], childColumns = ["missionId"], onDelete = ForeignKey.CASCADE)]
)

data class ChallengeEntity(
    @PrimaryKey val challengeId: String,
    val missionId: String,
    val orderIndex: Int,
    val title: String,
    val goal: String,
    val locationName: String,
    val latitude: Double,
    val longitude: Double,
    val npcPersona: String,
    val maxReward: Int,
    val state: ChallengeState = ChallengeState.LOCKED
)

enum class ChallengeState { LOCKED, ACTIVE, COMPLETED }
