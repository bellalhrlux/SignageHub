package com.neoscoder.signora.core.data.repository

import com.neoscoder.signora.core.data.mapper.toDomain
import com.neoscoder.signora.core.data.mapper.toEntity
import com.neoscoder.signora.core.database.dao.ContentDao
import com.neoscoder.signora.core.database.dao.MediaFileDao
import com.neoscoder.signora.core.model.Content
import com.neoscoder.signora.core.model.DownloadStatus
import com.neoscoder.signora.core.model.MediaFile
import com.neoscoder.signora.core.model.repository.ContentRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ContentRepositoryImpl @Inject constructor(
    private val contentDao: ContentDao,
    private val mediaFileDao: MediaFileDao,
) : ContentRepository {
    override fun observeContent(): Flow<List<Content>> =
        contentDao.observeAll().map { list -> list.map { it.toDomain() } }

    override fun observeMediaFiles(): Flow<List<MediaFile>> =
        mediaFileDao.observeAll().map { list -> list.map { it.toDomain() } }

    override suspend fun upsertContent(content: List<Content>) {
        contentDao.upsertAll(content.map { it.toEntity() })
    }

    override suspend fun upsertMediaFiles(mediaFiles: List<MediaFile>) {
        mediaFileDao.upsertAll(mediaFiles.map { it.toEntity() })
    }

    override suspend fun pruneExcept(keepContentIds: Set<String>, keepMediaFileIds: Set<String>) {
        // Content first: MediaFileEntity is the FK parent, so deleting a media file
        // that a still-kept content item points to would cascade-delete that content too.
        contentDao.deleteNotIn(keepContentIds)
        mediaFileDao.deleteNotIn(keepMediaFileIds)
    }

    override suspend fun clearDownloadedMedia() {
        mediaFileDao.clearAllDownloads(DownloadStatus.PENDING)
    }
}
