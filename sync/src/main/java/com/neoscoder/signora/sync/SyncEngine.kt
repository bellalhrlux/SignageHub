package com.neoscoder.signora.sync

import com.neoscoder.signora.core.logging.AppLogger
import com.neoscoder.signora.core.model.AppResult
import com.neoscoder.signora.core.model.DownloadStatus
import com.neoscoder.signora.core.model.MediaFile
import com.neoscoder.signora.core.model.SyncStatus
import com.neoscoder.signora.core.model.repository.ContentRepository
import com.neoscoder.signora.core.model.repository.PlaylistRepository
import com.neoscoder.signora.core.model.repository.ScheduleRepository
import com.neoscoder.signora.core.model.repository.SyncRepository
import com.neoscoder.signora.core.network.remote.ContentRemoteDataSource
import com.neoscoder.signora.core.network.remote.PlaylistRemoteDataSource
import com.neoscoder.signora.core.network.remote.ScheduleRemoteDataSource
import com.neoscoder.signora.core.network.remote.SyncRemoteDataSource
import com.neoscoder.signora.sync.domain.computeSyncDiff
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import javax.inject.Inject
import javax.inject.Singleton

private const val TAG = "SyncEngine"

/**
 * Orchestrates one full sync pass: fetch remote manifest → compare local
 * versions → upsert changed content/playlists/schedules → prune what's no
 * longer remote → download pending/changed media. Playback stays entirely
 * independent of this — ViewModels only ever observe repository [kotlinx.coroutines.flow.Flow]s.
 */
interface SyncEngine {
    suspend fun runSync()
}

@Singleton
class SyncEngineImpl @Inject constructor(
    private val syncRemoteDataSource: SyncRemoteDataSource,
    private val contentRemoteDataSource: ContentRemoteDataSource,
    private val playlistRemoteDataSource: PlaylistRemoteDataSource,
    private val scheduleRemoteDataSource: ScheduleRemoteDataSource,
    private val contentRepository: ContentRepository,
    private val playlistRepository: PlaylistRepository,
    private val scheduleRepository: ScheduleRepository,
    private val syncRepository: SyncRepository,
    private val contentDownloader: ContentDownloader,
    private val appLogger: AppLogger,
) : SyncEngine {

    // Guards against two runs overlapping (e.g. a launch-time sync racing a
    // periodic one, or a future manual "sync now" racing the periodic one) —
    // the upsert-then-prune sequence below isn't safe to interleave with itself.
    private val mutex = Mutex()

    override suspend fun runSync(): Unit = mutex.withLock { runSyncLocked() }

    private suspend fun runSyncLocked() {
        val jobId = syncRepository.recordJobStart(System.currentTimeMillis())

        val manifest = (syncRemoteDataSource.getManifest() as? AppResult.Success)?.data
        if (manifest == null) {
            syncRepository.recordJobResult(jobId, SyncStatus.FAILED, System.currentTimeMillis(), "Manifest fetch failed")
            return
        }

        val remoteContent = (contentRemoteDataSource.getContent() as? AppResult.Success)?.data
        val remoteMediaFiles = (contentRemoteDataSource.getMediaFiles() as? AppResult.Success)?.data
        if (remoteContent == null || remoteMediaFiles == null) {
            syncRepository.recordJobResult(jobId, SyncStatus.FAILED, System.currentTimeMillis(), "Content fetch failed")
            return
        }
        val remotePlaylists = (playlistRemoteDataSource.getPlaylists() as? AppResult.Success)?.data.orEmpty()
        val remoteSchedules = (scheduleRemoteDataSource.getSchedules() as? AppResult.Success)?.data.orEmpty()

        val localContent = contentRepository.observeContent().first()
        val localMediaFilesById = contentRepository.observeMediaFiles().first().associateBy { it.id }

        val diff = computeSyncDiff(localContent.associate { it.id to it.version }, manifest.content)
        appLogger.info(TAG, "Sync diff: ${diff.toFetch.size} to fetch, ${diff.toPrune.size} to prune")

        // Media files must exist before content, since ContentEntity.mediaFileId
        // is a foreign key into media_files.
        val mergedMediaFiles = remoteMediaFiles.map { it.toDomainMerged(localMediaFilesById[it.id]) }
        contentRepository.upsertMediaFiles(mergedMediaFiles)
        contentRepository.upsertContent(remoteContent.map { it.toDomain() })

        remotePlaylists.forEach { playlistRepository.upsertPlaylist(it.toDomain()) }
        remoteSchedules.forEach { scheduleRepository.upsertSchedule(it.toDomain()) }

        contentRepository.pruneExcept(
            keepContentIds = remoteContent.mapTo(mutableSetOf()) { it.id },
            keepMediaFileIds = remoteMediaFiles.mapTo(mutableSetOf()) { it.id },
        )
        playlistRepository.pruneExcept(remotePlaylists.mapTo(mutableSetOf()) { it.id })
        scheduleRepository.pruneExcept(remoteSchedules.mapTo(mutableSetOf()) { it.id })

        mergedMediaFiles
            .filter { it.downloadStatus == DownloadStatus.PENDING || it.downloadStatus == DownloadStatus.FAILED || it.downloadStatus == DownloadStatus.RETRY }
            .forEach { downloadWithRetry(it) }

        syncRepository.recordJobResult(jobId, SyncStatus.UP_TO_DATE, System.currentTimeMillis(), null)
    }

    private suspend fun downloadWithRetry(mediaFile: MediaFile) {
        contentRepository.upsertMediaFiles(listOf(mediaFile.copy(downloadStatus = DownloadStatus.DOWNLOADING)))

        var outcome = contentDownloader.download(mediaFile)
        if (outcome is DownloadOutcome.Failure) {
            appLogger.warning(TAG, "Download failed for ${mediaFile.id}, retrying once: ${outcome.reason}")
            outcome = contentDownloader.download(mediaFile)
        }

        val result = when (outcome) {
            is DownloadOutcome.Success -> mediaFile.copy(
                downloadStatus = DownloadStatus.READY,
                localPath = outcome.localPath,
                lastUpdatedAt = System.currentTimeMillis(),
            )
            is DownloadOutcome.Failure -> {
                appLogger.warning(TAG, "Download failed again for ${mediaFile.id}, will retry next sync: ${outcome.reason}")
                mediaFile.copy(downloadStatus = DownloadStatus.RETRY)
            }
        }
        contentRepository.upsertMediaFiles(listOf(result))
    }
}
