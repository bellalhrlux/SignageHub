package com.neoscoder.signora.core.model.repository

import com.neoscoder.signora.core.model.Content
import com.neoscoder.signora.core.model.MediaFile
import kotlinx.coroutines.flow.Flow

interface ContentRepository {
    fun observeContent(): Flow<List<Content>>
    fun observeMediaFiles(): Flow<List<MediaFile>>
    suspend fun upsertContent(content: List<Content>)
    suspend fun upsertMediaFiles(mediaFiles: List<MediaFile>)

    /** Removes any locally-stored content/media file not in the given id sets — "remove obsolete content". */
    suspend fun pruneExcept(keepContentIds: Set<String>, keepMediaFileIds: Set<String>)

    /** Resets every media file's download state to PENDING — the CLEAR_CACHE remote command. */
    suspend fun clearDownloadedMedia()
}
