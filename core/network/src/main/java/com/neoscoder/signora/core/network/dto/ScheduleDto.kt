package com.neoscoder.signora.core.network.dto

import kotlinx.serialization.Serializable

@Serializable
data class ScheduleDto(
    val id: String,
    val name: String,
    val type: String,
    val startMinuteOfDay: Int,
    val endMinuteOfDay: Int,
    val playlistId: String,
    val daysOfWeekMask: Int?,
    val enabled: Boolean,
)
