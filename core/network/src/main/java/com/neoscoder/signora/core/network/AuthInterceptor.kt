package com.neoscoder.signora.core.network

import com.neoscoder.signora.core.security.DeviceIdentityStore
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

/**
 * Attaches the device auth token (Phase 5, [DeviceIdentityStore]) to
 * outgoing requests. A no-op until a token exists (before registration, or
 * against the Fake data sources, which don't use Retrofit/OkHttp at all).
 */
class AuthInterceptor @Inject constructor(
    private val deviceIdentityStore: DeviceIdentityStore,
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val original = chain.request()
        val token = deviceIdentityStore.getAuthToken()
        val request = if (token != null) {
            original.newBuilder().addHeader("Authorization", "Bearer $token").build()
        } else {
            original
        }
        return chain.proceed(request)
    }
}
