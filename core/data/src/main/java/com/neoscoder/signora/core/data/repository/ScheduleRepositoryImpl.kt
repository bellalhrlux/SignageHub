package com.neoscoder.signora.core.data.repository

import com.neoscoder.signora.core.data.mapper.toDomain
import com.neoscoder.signora.core.data.mapper.toEntity
import com.neoscoder.signora.core.database.dao.ScheduleDao
import com.neoscoder.signora.core.model.Schedule
import com.neoscoder.signora.core.model.repository.ScheduleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ScheduleRepositoryImpl @Inject constructor(
    private val scheduleDao: ScheduleDao,
) : ScheduleRepository {
    override fun observeSchedules(): Flow<List<Schedule>> =
        scheduleDao.observeAll().map { list -> list.map { it.toDomain() } }

    override suspend fun upsertSchedule(schedule: Schedule) {
        scheduleDao.upsert(schedule.toEntity())
    }

    override suspend fun pruneExcept(keepIds: Set<String>) {
        scheduleDao.deleteNotIn(keepIds)
    }
}
