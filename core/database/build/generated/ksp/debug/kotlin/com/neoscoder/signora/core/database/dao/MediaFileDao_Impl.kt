package com.neoscoder.signora.core.database.dao

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.EntityUpsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.appendPlaceholders
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.neoscoder.signora.core.database.converter.Converters
import com.neoscoder.signora.core.database.entity.MediaFileEntity
import com.neoscoder.signora.core.model.DownloadStatus
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlin.text.StringBuilder
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class MediaFileDao_Impl(
  __db: RoomDatabase,
) : MediaFileDao {
  private val __db: RoomDatabase

  private val __upsertAdapterOfMediaFileEntity: EntityUpsertAdapter<MediaFileEntity>

  private val __converters: Converters = Converters()
  init {
    this.__db = __db
    this.__upsertAdapterOfMediaFileEntity = EntityUpsertAdapter<MediaFileEntity>(object : EntityInsertAdapter<MediaFileEntity>() {
      protected override fun createQuery(): String = "INSERT INTO `media_files` (`id`,`remoteUrl`,`localPath`,`version`,`checksum`,`sizeBytes`,`downloadStatus`,`lastUpdatedAt`) VALUES (?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: MediaFileEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.remoteUrl)
        val _tmpLocalPath: String? = entity.localPath
        if (_tmpLocalPath == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpLocalPath)
        }
        statement.bindLong(4, entity.version.toLong())
        val _tmpChecksum: String? = entity.checksum
        if (_tmpChecksum == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpChecksum)
        }
        statement.bindLong(6, entity.sizeBytes)
        val _tmp: String = __converters.fromDownloadStatus(entity.downloadStatus)
        statement.bindText(7, _tmp)
        statement.bindLong(8, entity.lastUpdatedAt)
      }
    }, object : EntityDeleteOrUpdateAdapter<MediaFileEntity>() {
      protected override fun createQuery(): String = "UPDATE `media_files` SET `id` = ?,`remoteUrl` = ?,`localPath` = ?,`version` = ?,`checksum` = ?,`sizeBytes` = ?,`downloadStatus` = ?,`lastUpdatedAt` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: MediaFileEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.remoteUrl)
        val _tmpLocalPath: String? = entity.localPath
        if (_tmpLocalPath == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpLocalPath)
        }
        statement.bindLong(4, entity.version.toLong())
        val _tmpChecksum: String? = entity.checksum
        if (_tmpChecksum == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpChecksum)
        }
        statement.bindLong(6, entity.sizeBytes)
        val _tmp: String = __converters.fromDownloadStatus(entity.downloadStatus)
        statement.bindText(7, _tmp)
        statement.bindLong(8, entity.lastUpdatedAt)
        statement.bindText(9, entity.id)
      }
    })
  }

  public override suspend fun upsertAll(mediaFiles: List<MediaFileEntity>): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfMediaFileEntity.upsert(_connection, mediaFiles)
  }

  public override suspend fun upsert(mediaFile: MediaFileEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfMediaFileEntity.upsert(_connection, mediaFile)
  }

  public override fun observeAll(): Flow<List<MediaFileEntity>> {
    val _sql: String = "SELECT * FROM media_files"
    return createFlow(__db, false, arrayOf("media_files")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfRemoteUrl: Int = getColumnIndexOrThrow(_stmt, "remoteUrl")
        val _columnIndexOfLocalPath: Int = getColumnIndexOrThrow(_stmt, "localPath")
        val _columnIndexOfVersion: Int = getColumnIndexOrThrow(_stmt, "version")
        val _columnIndexOfChecksum: Int = getColumnIndexOrThrow(_stmt, "checksum")
        val _columnIndexOfSizeBytes: Int = getColumnIndexOrThrow(_stmt, "sizeBytes")
        val _columnIndexOfDownloadStatus: Int = getColumnIndexOrThrow(_stmt, "downloadStatus")
        val _columnIndexOfLastUpdatedAt: Int = getColumnIndexOrThrow(_stmt, "lastUpdatedAt")
        val _result: MutableList<MediaFileEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: MediaFileEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpRemoteUrl: String
          _tmpRemoteUrl = _stmt.getText(_columnIndexOfRemoteUrl)
          val _tmpLocalPath: String?
          if (_stmt.isNull(_columnIndexOfLocalPath)) {
            _tmpLocalPath = null
          } else {
            _tmpLocalPath = _stmt.getText(_columnIndexOfLocalPath)
          }
          val _tmpVersion: Int
          _tmpVersion = _stmt.getLong(_columnIndexOfVersion).toInt()
          val _tmpChecksum: String?
          if (_stmt.isNull(_columnIndexOfChecksum)) {
            _tmpChecksum = null
          } else {
            _tmpChecksum = _stmt.getText(_columnIndexOfChecksum)
          }
          val _tmpSizeBytes: Long
          _tmpSizeBytes = _stmt.getLong(_columnIndexOfSizeBytes)
          val _tmpDownloadStatus: DownloadStatus
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfDownloadStatus)
          _tmpDownloadStatus = __converters.toDownloadStatus(_tmp)
          val _tmpLastUpdatedAt: Long
          _tmpLastUpdatedAt = _stmt.getLong(_columnIndexOfLastUpdatedAt)
          _item = MediaFileEntity(_tmpId,_tmpRemoteUrl,_tmpLocalPath,_tmpVersion,_tmpChecksum,_tmpSizeBytes,_tmpDownloadStatus,_tmpLastUpdatedAt)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getById(id: String): MediaFileEntity? {
    val _sql: String = "SELECT * FROM media_files WHERE id = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfRemoteUrl: Int = getColumnIndexOrThrow(_stmt, "remoteUrl")
        val _columnIndexOfLocalPath: Int = getColumnIndexOrThrow(_stmt, "localPath")
        val _columnIndexOfVersion: Int = getColumnIndexOrThrow(_stmt, "version")
        val _columnIndexOfChecksum: Int = getColumnIndexOrThrow(_stmt, "checksum")
        val _columnIndexOfSizeBytes: Int = getColumnIndexOrThrow(_stmt, "sizeBytes")
        val _columnIndexOfDownloadStatus: Int = getColumnIndexOrThrow(_stmt, "downloadStatus")
        val _columnIndexOfLastUpdatedAt: Int = getColumnIndexOrThrow(_stmt, "lastUpdatedAt")
        val _result: MediaFileEntity?
        if (_stmt.step()) {
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpRemoteUrl: String
          _tmpRemoteUrl = _stmt.getText(_columnIndexOfRemoteUrl)
          val _tmpLocalPath: String?
          if (_stmt.isNull(_columnIndexOfLocalPath)) {
            _tmpLocalPath = null
          } else {
            _tmpLocalPath = _stmt.getText(_columnIndexOfLocalPath)
          }
          val _tmpVersion: Int
          _tmpVersion = _stmt.getLong(_columnIndexOfVersion).toInt()
          val _tmpChecksum: String?
          if (_stmt.isNull(_columnIndexOfChecksum)) {
            _tmpChecksum = null
          } else {
            _tmpChecksum = _stmt.getText(_columnIndexOfChecksum)
          }
          val _tmpSizeBytes: Long
          _tmpSizeBytes = _stmt.getLong(_columnIndexOfSizeBytes)
          val _tmpDownloadStatus: DownloadStatus
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfDownloadStatus)
          _tmpDownloadStatus = __converters.toDownloadStatus(_tmp)
          val _tmpLastUpdatedAt: Long
          _tmpLastUpdatedAt = _stmt.getLong(_columnIndexOfLastUpdatedAt)
          _result = MediaFileEntity(_tmpId,_tmpRemoteUrl,_tmpLocalPath,_tmpVersion,_tmpChecksum,_tmpSizeBytes,_tmpDownloadStatus,_tmpLastUpdatedAt)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteNotIn(keepIds: Set<String>) {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("DELETE FROM media_files WHERE id NOT IN (")
    val _inputSize: Int = keepIds.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: String in keepIds) {
          _stmt.bindText(_argIndex, _item)
          _argIndex++
        }
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun clearAllDownloads(status: DownloadStatus) {
    val _sql: String = "UPDATE media_files SET localPath = NULL, downloadStatus = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: String = __converters.fromDownloadStatus(status)
        _stmt.bindText(_argIndex, _tmp)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
