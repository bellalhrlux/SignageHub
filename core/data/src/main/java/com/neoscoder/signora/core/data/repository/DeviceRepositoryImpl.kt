package com.neoscoder.signora.core.data.repository

import com.neoscoder.signora.core.data.mapper.toDomain
import com.neoscoder.signora.core.data.mapper.toEntity
import com.neoscoder.signora.core.database.dao.DeviceDao
import com.neoscoder.signora.core.model.Device
import com.neoscoder.signora.core.model.repository.DeviceRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class DeviceRepositoryImpl @Inject constructor(
    private val deviceDao: DeviceDao,
) : DeviceRepository {
    override fun observeDevice(): Flow<Device?> =
        deviceDao.observeDevice().map { it?.toDomain() }

    override suspend fun saveDevice(device: Device) {
        deviceDao.upsert(device.toEntity())
    }
}
