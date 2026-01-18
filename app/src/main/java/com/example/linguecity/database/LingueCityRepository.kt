package com.example.linguecity.database

import android.content.Context
import androidx.room.Room

class LingueCityRepository(context: Context) {

    private val database = Room.databaseBuilder(
        context.applicationContext,
        AppDatabase::class.java, "linguecity-db"
    ).build()

    private val userDao = database.userDao()
    private val missionDao = database.missionDao()

    suspend fun getUser(userId: String): UserEntity? = userDao.getUser(userId)

    suspend fun insertUser(user: UserEntity) = userDao.insertUser(user)

    suspend fun updateUser(user: UserEntity) = userDao.updateUser(user)

    suspend fun getActiveMission(userId: String): MissionWithChallenges? = missionDao.getActiveMissionWithChallenges(userId)

    suspend fun insertMission(mission: MissionEntity, challenges: List<ChallengeEntity>) {
        missionDao.insertMission(mission)
        missionDao.insertChallenges(challenges)
    }

    suspend fun updateMissionState(missionId: String, newState: MissionState) {
        missionDao.updateMissionState(missionId, newState)
    }

    suspend fun updateChallengeState(challengeId: String, newState: ChallengeState) {
        missionDao.updateChallengeState(challengeId, newState)
    }
}