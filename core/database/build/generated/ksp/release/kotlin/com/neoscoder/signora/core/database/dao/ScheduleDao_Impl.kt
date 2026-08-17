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
import com.neoscoder.signora.core.database.entity.ScheduleEntity
import com.neoscoder.signora.core.model.ScheduleType
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Int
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
public class ScheduleDao_Impl(
  __db: RoomDatabase,
) : ScheduleDao {
  private val __db: RoomDatabase

  private val __upsertAdapterOfScheduleEntity: EntityUpsertAdapter<ScheduleEntity>

  private val __converters: Converters = Converters()
  init {
    this.__db = __db
    this.__upsertAdapterOfScheduleEntity = EntityUpsertAdapter<ScheduleEntity>(object : EntityInsertAdapter<ScheduleEntity>() {
      protected override fun createQuery(): String = "INSERT INTO `schedules` (`id`,`name`,`type`,`startMinuteOfDay`,`endMinuteOfDay`,`playlistId`,`daysOfWeekMask`,`enabled`) VALUES (?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: ScheduleEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.name)
        val _tmp: String = __converters.fromScheduleType(entity.type)
        statement.bindText(3, _tmp)
        statement.bindLong(4, entity.startMinuteOfDay.toLong())
        statement.bindLong(5, entity.endMinuteOfDay.toLong())
        statement.bindText(6, entity.playlistId)
        val _tmpDaysOfWeekMask: Int? = entity.daysOfWeekMask
        if (_tmpDaysOfWeekMask == null) {
          statement.bindNull(7)
        } else {
          statement.bindLong(7, _tmpDaysOfWeekMask.toLong())
        }
        val _tmp_1: Int = if (entity.enabled) 1 else 0
        statement.bindLong(8, _tmp_1.toLong())
      }
    }, object : EntityDeleteOrUpdateAdapter<ScheduleEntity>() {
      protected override fun createQuery(): String = "UPDATE `schedules` SET `id` = ?,`name` = ?,`type` = ?,`startMinuteOfDay` = ?,`endMinuteOfDay` = ?,`playlistId` = ?,`daysOfWeekMask` = ?,`enabled` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: ScheduleEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.name)
        val _tmp: String = __converters.fromScheduleType(entity.type)
        statement.bindText(3, _tmp)
        statement.bindLong(4, entity.startMinuteOfDay.toLong())
        statement.bindLong(5, entity.endMinuteOfDay.toLong())
        statement.bindText(6, entity.playlistId)
        val _tmpDaysOfWeekMask: Int? = entity.daysOfWeekMask
        if (_tmpDaysOfWeekMask == null) {
          statement.bindNull(7)
        } else {
          statement.bindLong(7, _tmpDaysOfWeekMask.toLong())
        }
        val _tmp_1: Int = if (entity.enabled) 1 else 0
        statement.bindLong(8, _tmp_1.toLong())
        statement.bindText(9, entity.id)
      }
    })
  }

  public override suspend fun upsert(schedule: ScheduleEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfScheduleEntity.upsert(_connection, schedule)
  }

  public override fun observeAll(): Flow<List<ScheduleEntity>> {
    val _sql: String = "SELECT * FROM schedules"
    return createFlow(__db, false, arrayOf("schedules")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfType: Int = getColumnIndexOrThrow(_stmt, "type")
        val _columnIndexOfStartMinuteOfDay: Int = getColumnIndexOrThrow(_stmt, "startMinuteOfDay")
        val _columnIndexOfEndMinuteOfDay: Int = getColumnIndexOrThrow(_stmt, "endMinuteOfDay")
        val _columnIndexOfPlaylistId: Int = getColumnIndexOrThrow(_stmt, "playlistId")
        val _columnIndexOfDaysOfWeekMask: Int = getColumnIndexOrThrow(_stmt, "daysOfWeekMask")
        val _columnIndexOfEnabled: Int = getColumnIndexOrThrow(_stmt, "enabled")
        val _result: MutableList<ScheduleEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: ScheduleEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpType: ScheduleType
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfType)
          _tmpType = __converters.toScheduleType(_tmp)
          val _tmpStartMinuteOfDay: Int
          _tmpStartMinuteOfDay = _stmt.getLong(_columnIndexOfStartMinuteOfDay).toInt()
          val _tmpEndMinuteOfDay: Int
          _tmpEndMinuteOfDay = _stmt.getLong(_columnIndexOfEndMinuteOfDay).toInt()
          val _tmpPlaylistId: String
          _tmpPlaylistId = _stmt.getText(_columnIndexOfPlaylistId)
          val _tmpDaysOfWeekMask: Int?
          if (_stmt.isNull(_columnIndexOfDaysOfWeekMask)) {
            _tmpDaysOfWeekMask = null
          } else {
            _tmpDaysOfWeekMask = _stmt.getLong(_columnIndexOfDaysOfWeekMask).toInt()
          }
          val _tmpEnabled: Boolean
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_columnIndexOfEnabled).toInt()
          _tmpEnabled = _tmp_1 != 0
          _item = ScheduleEntity(_tmpId,_tmpName,_tmpType,_tmpStartMinuteOfDay,_tmpEndMinuteOfDay,_tmpPlaylistId,_tmpDaysOfWeekMask,_tmpEnabled)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteNotIn(keepIds: Set<String>) {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("DELETE FROM schedules WHERE id NOT IN (")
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

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
