package com.neoscoder.signora.feature.onboarding.domain

import com.neoscoder.signora.core.device.DeviceInfoProvider
import com.neoscoder.signora.core.model.AppResult
import com.neoscoder.signora.core.model.Device
import com.neoscoder.signora.core.model.DeviceStatus
import com.neoscoder.signora.core.model.repository.DeviceRepository
import com.neoscoder.signora.core.network.dto.DeviceRegisterRequestDto
import com.neoscoder.signora.core.network.remote.DeviceRemoteDataSource
import com.neoscoder.signora.core.security.DeviceIdentityStore
import javax.inject.Inject

/**
 * The one place a feature module talks to the remote layer directly —
 * registration has no repository-mediated equivalent, unlike content/
 * playlists/schedules (which flow through SyncEngine instead).
 */
class RegisterDeviceUseCase @Inject constructor(
    private val deviceRemoteDataSource: DeviceRemoteDataSource,
    private val deviceRepository: DeviceRepository,
    private val deviceIdentityStore: DeviceIdentityStore,
    private val deviceInfoProvider: DeviceInfoProvider,
) {
    suspend operator fun invoke(pairingCode: String): AppResult<Unit> {
        val request = DeviceRegisterRequestDto(
            pairingCode = pairingCode,
            deviceModel = deviceInfoProvider.model,
            installationId = deviceIdentityStore.getOrCreateInstallationId(),
        )

        return when (val result = deviceRemoteDataSource.register(request)) {
            is AppResult.Success -> {
                val response = result.data
                deviceRepository.saveDevice(
                    Device(
                        id = response.id,
                        organizationId = response.organizationId,
                        name = response.name,
                        status = DeviceStatus.REGISTERED,
                        registeredAt = response.registeredAt,
                        lastSyncAt = null,
                    ),
                )
                response.authToken?.let { deviceIdentityStore.saveAuthToken(it) }
                AppResult.Success(Unit)
            }
            is AppResult.Error -> result
        }
    }
}
