package com.neoscoder.signora.core.database.dao

import androidx.collection.ArrayMap
import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.EntityUpsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.appendPlaceholders
import androidx.room.util.getColumnIndex
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performInTransactionSuspending
import androidx.room.util.performSuspending
import androidx.room.util.recursiveFetchArrayMap
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.SQLiteStatement
import com.neoscoder.signora.core.database.entity.PlaylistEntity
import com.neoscoder.signora.core.database.entity.PlaylistItemEntity
import com.neoscoder.signora.core.database.relation.PlaylistWithItemsEntity
import javax.`annotation`.processing.Generated
import kotlin.Boolean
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
public class PlaylistDao_Impl(
  __db: RoomDatabase,
) : PlaylistDao {
  private val __db: RoomDatabase

  private val __upsertAdapterOfPlaylistEntity: EntityUpsertAdapter<PlaylistEntity>

  private val __upsertAdapterOfPlaylistItemEntity: EntityUpsertAdapter<PlaylistItemEntity>
  init {
    this.__db = __db
    this.__upsertAdapterOfPlaylistEntity = EntityUpsertAdapter<PlaylistEntity>(object : EntityInsertAdapter<PlaylistEntity>() {
      protected override fun createQuery(): String = "INSERT INTO `playlists` (`id`,`name`,`repeat`,`updatedAt`) VALUES (?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: PlaylistEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.name)
        val _tmp: Int = if (entity.repeat) 1 else 0
        statement.bindLong(3, _tmp.toLong())
        statement.bindLong(4, entity.updatedAt)
      }
    }, object : EntityDeleteOrUpdateAdapter<PlaylistEntity>() {
      protected override fun createQuery(): String = "UPDATE `playlists` SET `id` = ?,`name` = ?,`repeat` = ?,`updatedAt` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: PlaylistEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.name)
        val _tmp: Int = if (entity.repeat) 1 else 0
        statement.bindLong(3, _tmp.toLong())
        statement.bindLong(4, entity.updatedAt)
        statement.bindText(5, entity.id)
      }
    })
    this.__upsertAdapterOfPlaylistItemEntity = EntityUpsertAdapter<PlaylistItemEntity>(object : EntityInsertAdapter<PlaylistItemEntity>() {
      protected override fun createQuery(): String = "INSERT INTO `playlist_items` (`id`,`playlistId`,`contentId`,`position`,`durationOverrideMillis`,`enabled`) VALUES (?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: PlaylistItemEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.playlistId)
        statement.bindText(3, entity.contentId)
        statement.bindLong(4, entity.position.toLong())
        val _tmpDurationOverrideMillis: Long? = entity.durationOverrideMillis
        if (_tmpDurationOverrideMillis == null) {
          statement.bindNull(5)
        } else {
          statement.bindLong(5, _tmpDurationOverrideMillis)
        }
        val _tmp: Int = if (entity.enabled) 1 else 0
        statement.bindLong(6, _tmp.toLong())
      }
    }, object : EntityDeleteOrUpdateAdapter<PlaylistItemEntity>() {
      protected override fun createQuery(): String = "UPDATE `playlist_items` SET `id` = ?,`playlistId` = ?,`contentId` = ?,`position` = ?,`durationOverrideMillis` = ?,`enabled` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: PlaylistItemEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.playlistId)
        statement.bindText(3, entity.contentId)
        statement.bindLong(4, entity.position.toLong())
        val _tmpDurationOverrideMillis: Long? = entity.durationOverrideMillis
        if (_tmpDurationOverrideMillis == null) {
          statement.bindNull(5)
        } else {
          statement.bindLong(5, _tmpDurationOverrideMillis)
        }
        val _tmp: Int = if (entity.enabled) 1 else 0
        statement.bindLong(6, _tmp.toLong())
        statement.bindText(7, entity.id)
      }
    })
  }

  public override suspend fun replacePlaylistWithItems(playlist: PlaylistEntity, items: List<PlaylistItemEntity>): Unit = performInTransactionSuspending(__db) {
    super@PlaylistDao_Impl.replacePlaylistWithItems(playlist, items)
  }

  public override suspend fun upsertPlaylist(playlist: PlaylistEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfPlaylistEntity.upsert(_connection, playlist)
  }

  public override suspend fun upsertItems(items: List<PlaylistItemEntity>): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfPlaylistItemEntity.upsert(_connection, items)
  }

  public override fun observeAllWithItems(): Flow<List<PlaylistWithItemsEntity>> {
    val _sql: String = "SELECT * FROM playlists"
    return createFlow(__db, true, arrayOf("playlist_items", "playlists")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfRepeat: Int = getColumnIndexOrThrow(_stmt, "repeat")
        val _columnIndexOfUpdatedAt: Int = getColumnIndexOrThrow(_stmt, "updatedAt")
        val _collectionItems: ArrayMap<String, MutableList<PlaylistItemEntity>> = ArrayMap<String, MutableList<PlaylistItemEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionItems.containsKey(_tmpKey)) {
            _collectionItems.put(_tmpKey, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipplaylistItemsAscomNeoscoderSignoraCoreDatabaseEntityPlaylistItemEntity(_connection, _collectionItems)
        val _result: MutableList<PlaylistWithItemsEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: PlaylistWithItemsEntity
          val _tmpPlaylist: PlaylistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpRepeat: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfRepeat).toInt()
          _tmpRepeat = _tmp != 0
          val _tmpUpdatedAt: Long
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt)
          _tmpPlaylist = PlaylistEntity(_tmpId,_tmpName,_tmpRepeat,_tmpUpdatedAt)
          val _tmpItemsCollection: MutableList<PlaylistItemEntity>
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          _tmpItemsCollection = _collectionItems.getValue(_tmpKey_1)
          _item = PlaylistWithItemsEntity(_tmpPlaylist,_tmpItemsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun observeWithItems(playlistId: String): Flow<PlaylistWithItemsEntity?> {
    val _sql: String = "SELECT * FROM playlists WHERE id = ?"
    return createFlow(__db, true, arrayOf("playlist_items", "playlists")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, playlistId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfRepeat: Int = getColumnIndexOrThrow(_stmt, "repeat")
        val _columnIndexOfUpdatedAt: Int = getColumnIndexOrThrow(_stmt, "updatedAt")
        val _collectionItems: ArrayMap<String, MutableList<PlaylistItemEntity>> = ArrayMap<String, MutableList<PlaylistItemEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionItems.containsKey(_tmpKey)) {
            _collectionItems.put(_tmpKey, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipplaylistItemsAscomNeoscoderSignoraCoreDatabaseEntityPlaylistItemEntity(_connection, _collectionItems)
        val _result: PlaylistWithItemsEntity?
        if (_stmt.step()) {
          val _tmpPlaylist: PlaylistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpRepeat: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfRepeat).toInt()
          _tmpRepeat = _tmp != 0
          val _tmpUpdatedAt: Long
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt)
          _tmpPlaylist = PlaylistEntity(_tmpId,_tmpName,_tmpRepeat,_tmpUpdatedAt)
          val _tmpItemsCollection: MutableList<PlaylistItemEntity>
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          _tmpItemsCollection = _collectionItems.getValue(_tmpKey_1)
          _result = PlaylistWithItemsEntity(_tmpPlaylist,_tmpItemsCollection)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteItemsForPlaylist(playlistId: String) {
    val _sql: String = "DELETE FROM playlist_items WHERE playlistId = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, playlistId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteNotIn(keepIds: Set<String>) {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("DELETE FROM playlists WHERE id NOT IN (")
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

  private fun __fetchRelationshipplaylistItemsAscomNeoscoderSignoraCoreDatabaseEntityPlaylistItemEntity(_connection: SQLiteConnection, _map: ArrayMap<String, MutableList<PlaylistItemEntity>>) {
    val __mapKeySet: Set<String> = _map.keys
    if (__mapKeySet.isEmpty()) {
      return
    }
    if (_map.size > 999) {
      recursiveFetchArrayMap(_map, true) { _tmpMap ->
        __fetchRelationshipplaylistItemsAscomNeoscoderSignoraCoreDatabaseEntityPlaylistItemEntity(_connection, _tmpMap)
      }
      return
    }
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT `id`,`playlistId`,`contentId`,`position`,`durationOverrideMillis`,`enabled` FROM `playlist_items` WHERE `playlistId` IN (")
    val _inputSize: Int = __mapKeySet.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    val _stmt: SQLiteStatement = _connection.prepare(_sql)
    var _argIndex: Int = 1
    for (_item: String in __mapKeySet) {
      _stmt.bindText(_argIndex, _item)
      _argIndex++
    }
    try {
      val _itemKeyIndex: Int = getColumnIndex(_stmt, "playlistId")
      if (_itemKeyIndex == -1) {
        return
      }
      val _columnIndexOfId: Int = 0
      val _columnIndexOfPlaylistId: Int = 1
      val _columnIndexOfContentId: Int = 2
      val _columnIndexOfPosition: Int = 3
      val _columnIndexOfDurationOverrideMillis: Int = 4
      val _columnIndexOfEnabled: Int = 5
      while (_stmt.step()) {
        val _tmpKey: String
        _tmpKey = _stmt.getText(_itemKeyIndex)
        val _tmpRelation: MutableList<PlaylistItemEntity>? = _map.get(_tmpKey)
        if (_tmpRelation != null) {
          val _item_1: PlaylistItemEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpPlaylistId: String
          _tmpPlaylistId = _stmt.getText(_columnIndexOfPlaylistId)
          val _tmpContentId: String
          _tmpContentId = _stmt.getText(_columnIndexOfContentId)
          val _tmpPosition: Int
          _tmpPosition = _stmt.getLong(_columnIndexOfPosition).toInt()
          val _tmpDurationOverrideMillis: Long?
          if (_stmt.isNull(_columnIndexOfDurationOverrideMillis)) {
            _tmpDurationOverrideMillis = null
          } else {
            _tmpDurationOverrideMillis = _stmt.getLong(_columnIndexOfDurationOverrideMillis)
          }
          val _tmpEnabled: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfEnabled).toInt()
          _tmpEnabled = _tmp != 0
          _item_1 = PlaylistItemEntity(_tmpId,_tmpPlaylistId,_tmpContentId,_tmpPosition,_tmpDurationOverrideMillis,_tmpEnabled)
          _tmpRelation.add(_item_1)
        }
      }
    } finally {
      _stmt.close()
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
