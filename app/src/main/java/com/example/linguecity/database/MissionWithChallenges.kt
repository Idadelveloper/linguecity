package com.example.linguecity.database

import androidx.room.Embedded
import androidx.room.Relation

data class MissionWithChallenges(
    @Embedded val mission: MissionEntity,
    @Relation(
        parentColumn = "missionId",
        entityColumn = "missionId"
    )
    val challenges: List<ChallengeEntity>,
    @Relation(
        parentColumn = "missionId",
        entityColumn = "missionId"
    )
    val review: ReviewEntity?
)
