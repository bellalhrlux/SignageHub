package com.neoscoder.signora.core.security

import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Device identity persistence: an [installationId] generated once locally
 * (never a fragile hardware identifier, per spec) and the backend-issued
 * auth token, both kept in Keystore-backed [SecureStorage] rather than Room
 * (Room is not a secure store).
 */
interface DeviceIdentityStore {
    fun getOrCreateInstallationId(): String
    fun saveAuthToken(token: String)
    fun getAuthToken(): String?
}

@Singleton
class SecureDeviceIdentityStore @Inject constructor(
    private val secureStorage: SecureStorage,
) : DeviceIdentityStore {

    override fun getOrCreateInstallationId(): String {
        secureStorage.getString(KEY_INSTALLATION_ID)?.let { return it }
        val newId = UUID.randomUUID().toString()
        secureStorage.putString(KEY_INSTALLATION_ID, newId)
        return newId
    }

    override fun saveAuthToken(token: String) {
        secureStorage.putString(KEY_AUTH_TOKEN, token)
    }

    override fun getAuthToken(): String? = secureStorage.getString(KEY_AUTH_TOKEN)

    private companion object {
        const val KEY_INSTALLATION_ID = "installation_id"
        const val KEY_AUTH_TOKEN = "auth_token"
    }
}
