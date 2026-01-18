package com.example.linguecity.database

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "lessons",
    foreignKeys = [ForeignKey(entity = ChallengeEntity::class, parentColumns = ["challengeId"], childColumns = ["challengeId"], onDelete = ForeignKey.CASCADE)]
)

data class LessonEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val challengeId: String,
    val title: String,
    val contentJson: String,
    val isCompleted: Boolean = false
)
