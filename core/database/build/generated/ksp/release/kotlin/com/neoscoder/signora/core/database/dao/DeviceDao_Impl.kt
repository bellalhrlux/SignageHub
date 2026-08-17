package com.neoscoder.signora.core.database.dao

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.EntityUpsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.neoscoder.signora.core.database.converter.Converters
import com.neoscoder.signora.core.database.entity.DeviceEntity
import com.neoscoder.signora.core.model.DeviceStatus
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
public class DeviceDao_Impl(
  __db: RoomDatabase,
) : DeviceDao {
  private val __db: RoomDatabase

  private val __upsertAdapterOfDeviceEntity: EntityUpsertAdapter<DeviceEntity>

  private val __converters: Converters = Converters()
  init {
    this.__db = __db
    this.__upsertAdapterOfDeviceEntity = EntityUpsertAdapter<DeviceEntity>(object : EntityInsertAdapter<DeviceEntity>() {
      protected override fun createQuery(): String = "INSERT INTO `devices` (`id`,`organizationId`,`name`,`status`,`registeredAt`,`lastSyncAt`) VALUES (?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: DeviceEntity) {
        statement.bindText(1, entity.id)
        val _tmpOrganizationId: String? = entity.organizationId
        if (_tmpOrganizationId == null) {
          statement.bindNull(2)
        } else {
          statement.bindText(2, _tmpOrganizationId)
        }
        val _tmpName: String? = entity.name
        if (_tmpName == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpName)
        }
        val _tmp: String = __converters.fromDeviceStatus(entity.status)
        statement.bindText(4, _tmp)
        val _tmpRegisteredAt: Long? = entity.registeredAt
        if (_tmpRegisteredAt == null) {
          statement.bindNull(5)
        } else {
          statement.bindLong(5, _tmpRegisteredAt)
        }
        val _tmpLastSyncAt: Long? = entity.lastSyncAt
        if (_tmpLastSyncAt == null) {
          statement.bindNull(6)
        } else {
          statement.bindLong(6, _tmpLastSyncAt)
        }
      }
    }, object : EntityDeleteOrUpdateAdapter<DeviceEntity>() {
      protected override fun createQuery(): String = "UPDATE `devices` SET `id` = ?,`organizationId` = ?,`name` = ?,`status` = ?,`registeredAt` = ?,`lastSyncAt` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: DeviceEntity) {
        statement.bindText(1, entity.id)
        val _tmpOrganizationId: String? = entity.organizationId
        if (_tmpOrganizationId == null) {
          statement.bindNull(2)
        } else {
          statement.bindText(2, _tmpOrganizationId)
        }
        val _tmpName: String? = entity.name
        if (_tmpName == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpName)
        }
        val _tmp: String = __converters.fromDeviceStatus(entity.status)
        statement.bindText(4, _tmp)
        val _tmpRegisteredAt: Long? = entity.registeredAt
        if (_tmpRegisteredAt == null) {
          statement.bindNull(5)
        } else {
          statement.bindLong(5, _tmpRegisteredAt)
        }
        val _tmpLastSyncAt: Long? = entity.lastSyncAt
        if (_tmpLastSyncAt == null) {
          statement.bindNull(6)
        } else {
          statement.bindLong(6, _tmpLastSyncAt)
        }
        statement.bindText(7, entity.id)
      }
    })
  }

  public override suspend fun upsert(device: DeviceEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfDeviceEntity.upsert(_connection, device)
  }

  public override fun observeDevice(): Flow<DeviceEntity?> {
    val _sql: String = "SELECT * FROM devices LIMIT 1"
    return createFlow(__db, false, arrayOf("devices")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfOrganizationId: Int = getColumnIndexOrThrow(_stmt, "organizationId")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfStatus: Int = getColumnIndexOrThrow(_stmt, "status")
        val _columnIndexOfRegisteredAt: Int = getColumnIndexOrThrow(_stmt, "registeredAt")
        val _columnIndexOfLastSyncAt: Int = getColumnIndexOrThrow(_stmt, "lastSyncAt")
        val _result: DeviceEntity?
        if (_stmt.step()) {
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpOrganizationId: String?
          if (_stmt.isNull(_columnIndexOfOrganizationId)) {
            _tmpOrganizationId = null
          } else {
            _tmpOrganizationId = _stmt.getText(_columnIndexOfOrganizationId)
          }
          val _tmpName: String?
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName)
          }
          val _tmpStatus: DeviceStatus
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfStatus)
          _tmpStatus = __converters.toDeviceStatus(_tmp)
          val _tmpRegisteredAt: Long?
          if (_stmt.isNull(_columnIndexOfRegisteredAt)) {
            _tmpRegisteredAt = null
          } else {
            _tmpRegisteredAt = _stmt.getLong(_columnIndexOfRegisteredAt)
          }
          val _tmpLastSyncAt: Long?
          if (_stmt.isNull(_columnIndexOfLastSyncAt)) {
            _tmpLastSyncAt = null
          } else {
            _tmpLastSyncAt = _stmt.getLong(_columnIndexOfLastSyncAt)
          }
          _result = DeviceEntity(_tmpId,_tmpOrganizationId,_tmpName,_tmpStatus,_tmpRegisteredAt,_tmpLastSyncAt)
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
