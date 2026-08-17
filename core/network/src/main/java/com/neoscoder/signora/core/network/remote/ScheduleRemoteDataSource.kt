package com.neoscoder.signora.core.network.remote

import com.neoscoder.signora.core.model.AppResult
import com.neoscoder.signora.core.network.dto.ScheduleDto

interface ScheduleRemoteDataSource {
    suspend fun getSchedules(): AppResult<List<ScheduleDto>>
}
