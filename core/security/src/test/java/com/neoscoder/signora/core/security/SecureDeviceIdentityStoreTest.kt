package com.neoscoder.signora.core.security

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

private class FakeSecureStorage : SecureStorage {
    private val values = mutableMapOf<String, String>()
    override fun putString(key: String, value: String) { values[key] = value }
    override fun getString(key: String): String? = values[key]
    override fun remove(key: String) { values.remove(key) }
    override fun clear() { values.clear() }
}

class SecureDeviceIdentityStoreTest {

    @Test
    fun `installation id is generated once and stays stable`() {
        val store = SecureDeviceIdentityStore(FakeSecureStorage())

        val first = store.getOrCreateInstallationId()
        val second = store.getOrCreateInstallationId()

        assertEquals(first, second)
    }

    @Test
    fun `different stores over the same backing storage see the same installation id`() {
        val backing = FakeSecureStorage()
        val first = SecureDeviceIdentityStore(backing).getOrCreateInstallationId()
        val second = SecureDeviceIdentityStore(backing).getOrCreateInstallationId()

        assertEquals(first, second)
    }

    @Test
    fun `auth token round-trips and is absent until saved`() {
        val store = SecureDeviceIdentityStore(FakeSecureStorage())

        assertNull(store.getAuthToken())

        store.saveAuthToken("fake-token-123")

        assertEquals("fake-token-123", store.getAuthToken())
    }
}
