package com.neoscoder.signora.core.data.mapper

import com.neoscoder.signora.core.database.entity.AppConfigEntity
import com.neoscoder.signora.core.database.entity.ContentEntity
import com.neoscoder.signora.core.database.entity.DeviceEntity
import com.neoscoder.signora.core.database.entity.MediaFileEntity
import com.neoscoder.signora.core.database.entity.PlaylistEntity
import com.neoscoder.signora.core.database.entity.PlaylistItemEntity
import com.neoscoder.signora.core.database.entity.ScheduleEntity
import com.neoscoder.signora.core.database.entity.SyncJobEntity
import com.neoscoder.signora.core.database.relation.PlaylistWithItemsEntity
import com.neoscoder.signora.core.model.AppConfig
import com.neoscoder.signora.core.model.Content
import com.neoscoder.signora.core.model.Device
import com.neoscoder.signora.core.model.MediaFile
import com.neoscoder.signora.core.model.Playlist
import com.neoscoder.signora.core.model.PlaylistItem
import com.neoscoder.signora.core.model.Schedule
import com.neoscoder.signora.core.model.SyncJob

fun DeviceEntity.toDomain() = Device(
    id = id,
    organizationId = organizationId,
    name = name,
    status = status,
    registeredAt = registeredAt,
    lastSyncAt = lastSyncAt,
)

fun Device.toEntity() = DeviceEntity(
    id = id,
    organizationId = organizationId,
    name = name,
    status = status,
    registeredAt = registeredAt,
    lastSyncAt = lastSyncAt,
)

fun MediaFileEntity.toDomain() = MediaFile(
    id = id,
    remoteUrl = remoteUrl,
    localPath = localPath,
    version = version,
    checksum = checksum,
    sizeBytes = sizeBytes,
    downloadStatus = downloadStatus,
    lastUpdatedAt = lastUpdatedAt,
)

fun MediaFile.toEntity() = MediaFileEntity(
    id = id,
    remoteUrl = remoteUrl,
    localPath = localPath,
    version = version,
    checksum = checksum,
    sizeBytes = sizeBytes,
    downloadStatus = downloadStatus,
    lastUpdatedAt = lastUpdatedAt,
)

fun ContentEntity.toDomain() = Content(
    id = id,
    name = name,
    type = type,
    mediaFileId = mediaFileId,
    durationOverrideMillis = durationOverrideMillis,
    version = version,
    updatedAt = updatedAt,
)

fun Content.toEntity() = ContentEntity(
    id = id,
    name = name,
    type = type,
    mediaFileId = mediaFileId,
    durationOverrideMillis = durationOverrideMillis,
    version = version,
    updatedAt = updatedAt,
)

fun PlaylistItemEntity.toDomain() = PlaylistItem(
    id = id,
    playlistId = playlistId,
    contentId = contentId,
    position = position,
    durationOverrideMillis = durationOverrideMillis,
    enabled = enabled,
)

fun PlaylistItem.toEntity() = PlaylistItemEntity(
    id = id,
    playlistId = playlistId,
    contentId = contentId,
    position = position,
    durationOverrideMillis = durationOverrideMillis,
    enabled = enabled,
)

fun PlaylistWithItemsEntity.toDomain() = Playlist(
    id = playlist.id,
    name = playlist.name,
    repeat = playlist.repeat,
    updatedAt = playlist.updatedAt,
    items = items.sortedBy { it.position }.map { it.toDomain() },
)

fun Playlist.toEntity() = PlaylistEntity(
    id = id,
    name = name,
    repeat = repeat,
    updatedAt = updatedAt,
)

fun ScheduleEntity.toDomain() = Schedule(
    id = id,
    name = name,
    type = type,
    startMinuteOfDay = startMinuteOfDay,
    endMinuteOfDay = endMinuteOfDay,
    playlistId = playlistId,
    daysOfWeekMask = daysOfWeekMask,
    enabled = enabled,
)

fun Schedule.toEntity() = ScheduleEntity(
    id = id,
    name = name,
    type = type,
    startMinuteOfDay = startMinuteOfDay,
    endMinuteOfDay = endMinuteOfDay,
    playlistId = playlistId,
    daysOfWeekMask = daysOfWeekMask,
    enabled = enabled,
)

fun AppConfigEntity.toDomain() = AppConfig(
    minSyncIntervalMinutes = minSyncIntervalMinutes,
    heartbeatIntervalMinutes = heartbeatIntervalMinutes,
    updatedAt = updatedAt,
)

fun AppConfig.toEntity() = AppConfigEntity(
    minSyncIntervalMinutes = minSyncIntervalMinutes,
    heartbeatIntervalMinutes = heartbeatIntervalMinutes,
    updatedAt = updatedAt,
)

fun SyncJobEntity.toDomain() = SyncJob(
    id = id,
    status = status,
    startedAt = startedAt,
    finishedAt = finishedAt,
    errorMessage = errorMessage,
)
