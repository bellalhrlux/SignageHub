package com.neoscoder.signora.feature.signage.domain

import com.neoscoder.signora.core.model.Playlist
import com.neoscoder.signora.core.model.Schedule
import java.time.LocalDateTime
import javax.inject.Inject

/**
 * Picks which playlist should be playing right now. First matching enabled
 * schedule wins — no priority/overlap resolution yet, documented as a
 * simplification since the seed data never has overlapping schedules.
 */
class ActivePlaylistResolver @Inject constructor() {

    fun resolve(schedules: List<Schedule>, playlists: List<Playlist>, now: LocalDateTime): Playlist? {
        val minuteOfDay = now.hour * 60 + now.minute
        val dayBit = now.dayOfWeek.value - 1 // Monday=0 .. Sunday=6

        val activeSchedule = schedules.firstOrNull { schedule ->
            val mask = schedule.daysOfWeekMask
            schedule.enabled &&
                minuteOfDay >= schedule.startMinuteOfDay &&
                minuteOfDay < schedule.endMinuteOfDay &&
                (mask == null || (mask shr dayBit) and 1 == 1)
        } ?: return null

        return playlists.firstOrNull { it.id == activeSchedule.playlistId }
    }
}
