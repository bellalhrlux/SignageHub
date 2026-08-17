package com.neoscoder.signora.core.model

enum class ContentType {
    VIDEO,
    IMAGE,
}

enum class DeviceStatus {
    UNREGISTERED,
    REGISTERED,
    ACTIVE,
    OFFLINE,
    ERROR,
}

enum class SyncStatus {
    IDLE,
    SYNCING,
    UP_TO_DATE,
    FAILED,
}

enum class DownloadStatus {
    PENDING,
    DOWNLOADING,
    VERIFYING,
    READY,
    FAILED,
    RETRY,
}

enum class ScheduleType {
    DAILY,
    WEEKLY,
    ONE_TIME,
}

enum class DeviceCommand {
    SYNC_NOW,
    RESTART_APP,
    REBOOT_DEVICE,
    CLEAR_CACHE,
}
