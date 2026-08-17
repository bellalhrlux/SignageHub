package com.neoscoder.signora.core.model.repository

import com.neoscoder.signora.core.model.Device
import kotlinx.coroutines.flow.Flow

interface DeviceRepository {
    fun observeDevice(): Flow<Device?>
    suspend fun saveDevice(device: Device)
}
