package com.example.linguecity.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface MissionDao {
    @Query("SELECT * FROM missions WHERE userId = :userId AND isArchived = 0 ORDER BY generatedAt DESC LIMIT 1")
    suspend fun getActiveMissionWithChallenges(userId: String): MissionWithChallenges?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMission(mission: MissionEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChallenges(challenges: List<ChallengeEntity>)

    @Query("UPDATE missions SET state = :newState WHERE missionId = :missionId")
    suspend fun updateMissionState(missionId: String, newState: MissionState)

    @Query("UPDATE challenges SET state = :newState WHERE challengeId = :challengeId")
    suspend fun updateChallengeState(challengeId: String, newState: ChallengeState)
}
