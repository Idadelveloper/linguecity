package com.example.linguecity.database

import androidx.room.TypeConverter

object Converters {
    @TypeConverter
    fun fromMissionState(value: MissionState): String {
        return value.name
    }

    @TypeConverter
    fun toMissionState(value: String): MissionState {
        return enumValueOf(value)
    }

    @TypeConverter
    fun fromChallengeState(value: ChallengeState): String {
        return value.name
    }

    @TypeConverter
    fun toChallengeState(value: String): ChallengeState {
        return enumValueOf(value)
    }
}
