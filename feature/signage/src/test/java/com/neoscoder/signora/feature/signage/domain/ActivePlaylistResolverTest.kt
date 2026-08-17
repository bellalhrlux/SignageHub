package com.neoscoder.signora.feature.signage.domain

import com.neoscoder.signora.core.model.Playlist
import com.neoscoder.signora.core.model.Schedule
import com.neoscoder.signora.core.model.ScheduleType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.time.LocalDateTime

class ActivePlaylistResolverTest {

    private val resolver = ActivePlaylistResolver()

    private fun playlist(id: String) = Playlist(id, "Playlist $id", repeat = true, updatedAt = 0, items = emptyList())

    @Test
    fun `picks the schedule whose time window contains now`() {
        val morning = Schedule(
            "s-morning", "Morning", ScheduleType.DAILY,
            startMinuteOfDay = 0, endMinuteOfDay = 12 * 60,
            playlistId = "p-morning", daysOfWeekMask = null, enabled = true,
        )
        val evening = Schedule(
            "s-evening", "Evening", ScheduleType.DAILY,
            startMinuteOfDay = 12 * 60, endMinuteOfDay = 24 * 60,
            playlistId = "p-evening", daysOfWeekMask = null, enabled = true,
        )
        val playlists = listOf(playlist("p-morning"), playlist("p-evening"))

        // 2026-08-16 15:00 falls inside the evening window.
        val result = resolver.resolve(listOf(morning, evening), playlists, LocalDateTime.of(2026, 8, 16, 15, 0))

        assertEquals("p-evening", result?.id)
    }

    @Test
    fun `respects day-of-week mask`() {
        val sundayOnly = Schedule(
            "s-sun", "Sunday", ScheduleType.WEEKLY,
            startMinuteOfDay = 0, endMinuteOfDay = 24 * 60,
            playlistId = "p-sun", daysOfWeekMask = 0b1000000, enabled = true, // Sunday = bit 6
        )

        // 2026-08-17 is a Monday.
        val result = resolver.resolve(listOf(sundayOnly), listOf(playlist("p-sun")), LocalDateTime.of(2026, 8, 17, 10, 0))

        assertNull(result)
    }

    @Test
    fun `disabled schedules are ignored`() {
        val disabled = Schedule(
            "s-1", "Disabled", ScheduleType.DAILY,
            startMinuteOfDay = 0, endMinuteOfDay = 24 * 60,
            playlistId = "p-1", daysOfWeekMask = null, enabled = false,
        )

        val result = resolver.resolve(listOf(disabled), listOf(playlist("p-1")), LocalDateTime.of(2026, 8, 16, 10, 0))

        assertNull(result)
    }

    @Test
    fun `returns null when no schedule matches`() {
        val result = resolver.resolve(emptyList(), emptyList(), LocalDateTime.of(2026, 8, 16, 10, 0))

        assertNull(result)
    }
}
