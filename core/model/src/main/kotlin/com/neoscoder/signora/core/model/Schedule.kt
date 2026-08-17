package com.neoscoder.signora.core.model

/**
 * [startMinuteOfDay]/[endMinuteOfDay] are minutes since local midnight (0..1440).
 * [daysOfWeekMask] is a Monday=bit0..Sunday=bit6 bitmask; null means every day
 * (used for [ScheduleType.DAILY]/[ScheduleType.ONE_TIME]).
 */
data class Schedule(
    val id: String,
    val name: String,
    val type: ScheduleType,
    val startMinuteOfDay: Int,
    val endMinuteOfDay: Int,
    val playlistId: String,
    val daysOfWeekMask: Int?,
    val enabled: Boolean,
)
