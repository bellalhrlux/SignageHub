package com.neoscoder.signora.core.logging

/**
 * Centralized logging abstraction. Implementations must never emit tokens,
 * passwords, or other sensitive backend data.
 */
interface AppLogger {
    fun debug(tag: String, message: String)
    fun info(tag: String, message: String)
    fun warning(tag: String, message: String, throwable: Throwable? = null)
    fun error(tag: String, message: String, throwable: Throwable? = null)
}
