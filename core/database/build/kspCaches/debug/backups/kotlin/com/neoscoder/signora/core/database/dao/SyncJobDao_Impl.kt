package com.neoscoder.signora.core.database.dao

import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.neoscoder.signora.core.database.converter.Converters
import com.neoscoder.signora.core.database.entity.SyncJobEntity
import com.neoscoder.signora.core.model.SyncStatus
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class SyncJobDao_Impl(
  __db: RoomDatabase,
) : SyncJobDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfSyncJobEntity: EntityInsertAdapter<SyncJobEntity>

  private val __converters: Converters = Converters()
  init {
    this.__db = __db
    this.__insertAdapterOfSyncJobEntity = object : EntityInsertAdapter<SyncJobEntity>() {
      protected override fun createQuery(): String = "INSERT OR ABORT INTO `sync_jobs` (`id`,`status`,`startedAt`,`finishedAt`,`errorMessage`) VALUES (nullif(?, 0),?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: SyncJobEntity) {
        statement.bindLong(1, entity.id)
        val _tmp: String = __converters.fromSyncStatus(entity.status)
        statement.bindText(2, _tmp)
        statement.bindLong(3, entity.startedAt)
        val _tmpFinishedAt: Long? = entity.finishedAt
        if (_tmpFinishedAt == null) {
          statement.bindNull(4)
        } else {
          statement.bindLong(4, _tmpFinishedAt)
        }
        val _tmpErrorMessage: String? = entity.errorMessage
        if (_tmpErrorMessage == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpErrorMessage)
        }
      }
    }
  }

  public override suspend fun insert(job: SyncJobEntity): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfSyncJobEntity.insertAndReturnId(_connection, job)
    _result
  }

  public override fun observeLatest(): Flow<SyncJobEntity?> {
    val _sql: String = "SELECT * FROM sync_jobs ORDER BY startedAt DESC LIMIT 1"
    return createFlow(__db, false, arrayOf("sync_jobs")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfStatus: Int = getColumnIndexOrThrow(_stmt, "status")
        val _columnIndexOfStartedAt: Int = getColumnIndexOrThrow(_stmt, "startedAt")
        val _columnIndexOfFinishedAt: Int = getColumnIndexOrThrow(_stmt, "finishedAt")
        val _columnIndexOfErrorMessage: Int = getColumnIndexOrThrow(_stmt, "errorMessage")
        val _result: SyncJobEntity?
        if (_stmt.step()) {
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpStatus: SyncStatus
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfStatus)
          _tmpStatus = __converters.toSyncStatus(_tmp)
          val _tmpStartedAt: Long
          _tmpStartedAt = _stmt.getLong(_columnIndexOfStartedAt)
          val _tmpFinishedAt: Long?
          if (_stmt.isNull(_columnIndexOfFinishedAt)) {
            _tmpFinishedAt = null
          } else {
            _tmpFinishedAt = _stmt.getLong(_columnIndexOfFinishedAt)
          }
          val _tmpErrorMessage: String?
          if (_stmt.isNull(_columnIndexOfErrorMessage)) {
            _tmpErrorMessage = null
          } else {
            _tmpErrorMessage = _stmt.getText(_columnIndexOfErrorMessage)
          }
          _result = SyncJobEntity(_tmpId,_tmpStatus,_tmpStartedAt,_tmpFinishedAt,_tmpErrorMessage)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updateResult(
    id: Long,
    status: SyncStatus,
    finishedAt: Long,
    errorMessage: String?,
  ) {
    val _sql: String = "UPDATE sync_jobs SET status = ?, finishedAt = ?, errorMessage = ? WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: String = __converters.fromSyncStatus(status)
        _stmt.bindText(_argIndex, _tmp)
        _argIndex = 2
        _stmt.bindLong(_argIndex, finishedAt)
        _argIndex = 3
        if (errorMessage == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindText(_argIndex, errorMessage)
        }
        _argIndex = 4
        _stmt.bindLong(_argIndex, id)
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
