package com.neoscoder.signora.core.common

import java.time.LocalDateTime

/**
 * Abstraction over "now" so time-dependent logic (schedule selection) can be
 * unit tested without waiting on the real clock.
 */
interface TimeProvider {
    fun now(): LocalDateTime
}

class SystemTimeProvider : TimeProvider {
    override fun now(): LocalDateTime = LocalDateTime.now()
}
