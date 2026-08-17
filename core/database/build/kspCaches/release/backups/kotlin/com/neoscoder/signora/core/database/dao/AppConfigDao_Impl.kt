package com.neoscoder.signora.core.database.dao

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.EntityUpsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.neoscoder.signora.core.database.entity.AppConfigEntity
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class AppConfigDao_Impl(
  __db: RoomDatabase,
) : AppConfigDao {
  private val __db: RoomDatabase

  private val __upsertAdapterOfAppConfigEntity: EntityUpsertAdapter<AppConfigEntity>
  init {
    this.__db = __db
    this.__upsertAdapterOfAppConfigEntity = EntityUpsertAdapter<AppConfigEntity>(object : EntityInsertAdapter<AppConfigEntity>() {
      protected override fun createQuery(): String = "INSERT INTO `app_config` (`id`,`minSyncIntervalMinutes`,`heartbeatIntervalMinutes`,`updatedAt`) VALUES (?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: AppConfigEntity) {
        statement.bindText(1, entity.id)
        statement.bindLong(2, entity.minSyncIntervalMinutes.toLong())
        statement.bindLong(3, entity.heartbeatIntervalMinutes.toLong())
        statement.bindLong(4, entity.updatedAt)
      }
    }, object : EntityDeleteOrUpdateAdapter<AppConfigEntity>() {
      protected override fun createQuery(): String = "UPDATE `app_config` SET `id` = ?,`minSyncIntervalMinutes` = ?,`heartbeatIntervalMinutes` = ?,`updatedAt` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: AppConfigEntity) {
        statement.bindText(1, entity.id)
        statement.bindLong(2, entity.minSyncIntervalMinutes.toLong())
        statement.bindLong(3, entity.heartbeatIntervalMinutes.toLong())
        statement.bindLong(4, entity.updatedAt)
        statement.bindText(5, entity.id)
      }
    })
  }

  public override suspend fun upsert(config: AppConfigEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfAppConfigEntity.upsert(_connection, config)
  }

  public override fun observe(): Flow<AppConfigEntity?> {
    val _sql: String = "SELECT * FROM app_config WHERE id = 'app_config'"
    return createFlow(__db, false, arrayOf("app_config")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfMinSyncIntervalMinutes: Int = getColumnIndexOrThrow(_stmt, "minSyncIntervalMinutes")
        val _columnIndexOfHeartbeatIntervalMinutes: Int = getColumnIndexOrThrow(_stmt, "heartbeatIntervalMinutes")
        val _columnIndexOfUpdatedAt: Int = getColumnIndexOrThrow(_stmt, "updatedAt")
        val _result: AppConfigEntity?
        if (_stmt.step()) {
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpMinSyncIntervalMinutes: Int
          _tmpMinSyncIntervalMinutes = _stmt.getLong(_columnIndexOfMinSyncIntervalMinutes).toInt()
          val _tmpHeartbeatIntervalMinutes: Int
          _tmpHeartbeatIntervalMinutes = _stmt.getLong(_columnIndexOfHeartbeatIntervalMinutes).toInt()
          val _tmpUpdatedAt: Long
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt)
          _result = AppConfigEntity(_tmpId,_tmpMinSyncIntervalMinutes,_tmpHeartbeatIntervalMinutes,_tmpUpdatedAt)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
