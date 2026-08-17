package com.neoscoder.signora.sync

import com.neoscoder.signora.core.model.MediaFile
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.security.MessageDigest
import javax.inject.Inject
import javax.inject.Qualifier

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class MediaStorageDir

sealed class DownloadOutcome {
    data class Success(val localPath: String) : DownloadOutcome()
    data class Failure(val reason: String) : DownloadOutcome()
}

/**
 * The download lifecycle from the spec: fetch to a temp file, verify
 * checksum if the backend provided one, atomically replace only on success.
 * Never touches a previously-valid file until the replacement is verified.
 */
interface ContentDownloader {
    suspend fun download(mediaFile: MediaFile): DownloadOutcome
}

class ContentDownloaderImpl @Inject constructor(
    private val contentSource: ContentSource,
    @MediaStorageDir private val storageDir: File,
) : ContentDownloader {

    override suspend fun download(mediaFile: MediaFile): DownloadOutcome = withContext(Dispatchers.IO) {
        storageDir.mkdirs()
        val tempFile = File(storageDir, "${mediaFile.id}.tmp")
        val finalFile = File(storageDir, mediaFile.id)

        try {
            contentSource.open(mediaFile.remoteUrl).use { input ->
                tempFile.outputStream().use { output -> input.copyTo(output) }
            }

            val expectedChecksum = mediaFile.checksum
            if (expectedChecksum != null) {
                val actualChecksum = "sha256:${sha256Hex(tempFile)}"
                if (!actualChecksum.equals(expectedChecksum, ignoreCase = true)) {
                    tempFile.delete()
                    return@withContext DownloadOutcome.Failure("Checksum mismatch")
                }
            }

            if (finalFile.exists() && !finalFile.delete()) {
                tempFile.delete()
                return@withContext DownloadOutcome.Failure("Could not replace existing file")
            }
            if (!tempFile.renameTo(finalFile)) {
                tempFile.delete()
                return@withContext DownloadOutcome.Failure("Atomic rename failed")
            }

            DownloadOutcome.Success(finalFile.absolutePath)
        } catch (e: Exception) {
            // Broad on purpose: a source can fail in ways beyond IOException
            // (e.g. SecurityException for a missing permission) and a single
            // item's failure must never abort the rest of the sync run.
            tempFile.delete()
            DownloadOutcome.Failure(e.message ?: e::class.simpleName ?: "Unknown error")
        }
    }

    private fun sha256Hex(file: File): String {
        val digest = MessageDigest.getInstance("SHA-256")
        file.inputStream().use { input ->
            val buffer = ByteArray(8192)
            while (true) {
                val read = input.read(buffer)
                if (read < 0) break
                digest.update(buffer, 0, read)
            }
        }
        return digest.digest().joinToString("") { "%02x".format(it) }
    }
}
