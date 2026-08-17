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
import com.neoscoder.signora.core.database.entity.ContentEntity
import com.neoscoder.signora.core.model.ContentType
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
public class ContentDao_Impl(
  __db: RoomDatabase,
) : ContentDao {
  private val __db: RoomDatabase

  private val __upsertAdapterOfContentEntity: EntityUpsertAdapter<ContentEntity>

  private val __converters: Converters = Converters()
  init {
    this.__db = __db
    this.__upsertAdapterOfContentEntity = EntityUpsertAdapter<ContentEntity>(object : EntityInsertAdapter<ContentEntity>() {
      protected override fun createQuery(): String = "INSERT INTO `content` (`id`,`name`,`type`,`mediaFileId`,`durationOverrideMillis`,`version`,`updatedAt`) VALUES (?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: ContentEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.name)
        val _tmp: String = __converters.fromContentType(entity.type)
        statement.bindText(3, _tmp)
        statement.bindText(4, entity.mediaFileId)
        val _tmpDurationOverrideMillis: Long? = entity.durationOverrideMillis
        if (_tmpDurationOverrideMillis == null) {
          statement.bindNull(5)
        } else {
          statement.bindLong(5, _tmpDurationOverrideMillis)
        }
        statement.bindLong(6, entity.version.toLong())
        statement.bindLong(7, entity.updatedAt)
      }
    }, object : EntityDeleteOrUpdateAdapter<ContentEntity>() {
      protected override fun createQuery(): String = "UPDATE `content` SET `id` = ?,`name` = ?,`type` = ?,`mediaFileId` = ?,`durationOverrideMillis` = ?,`version` = ?,`updatedAt` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: ContentEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.name)
        val _tmp: String = __converters.fromContentType(entity.type)
        statement.bindText(3, _tmp)
        statement.bindText(4, entity.mediaFileId)
        val _tmpDurationOverrideMillis: Long? = entity.durationOverrideMillis
        if (_tmpDurationOverrideMillis == null) {
          statement.bindNull(5)
        } else {
          statement.bindLong(5, _tmpDurationOverrideMillis)
        }
        statement.bindLong(6, entity.version.toLong())
        statement.bindLong(7, entity.updatedAt)
        statement.bindText(8, entity.id)
      }
    })
  }

  public override suspend fun upsertAll(content: List<ContentEntity>): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfContentEntity.upsert(_connection, content)
  }

  public override fun observeAll(): Flow<List<ContentEntity>> {
    val _sql: String = "SELECT * FROM content"
    return createFlow(__db, false, arrayOf("content")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfType: Int = getColumnIndexOrThrow(_stmt, "type")
        val _columnIndexOfMediaFileId: Int = getColumnIndexOrThrow(_stmt, "mediaFileId")
        val _columnIndexOfDurationOverrideMillis: Int = getColumnIndexOrThrow(_stmt, "durationOverrideMillis")
        val _columnIndexOfVersion: Int = getColumnIndexOrThrow(_stmt, "version")
        val _columnIndexOfUpdatedAt: Int = getColumnIndexOrThrow(_stmt, "updatedAt")
        val _result: MutableList<ContentEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: ContentEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpType: ContentType
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfType)
          _tmpType = __converters.toContentType(_tmp)
          val _tmpMediaFileId: String
          _tmpMediaFileId = _stmt.getText(_columnIndexOfMediaFileId)
          val _tmpDurationOverrideMillis: Long?
          if (_stmt.isNull(_columnIndexOfDurationOverrideMillis)) {
            _tmpDurationOverrideMillis = null
          } else {
            _tmpDurationOverrideMillis = _stmt.getLong(_columnIndexOfDurationOverrideMillis)
          }
          val _tmpVersion: Int
          _tmpVersion = _stmt.getLong(_columnIndexOfVersion).toInt()
          val _tmpUpdatedAt: Long
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt)
          _item = ContentEntity(_tmpId,_tmpName,_tmpType,_tmpMediaFileId,_tmpDurationOverrideMillis,_tmpVersion,_tmpUpdatedAt)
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
    _stringBuilder.append("DELETE FROM content WHERE id NOT IN (")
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
