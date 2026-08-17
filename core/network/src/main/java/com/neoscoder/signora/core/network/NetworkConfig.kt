package com.neoscoder.signora.core.network

/**
 * Backend base URL. The real backend does not exist yet (see docs/API_CONTRACT.md,
 * added in a later phase) — this placeholder exists so Retrofit can be constructed
 * now and swapped for the real endpoint without touching call sites.
 */
object NetworkConfig {
    const val BASE_URL = "https://api.signora.example.com/"
    const val CONNECT_TIMEOUT_SECONDS = 15L
    const val READ_TIMEOUT_SECONDS = 15L
}
