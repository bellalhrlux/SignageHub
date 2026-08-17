package com.neoscoder.signora.core.model.repository

import com.neoscoder.signora.core.model.Schedule
import kotlinx.coroutines.flow.Flow

interface ScheduleRepository {
    fun observeSchedules(): Flow<List<Schedule>>
    suspend fun upsertSchedule(schedule: Schedule)

    /** Removes any locally-stored schedule not in [keepIds]. */
    suspend fun pruneExcept(keepIds: Set<String>)
}
