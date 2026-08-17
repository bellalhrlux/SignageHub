package com.neoscoder.signora.core.network.fake

import com.neoscoder.signora.core.network.dto.CommandDto
import com.neoscoder.signora.core.network.dto.ContentDto
import com.neoscoder.signora.core.network.dto.ContentVersionDto
import com.neoscoder.signora.core.network.dto.MediaFileDto
import com.neoscoder.signora.core.network.dto.PlaylistDto
import com.neoscoder.signora.core.network.dto.PlaylistItemDto
import com.neoscoder.signora.core.network.dto.ScheduleDto
import kotlinx.coroutines.delay
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.atomic.AtomicInteger
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.random.Random

/**
 * Single in-memory source of truth for every Fake*RemoteDataSource — per the
 * spec, fake data must be centralized, not scattered. Simulates a real
 * backend: artificial latency, and (deterministically, so it's testable)
 * occasional errors and a content version bump over time.
 */
@Singleton
class FakeBackendData @Inject constructor() {

    private val manifestPollCount = AtomicInteger(0)
    private val deviceCallCount = AtomicInteger(0)
    private val heartbeatCount = AtomicInteger(0)
    private val pendingCommands = CopyOnWriteArrayList<CommandDto>()

    /** content-menu's version advances every [VERSION_BUMP_EVERY] manifest polls. */
    private val menuVersion: Int
        get() = 1 + (manifestPollCount.get() / VERSION_BUMP_EVERY)

    suspend fun simulateLatency() {
        delay(Random.nextLong(LATENCY_MIN_MS, LATENCY_MAX_MS))
    }

    /** Deterministic, testable "auth/network flakiness" for device endpoints. */
    fun nextDeviceCallError(): DeviceCallError? {
        val n = deviceCallCount.incrementAndGet()
        return when {
            n % UNAUTHORIZED_EVERY == 0 -> DeviceCallError.UNAUTHORIZED
            n % NETWORK_ERROR_EVERY == 0 -> DeviceCallError.NETWORK
            else -> null
        }
    }

    enum class DeviceCallError { UNAUTHORIZED, NETWORK }

    /**
     * Simulates the backend occasionally issuing a remote command, so
     * heartbeat polling actually exercises command dispatch rather than
     * always returning an empty list. Deterministic (same modulo-counter
     * style as [nextDeviceCallError]): issues one `SYNC_NOW` every
     * [COMMAND_ISSUE_EVERY] heartbeats, but never piles up a second one while
     * the first is still unacknowledged.
     */
    fun heartbeatCommands(): List<CommandDto> {
        val n = heartbeatCount.incrementAndGet()
        if (pendingCommands.isEmpty() && n % COMMAND_ISSUE_EVERY == 0) {
            pendingCommands.add(CommandDto(id = "cmd-$n", type = "SYNC_NOW", issuedAt = 0))
        }
        return pendingCommands.toList()
    }

    fun acknowledgeCommand(commandId: String) {
        pendingCommands.removeAll { it.id == commandId }
    }

    // Real, reachable, freely-licensed sample videos (a fake CDN domain never
    // resolves, so PlayableItemsResolver silently drops anything backed by
    // one — the point here is to actually exercise the download path).
    // version = 2 (was 1, fake-CDN placeholder): already-registered devices
    // only redownload when the manifest version changes (see SyncDiff /
    // DtoMappers.toDomainMerged) — without the bump, a device that already
    // synced against the old dead URL would never pick up this fix.
    fun mediaFiles(): List<MediaFileDto> = listOf(
        MediaFileDto("media-welcome", "https://interactive-examples.mdn.mozilla.net/media/cc0-videos/flower.mp4", 2, null, 1_128_375, "video/mp4", 0),
        MediaFileDto("media-promo", "asset:///sample_media/promo.png", 1, PROMO_CHECKSUM, 800_000, "image/png", 0),
        MediaFileDto("media-offer", "https://samplelib.com/mp4/sample-5s.mp4", 2, null, 2_848_208, "video/mp4", 0),
        MediaFileDto("media-menu", "asset:///sample_media/menu_v1.jpg", menuVersion, MENU_CHECKSUM, 750_000, "image/jpg", 0),
    )

    fun content(): List<ContentDto> = listOf(
        ContentDto("content-welcome", "Welcome", "VIDEO", "media-welcome", null, 2, 0),
        ContentDto("content-promo", "Promo", "IMAGE", "media-promo", 5_000, 1, 0),
        ContentDto("content-offer", "Offer", "VIDEO", "media-offer", null, 2, 0),
        ContentDto("content-menu", "Menu", "IMAGE", "media-menu", 5_000, menuVersion, 0),
    )

    fun playlists(): List<PlaylistDto> = listOf(
        PlaylistDto(
            id = "playlist-default",
            name = "Default Playlist",
            repeat = true,
            updatedAt = 0,
            items = listOf(
                PlaylistItemDto("item-1", "content-welcome", 0, null, true),
                PlaylistItemDto("item-2", "content-promo", 1, null, true),
                PlaylistItemDto("item-3", "content-offer", 2, null, true),
                PlaylistItemDto("item-4", "content-menu", 3, null, true),
            ),
        ),
    )

    fun schedules(): List<ScheduleDto> = listOf(
        ScheduleDto("schedule-default", "All Day", "DAILY", 0, 24 * 60, "playlist-default", null, true),
    )

    /** Polling the manifest is what advances the fake backend's simulated state. */
    fun pollManifest(): List<ContentVersionDto> {
        manifestPollCount.incrementAndGet()
        return content().map { ContentVersionDto(it.id, it.version, mediaFiles().first { m -> m.id == it.mediaFileId }.checksum) }
    }

    companion object {
        private const val LATENCY_MIN_MS = 150L
        private const val LATENCY_MAX_MS = 500L
        private const val VERSION_BUMP_EVERY = 3
        private const val UNAUTHORIZED_EVERY = 4
        private const val NETWORK_ERROR_EVERY = 5
        private const val COMMAND_ISSUE_EVERY = 4
        const val PROMO_CHECKSUM = "sha256:4f4d043232787e9def035e9b4759d871d40b7c28d91ad126e7eb1aa535afe258"
        const val MENU_CHECKSUM = "sha256:863f95f5049897d16d69bee9c5f8465f65c2750a156cf70107e0e28b58b33edc"
    }
}
