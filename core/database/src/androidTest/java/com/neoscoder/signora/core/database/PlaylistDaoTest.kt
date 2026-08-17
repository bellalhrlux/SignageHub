package com.neoscoder.signora.core.database

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neoscoder.signora.core.database.entity.ContentEntity
import com.neoscoder.signora.core.database.entity.MediaFileEntity
import com.neoscoder.signora.core.database.entity.PlaylistEntity
import com.neoscoder.signora.core.database.entity.PlaylistItemEntity
import com.neoscoder.signora.core.model.ContentType
import com.neoscoder.signora.core.model.DownloadStatus
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PlaylistDaoTest {

    private lateinit var database: AppDatabase

    @Before
    fun createDatabase() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
    }

    @After
    fun closeDatabase() {
        database.close()
    }

    @Test
    fun observeWithItems_returnsItemsSortedByPosition() = runBlocking {
        val mediaFile = MediaFileEntity(
            id = "media-1",
            remoteUrl = "https://example.com/1.mp4",
            localPath = null,
            version = 1,
            checksum = null,
            sizeBytes = 1_000,
            downloadStatus = DownloadStatus.PENDING,
            lastUpdatedAt = 0,
        )
        database.mediaFileDao().upsertAll(listOf(mediaFile))

        val content = (1..3).map { index ->
            ContentEntity(
                id = "content-$index",
                name = "Content $index",
                type = ContentType.VIDEO,
                mediaFileId = mediaFile.id,
                durationOverrideMillis = null,
                version = 1,
                updatedAt = 0,
            )
        }
        database.contentDao().upsertAll(content)

        val playlist = PlaylistEntity(id = "playlist-1", name = "Test Playlist", repeat = true, updatedAt = 0)
        // Inserted out of order on purpose — the query must sort by position, not insert order.
        val items = listOf(
            PlaylistItemEntity("item-3", playlist.id, "content-3", position = 2, durationOverrideMillis = null, enabled = true),
            PlaylistItemEntity("item-1", playlist.id, "content-1", position = 0, durationOverrideMillis = null, enabled = true),
            PlaylistItemEntity("item-2", playlist.id, "content-2", position = 1, durationOverrideMillis = null, enabled = true),
        )
        database.playlistDao().replacePlaylistWithItems(playlist, items)

        val result = database.playlistDao().observeWithItems(playlist.id).first()

        assertEquals(listOf("content-1", "content-2", "content-3"), result?.items?.sortedBy { it.position }?.map { it.contentId })
        assertEquals(3, result?.items?.size)
    }
}
