package com.neoscoder.signora.sync

import com.neoscoder.signora.core.model.Content
import com.neoscoder.signora.core.model.ContentType
import com.neoscoder.signora.core.model.DeviceCommand
import com.neoscoder.signora.core.model.DownloadStatus
import com.neoscoder.signora.core.model.MediaFile
import com.neoscoder.signora.core.model.PendingCommand
import com.neoscoder.signora.core.model.Playlist
import com.neoscoder.signora.core.model.PlaylistItem
import com.neoscoder.signora.core.model.Schedule
import com.neoscoder.signora.core.model.ScheduleType
import com.neoscoder.signora.core.network.dto.CommandDto
import com.neoscoder.signora.core.network.dto.ContentDto
import com.neoscoder.signora.core.network.dto.MediaFileDto
import com.neoscoder.signora.core.network.dto.PlaylistDto
import com.neoscoder.signora.core.network.dto.ScheduleDto

fun ContentDto.toDomain() = Content(
    id = id,
    name = name,
    type = ContentType.valueOf(type),
    mediaFileId = mediaFileId,
    durationOverrideMillis = durationOverrideMillis,
    version = version,
    updatedAt = updatedAt,
)

/**
 * Remote metadata never knows local download state — [existing] (if any)
 * decides whether this stays as-is (`version` unchanged: keep the already
 * downloaded file) or needs a fresh download (new/changed: reset to PENDING).
 */
fun MediaFileDto.toDomainMerged(existing: MediaFile?): MediaFile {
    val unchanged = existing != null && existing.version == version
    return MediaFile(
        id = id,
        remoteUrl = url,
        localPath = if (unchanged) existing?.localPath else null,
        version = version,
        checksum = checksum,
        sizeBytes = sizeBytes,
        downloadStatus = if (unchanged) existing!!.downloadStatus else DownloadStatus.PENDING,
        lastUpdatedAt = updatedAt,
    )
}

fun PlaylistDto.toDomain() = Playlist(
    id = id,
    name = name,
    repeat = repeat,
    updatedAt = updatedAt,
    items = items.map { item ->
        PlaylistItem(
            id = item.id,
            playlistId = id,
            contentId = item.contentId,
            position = item.position,
            durationOverrideMillis = item.durationOverrideMillis,
            enabled = item.enabled,
        )
    },
)

fun CommandDto.toDomain() = PendingCommand(
    id = id,
    type = DeviceCommand.valueOf(type),
    issuedAt = issuedAt,
)

fun ScheduleDto.toDomain() = Schedule(
    id = id,
    name = name,
    type = ScheduleType.valueOf(type),
    startMinuteOfDay = startMinuteOfDay,
    endMinuteOfDay = endMinuteOfDay,
    playlistId = playlistId,
    daysOfWeekMask = daysOfWeekMask,
    enabled = enabled,
)
