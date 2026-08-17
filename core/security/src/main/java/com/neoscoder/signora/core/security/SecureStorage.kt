package com.neoscoder.signora.core.security

/**
 * Android Keystore-backed secure storage for credentials such as auth tokens
 * and device identity. Never persist secrets outside of an implementation of
 * this interface.
 */
interface SecureStorage {
    fun putString(key: String, value: String)
    fun getString(key: String): String?
    fun remove(key: String)
    fun clear()
}
