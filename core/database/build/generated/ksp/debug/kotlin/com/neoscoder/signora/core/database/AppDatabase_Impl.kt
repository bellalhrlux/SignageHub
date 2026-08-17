package com.neoscoder.signora.core.database

import androidx.room.InvalidationTracker
import androidx.room.RoomOpenDelegate
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.room.util.TableInfo
import androidx.room.util.TableInfo.Companion.read
import androidx.room.util.dropFtsSyncTriggers
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import com.neoscoder.signora.core.database.dao.AppConfigDao
import com.neoscoder.signora.core.database.dao.AppConfigDao_Impl
import com.neoscoder.signora.core.database.dao.ContentDao
import com.neoscoder.signora.core.database.dao.ContentDao_Impl
import com.neoscoder.signora.core.database.dao.DeviceDao
import com.neoscoder.signora.core.database.dao.DeviceDao_Impl
import com.neoscoder.signora.core.database.dao.MediaFileDao
import com.neoscoder.signora.core.database.dao.MediaFileDao_Impl
import com.neoscoder.signora.core.database.dao.PlaylistDao
import com.neoscoder.signora.core.database.dao.PlaylistDao_Impl
import com.neoscoder.signora.core.database.dao.ScheduleDao
import com.neoscoder.signora.core.database.dao.ScheduleDao_Impl
import com.neoscoder.signora.core.database.dao.SyncJobDao
import com.neoscoder.signora.core.database.dao.SyncJobDao_Impl
import javax.`annotation`.processing.Generated
import kotlin.Lazy
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.MutableList
import kotlin.collections.MutableMap
import kotlin.collections.MutableSet
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.collections.mutableMapOf
import kotlin.collections.mutableSetOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class AppDatabase_Impl : AppDatabase() {
  private val _deviceDao: Lazy<DeviceDao> = lazy {
    DeviceDao_Impl(this)
  }

  private val _contentDao: Lazy<ContentDao> = lazy {
    ContentDao_Impl(this)
  }

  private val _mediaFileDao: Lazy<MediaFileDao> = lazy {
    MediaFileDao_Impl(this)
  }

  private val _playlistDao: Lazy<PlaylistDao> = lazy {
    PlaylistDao_Impl(this)
  }

  private val _scheduleDao: Lazy<ScheduleDao> = lazy {
    ScheduleDao_Impl(this)
  }

  private val _syncJobDao: Lazy<SyncJobDao> = lazy {
    SyncJobDao_Impl(this)
  }

  private val _appConfigDao: Lazy<AppConfigDao> = lazy {
    AppConfigDao_Impl(this)
  }

  protected override fun createOpenDelegate(): RoomOpenDelegate {
    val _openDelegate: RoomOpenDelegate = object : RoomOpenDelegate(1, "95e6fb062dd42a46cbd4fc86f4badd25", "06c728a54eb3d28b0828b600dd90ee62") {
      public override fun createAllTables(connection: SQLiteConnection) {
        connection.execSQL("CREATE TABLE IF NOT EXISTS `devices` (`id` TEXT NOT NULL, `organizationId` TEXT, `name` TEXT, `status` TEXT NOT NULL, `registeredAt` INTEGER, `lastSyncAt` INTEGER, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `content` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `type` TEXT NOT NULL, `mediaFileId` TEXT NOT NULL, `durationOverrideMillis` INTEGER, `version` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`mediaFileId`) REFERENCES `media_files`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_content_mediaFileId` ON `content` (`mediaFileId`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `media_files` (`id` TEXT NOT NULL, `remoteUrl` TEXT NOT NULL, `localPath` TEXT, `version` INTEGER NOT NULL, `checksum` TEXT, `sizeBytes` INTEGER NOT NULL, `downloadStatus` TEXT NOT NULL, `lastUpdatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `playlists` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `repeat` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `playlist_items` (`id` TEXT NOT NULL, `playlistId` TEXT NOT NULL, `contentId` TEXT NOT NULL, `position` INTEGER NOT NULL, `durationOverrideMillis` INTEGER, `enabled` INTEGER NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`playlistId`) REFERENCES `playlists`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`contentId`) REFERENCES `content`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_playlist_items_playlistId` ON `playlist_items` (`playlistId`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_playlist_items_contentId` ON `playlist_items` (`contentId`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `schedules` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `type` TEXT NOT NULL, `startMinuteOfDay` INTEGER NOT NULL, `endMinuteOfDay` INTEGER NOT NULL, `playlistId` TEXT NOT NULL, `daysOfWeekMask` INTEGER, `enabled` INTEGER NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`playlistId`) REFERENCES `playlists`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_schedules_playlistId` ON `schedules` (`playlistId`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `sync_jobs` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `status` TEXT NOT NULL, `startedAt` INTEGER NOT NULL, `finishedAt` INTEGER, `errorMessage` TEXT)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `app_config` (`id` TEXT NOT NULL, `minSyncIntervalMinutes` INTEGER NOT NULL, `heartbeatIntervalMinutes` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        connection.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '95e6fb062dd42a46cbd4fc86f4badd25')")
      }

      public override fun dropAllTables(connection: SQLiteConnection) {
        connection.execSQL("DROP TABLE IF EXISTS `devices`")
        connection.execSQL("DROP TABLE IF EXISTS `content`")
        connection.execSQL("DROP TABLE IF EXISTS `media_files`")
        connection.execSQL("DROP TABLE IF EXISTS `playlists`")
        connection.execSQL("DROP TABLE IF EXISTS `playlist_items`")
        connection.execSQL("DROP TABLE IF EXISTS `schedules`")
        connection.execSQL("DROP TABLE IF EXISTS `sync_jobs`")
        connection.execSQL("DROP TABLE IF EXISTS `app_config`")
      }

      public override fun onCreate(connection: SQLiteConnection) {
      }

      public override fun onOpen(connection: SQLiteConnection) {
        connection.execSQL("PRAGMA foreign_keys = ON")
        internalInitInvalidationTracker(connection)
      }

      public override fun onPreMigrate(connection: SQLiteConnection) {
        dropFtsSyncTriggers(connection)
      }

      public override fun onPostMigrate(connection: SQLiteConnection) {
      }

      public override fun onValidateSchema(connection: SQLiteConnection): RoomOpenDelegate.ValidationResult {
        val _columnsDevices: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsDevices.put("id", TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsDevices.put("organizationId", TableInfo.Column("organizationId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsDevices.put("name", TableInfo.Column("name", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsDevices.put("status", TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsDevices.put("registeredAt", TableInfo.Column("registeredAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsDevices.put("lastSyncAt", TableInfo.Column("lastSyncAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysDevices: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesDevices: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoDevices: TableInfo = TableInfo("devices", _columnsDevices, _foreignKeysDevices, _indicesDevices)
        val _existingDevices: TableInfo = read(connection, "devices")
        if (!_infoDevices.equals(_existingDevices)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |devices(com.neoscoder.signora.core.database.entity.DeviceEntity).
              | Expected:
              |""".trimMargin() + _infoDevices + """
              |
              | Found:
              |""".trimMargin() + _existingDevices)
        }
        val _columnsContent: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsContent.put("id", TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsContent.put("name", TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsContent.put("type", TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsContent.put("mediaFileId", TableInfo.Column("mediaFileId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsContent.put("durationOverrideMillis", TableInfo.Column("durationOverrideMillis", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsContent.put("version", TableInfo.Column("version", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsContent.put("updatedAt", TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysContent: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        _foreignKeysContent.add(TableInfo.ForeignKey("media_files", "CASCADE", "NO ACTION", listOf("mediaFileId"), listOf("id")))
        val _indicesContent: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesContent.add(TableInfo.Index("index_content_mediaFileId", false, listOf("mediaFileId"), listOf("ASC")))
        val _infoContent: TableInfo = TableInfo("content", _columnsContent, _foreignKeysContent, _indicesContent)
        val _existingContent: TableInfo = read(connection, "content")
        if (!_infoContent.equals(_existingContent)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |content(com.neoscoder.signora.core.database.entity.ContentEntity).
              | Expected:
              |""".trimMargin() + _infoContent + """
              |
              | Found:
              |""".trimMargin() + _existingContent)
        }
        val _columnsMediaFiles: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsMediaFiles.put("id", TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsMediaFiles.put("remoteUrl", TableInfo.Column("remoteUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsMediaFiles.put("localPath", TableInfo.Column("localPath", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsMediaFiles.put("version", TableInfo.Column("version", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsMediaFiles.put("checksum", TableInfo.Column("checksum", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsMediaFiles.put("sizeBytes", TableInfo.Column("sizeBytes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsMediaFiles.put("downloadStatus", TableInfo.Column("downloadStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsMediaFiles.put("lastUpdatedAt", TableInfo.Column("lastUpdatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysMediaFiles: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesMediaFiles: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoMediaFiles: TableInfo = TableInfo("media_files", _columnsMediaFiles, _foreignKeysMediaFiles, _indicesMediaFiles)
        val _existingMediaFiles: TableInfo = read(connection, "media_files")
        if (!_infoMediaFiles.equals(_existingMediaFiles)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |media_files(com.neoscoder.signora.core.database.entity.MediaFileEntity).
              | Expected:
              |""".trimMargin() + _infoMediaFiles + """
              |
              | Found:
              |""".trimMargin() + _existingMediaFiles)
        }
        val _columnsPlaylists: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsPlaylists.put("id", TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylists.put("name", TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylists.put("repeat", TableInfo.Column("repeat", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylists.put("updatedAt", TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysPlaylists: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesPlaylists: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoPlaylists: TableInfo = TableInfo("playlists", _columnsPlaylists, _foreignKeysPlaylists, _indicesPlaylists)
        val _existingPlaylists: TableInfo = read(connection, "playlists")
        if (!_infoPlaylists.equals(_existingPlaylists)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |playlists(com.neoscoder.signora.core.database.entity.PlaylistEntity).
              | Expected:
              |""".trimMargin() + _infoPlaylists + """
              |
              | Found:
              |""".trimMargin() + _existingPlaylists)
        }
        val _columnsPlaylistItems: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsPlaylistItems.put("id", TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylistItems.put("playlistId", TableInfo.Column("playlistId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylistItems.put("contentId", TableInfo.Column("contentId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylistItems.put("position", TableInfo.Column("position", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylistItems.put("durationOverrideMillis", TableInfo.Column("durationOverrideMillis", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylistItems.put("enabled", TableInfo.Column("enabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysPlaylistItems: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        _foreignKeysPlaylistItems.add(TableInfo.ForeignKey("playlists", "CASCADE", "NO ACTION", listOf("playlistId"), listOf("id")))
        _foreignKeysPlaylistItems.add(TableInfo.ForeignKey("content", "CASCADE", "NO ACTION", listOf("contentId"), listOf("id")))
        val _indicesPlaylistItems: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesPlaylistItems.add(TableInfo.Index("index_playlist_items_playlistId", false, listOf("playlistId"), listOf("ASC")))
        _indicesPlaylistItems.add(TableInfo.Index("index_playlist_items_contentId", false, listOf("contentId"), listOf("ASC")))
        val _infoPlaylistItems: TableInfo = TableInfo("playlist_items", _columnsPlaylistItems, _foreignKeysPlaylistItems, _indicesPlaylistItems)
        val _existingPlaylistItems: TableInfo = read(connection, "playlist_items")
        if (!_infoPlaylistItems.equals(_existingPlaylistItems)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |playlist_items(com.neoscoder.signora.core.database.entity.PlaylistItemEntity).
              | Expected:
              |""".trimMargin() + _infoPlaylistItems + """
              |
              | Found:
              |""".trimMargin() + _existingPlaylistItems)
        }
        val _columnsSchedules: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsSchedules.put("id", TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSchedules.put("name", TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSchedules.put("type", TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSchedules.put("startMinuteOfDay", TableInfo.Column("startMinuteOfDay", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSchedules.put("endMinuteOfDay", TableInfo.Column("endMinuteOfDay", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSchedules.put("playlistId", TableInfo.Column("playlistId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSchedules.put("daysOfWeekMask", TableInfo.Column("daysOfWeekMask", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSchedules.put("enabled", TableInfo.Column("enabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysSchedules: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        _foreignKeysSchedules.add(TableInfo.ForeignKey("playlists", "CASCADE", "NO ACTION", listOf("playlistId"), listOf("id")))
        val _indicesSchedules: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesSchedules.add(TableInfo.Index("index_schedules_playlistId", false, listOf("playlistId"), listOf("ASC")))
        val _infoSchedules: TableInfo = TableInfo("schedules", _columnsSchedules, _foreignKeysSchedules, _indicesSchedules)
        val _existingSchedules: TableInfo = read(connection, "schedules")
        if (!_infoSchedules.equals(_existingSchedules)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |schedules(com.neoscoder.signora.core.database.entity.ScheduleEntity).
              | Expected:
              |""".trimMargin() + _infoSchedules + """
              |
              | Found:
              |""".trimMargin() + _existingSchedules)
        }
        val _columnsSyncJobs: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsSyncJobs.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSyncJobs.put("status", TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSyncJobs.put("startedAt", TableInfo.Column("startedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSyncJobs.put("finishedAt", TableInfo.Column("finishedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSyncJobs.put("errorMessage", TableInfo.Column("errorMessage", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysSyncJobs: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesSyncJobs: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoSyncJobs: TableInfo = TableInfo("sync_jobs", _columnsSyncJobs, _foreignKeysSyncJobs, _indicesSyncJobs)
        val _existingSyncJobs: TableInfo = read(connection, "sync_jobs")
        if (!_infoSyncJobs.equals(_existingSyncJobs)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |sync_jobs(com.neoscoder.signora.core.database.entity.SyncJobEntity).
              | Expected:
              |""".trimMargin() + _infoSyncJobs + """
              |
              | Found:
              |""".trimMargin() + _existingSyncJobs)
        }
        val _columnsAppConfig: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsAppConfig.put("id", TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAppConfig.put("minSyncIntervalMinutes", TableInfo.Column("minSyncIntervalMinutes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAppConfig.put("heartbeatIntervalMinutes", TableInfo.Column("heartbeatIntervalMinutes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAppConfig.put("updatedAt", TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysAppConfig: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesAppConfig: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoAppConfig: TableInfo = TableInfo("app_config", _columnsAppConfig, _foreignKeysAppConfig, _indicesAppConfig)
        val _existingAppConfig: TableInfo = read(connection, "app_config")
        if (!_infoAppConfig.equals(_existingAppConfig)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |app_config(com.neoscoder.signora.core.database.entity.AppConfigEntity).
              | Expected:
              |""".trimMargin() + _infoAppConfig + """
              |
              | Found:
              |""".trimMargin() + _existingAppConfig)
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }
    }
    return _openDelegate
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: MutableMap<String, String> = mutableMapOf()
    val _viewTables: MutableMap<String, Set<String>> = mutableMapOf()
    return InvalidationTracker(this, _shadowTablesMap, _viewTables, "devices", "content", "media_files", "playlists", "playlist_items", "schedules", "sync_jobs", "app_config")
  }

  public override fun clearAllTables() {
    super.performClear(true, "devices", "content", "media_files", "playlists", "playlist_items", "schedules", "sync_jobs", "app_config")
  }

  protected override fun getRequiredTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _typeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _typeConvertersMap.put(DeviceDao::class, DeviceDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(ContentDao::class, ContentDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(MediaFileDao::class, MediaFileDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(PlaylistDao::class, PlaylistDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(ScheduleDao::class, ScheduleDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(SyncJobDao::class, SyncJobDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(AppConfigDao::class, AppConfigDao_Impl.getRequiredConverters())
    return _typeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecClasses(): Set<KClass<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: MutableSet<KClass<out AutoMigrationSpec>> = mutableSetOf()
    return _autoMigrationSpecsSet
  }

  public override fun createAutoMigrations(autoMigrationSpecs: Map<KClass<out AutoMigrationSpec>, AutoMigrationSpec>): List<Migration> {
    val _autoMigrations: MutableList<Migration> = mutableListOf()
    return _autoMigrations
  }

  public override fun deviceDao(): DeviceDao = _deviceDao.value

  public override fun contentDao(): ContentDao = _contentDao.value

  public override fun mediaFileDao(): MediaFileDao = _mediaFileDao.value

  public override fun playlistDao(): PlaylistDao = _playlistDao.value

  public override fun scheduleDao(): ScheduleDao = _scheduleDao.value

  public override fun syncJobDao(): SyncJobDao = _syncJobDao.value

  public override fun appConfigDao(): AppConfigDao = _appConfigDao.value
}
