package com.neoscoder.signora.core.database.relation

import androidx.room.Embedded
import androidx.room.Relation
import com.neoscoder.signora.core.database.entity.PlaylistEntity
import com.neoscoder.signora.core.database.entity.PlaylistItemEntity

data class PlaylistWithItemsEntity(
    @Embedded val playlist: PlaylistEntity,
    @Relation(parentColumn = "id", entityColumn = "playlistId")
    val items: List<PlaylistItemEntity>,
)
