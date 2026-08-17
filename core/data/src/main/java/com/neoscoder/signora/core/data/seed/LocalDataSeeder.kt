package com.neoscoder.signora.core.data.seed

import com.neoscoder.signora.core.model.AppConfig
import com.neoscoder.signora.core.model.repository.AppConfigRepository
import javax.inject.Inject

/**
 * Bootstraps the one piece of local state that isn't sourced from anywhere
 * else: a default [AppConfig]. Device registration is real as of Phase 5
 * (`feature:onboarding`'s `RegisterDeviceUseCase`) — this no longer seeds a
 * stand-in `Device`; an unregistered device is the honest starting state.
 * Content/media/playlists/schedules haven't been seeded here since Phase 4
 * (they come from `SyncEngine`).
 */
class LocalDataSeeder @Inject constructor(
    private val appConfigRepository: AppConfigRepository,
) {
    suspend fun ensureDefaults() {
        appConfigRepository.updateConfig(
            AppConfig(minSyncIntervalMinutes = 15, heartbeatIntervalMinutes = 5, updatedAt = 0),
        )
    }
}
