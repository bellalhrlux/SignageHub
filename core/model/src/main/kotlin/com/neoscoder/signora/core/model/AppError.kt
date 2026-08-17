package com.neoscoder.signora.core.model

/**
 * Typed application errors. Every layer (network, sync, storage, playback) maps
 * its failures onto this hierarchy instead of leaking platform exceptions upward,
 * so the UI/domain layer never needs to catch IOException, SQLiteException, etc.
 */
sealed class AppError {
    abstract val message: String

    data class NetworkError(override val message: String) : AppError()
    data class UnauthorizedError(override val message: String) : AppError()
    data class StorageFullError(override val message: String) : AppError()
    data class ContentCorruptedError(override val message: String) : AppError()
    data class InvalidContentError(override val message: String) : AppError()
    data class SyncError(override val message: String) : AppError()
    data class UnknownError(override val message: String, val cause: Throwable? = null) : AppError()
}
