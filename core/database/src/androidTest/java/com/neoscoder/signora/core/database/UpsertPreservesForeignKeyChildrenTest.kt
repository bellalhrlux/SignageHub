package com.neoscoder.signora.core.database

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neoscoder.signora.core.database.entity.ContentEntity
import com.neoscoder.signora.core.database.entity.MediaFileEntity
import com.neoscoder.signora.core.model.ContentType
import com.neoscoder.signora.core.model.DownloadStatus
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Regression test: re-upserting a row that other rows have a CASCADE foreign
 * key against must never lose those referencing rows. `@Insert(onConflict =
 * REPLACE)` fails this — SQLite's REPLACE conflict resolution physically
 * deletes-then-reinserts the conflicting row, which fires ON DELETE CASCADE
 * on its FK children even though the row "looks" unchanged. `@Upsert` (a real
 * UPDATE for existing rows) is what every upsert-style DAO method must use.
 */
@RunWith(AndroidJUnit4::class)
class UpsertPreservesForeignKeyChildrenTest {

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
    fun reUpsertingAMediaFileDoesNotDeleteContentThatReferencesIt() = runBlocking {
        val mediaFile = MediaFileEntity("media-1", "https://cdn/1.mp4", null, 1, null, 100, DownloadStatus.PENDING, 0)
        database.mediaFileDao().upsertAll(listOf(mediaFile))
        database.contentDao().upsertAll(
            listOf(ContentEntity("content-1", "One", ContentType.VIDEO, "media-1", null, 1, 0)),
        )

        // Simulate the download loop re-upserting the same media file's status
        // (DOWNLOADING, then READY) — as SyncEngine does for every attempt.
        database.mediaFileDao().upsertAll(listOf(mediaFile.copy(downloadStatus = DownloadStatus.DOWNLOADING)))
        database.mediaFileDao().upsertAll(listOf(mediaFile.copy(downloadStatus = DownloadStatus.READY, localPath = "/data/media-1")))

        assertEquals(1, database.contentDao().observeAll().first().size)
    }
}
