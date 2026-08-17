package com.neoscoder.signora.core.network.fake

import com.neoscoder.signora.core.model.AppResult
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FakeSyncRemoteDataSourceTest {

    @Test
    fun `content-menu version bumps every third manifest poll`() = runTest {
        val dataSource = FakeSyncRemoteDataSource(FakeBackendData())

        fun menuVersion(manifest: com.neoscoder.signora.core.network.dto.SyncManifestDto) =
            manifest.content.first { it.contentId == "content-menu" }.version

        val first = dataSource.getManifest()
        val second = dataSource.getManifest()
        val third = dataSource.getManifest()

        check(first is AppResult.Success && second is AppResult.Success && third is AppResult.Success)
        assertEquals(1, menuVersion(first.data))
        assertEquals(1, menuVersion(second.data))
        assertEquals(2, menuVersion(third.data)) // 3rd poll bumps it

        // Other content items never change version.
        assertTrue(third.data.content.first { it.contentId == "content-promo" }.version == 1)
    }

    @Test
    fun `manifest includes a checksum for content backed by a locally-available asset`() = runTest {
        val dataSource = FakeSyncRemoteDataSource(FakeBackendData())

        val result = dataSource.getManifest()

        check(result is AppResult.Success)
        assertTrue(result.data.content.first { it.contentId == "content-promo" }.checksum != null)
        assertTrue(result.data.content.first { it.contentId == "content-menu" }.checksum != null)
    }
}
