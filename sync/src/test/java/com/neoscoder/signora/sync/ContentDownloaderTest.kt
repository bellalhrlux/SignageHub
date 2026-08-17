package com.neoscoder.signora.sync

import com.neoscoder.signora.core.model.DownloadStatus
import com.neoscoder.signora.core.model.MediaFile
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.ByteArrayInputStream
import java.io.File
import java.nio.file.Files
import java.security.MessageDigest

private class FakeContentSource(private val bytes: ByteArray) : ContentSource {
    override suspend fun open(url: String) = ByteArrayInputStream(bytes)
}

private fun sha256(bytes: ByteArray): String =
    "sha256:" + MessageDigest.getInstance("SHA-256").digest(bytes).joinToString("") { "%02x".format(it) }

class ContentDownloaderTest {

    @Test
    fun `matching checksum produces a ready file with the exact bytes`() = runTest {
        val bytes = "hello world".toByteArray()
        val dir = Files.createTempDirectory("content-downloader-test").toFile()
        val downloader = ContentDownloaderImpl(FakeContentSource(bytes), dir)
        val mediaFile = MediaFile("m1", "asset:///whatever", null, 1, sha256(bytes), bytes.size.toLong(), DownloadStatus.PENDING, 0)

        val outcome = downloader.download(mediaFile)

        assertTrue(outcome is DownloadOutcome.Success)
        val path = (outcome as DownloadOutcome.Success).localPath
        assertEquals(bytes.toList(), File(path).readBytes().toList())
    }

    @Test
    fun `mismatched checksum fails without touching an existing valid file`() = runTest {
        val dir = Files.createTempDirectory("content-downloader-test").toFile()
        val existingFile = File(dir, "m1").apply { writeBytes("original".toByteArray()) }

        val downloader = ContentDownloaderImpl(FakeContentSource("corrupted".toByteArray()), dir)
        val mediaFile = MediaFile("m1", "asset:///whatever", existingFile.absolutePath, 2, "sha256:deadbeef", 100, DownloadStatus.PENDING, 0)

        val outcome = downloader.download(mediaFile)

        assertTrue(outcome is DownloadOutcome.Failure)
        assertEquals("original", existingFile.readText())
    }

    @Test
    fun `no checksum provided still succeeds`() = runTest {
        val bytes = "no checksum needed".toByteArray()
        val dir = Files.createTempDirectory("content-downloader-test").toFile()
        val downloader = ContentDownloaderImpl(FakeContentSource(bytes), dir)
        val mediaFile = MediaFile("m1", "https://cdn.example.com/x.mp4", null, 1, null, bytes.size.toLong(), DownloadStatus.PENDING, 0)

        val outcome = downloader.download(mediaFile)

        assertTrue(outcome is DownloadOutcome.Success)
    }
}
