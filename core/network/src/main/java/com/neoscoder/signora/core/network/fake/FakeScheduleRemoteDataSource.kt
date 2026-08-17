package com.neoscoder.signora.core.network.fake

import com.neoscoder.signora.core.model.AppResult
import com.neoscoder.signora.core.network.dto.ScheduleDto
import com.neoscoder.signora.core.network.remote.ScheduleRemoteDataSource
import javax.inject.Inject

class FakeScheduleRemoteDataSource @Inject constructor(
    private val backend: FakeBackendData,
) : ScheduleRemoteDataSource {
    override suspend fun getSchedules(): AppResult<List<ScheduleDto>> {
        backend.simulateLatency()
        return AppResult.Success(backend.schedules())
    }
}
