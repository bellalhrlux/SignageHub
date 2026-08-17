package com.neoscoder.signora.sync

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.IOException
import java.io.InputStream
import javax.inject.Inject

/**
 * Resolves a [com.neoscoder.signora.core.model.MediaFile.remoteUrl] to bytes.
 * `asset://` is our stand-in "fake CDN" (bundled sample media, Phase 3/4);
 * `http(s)://` goes through the real (Hilt-provided, Phase 1) [OkHttpClient] —
 * against a real backend this is the only class that would need to change.
 */
interface ContentSource {
    suspend fun open(url: String): InputStream
}

class AndroidContentSource @Inject constructor(
    @ApplicationContext private val context: Context,
    private val okHttpClient: OkHttpClient,
) : ContentSource {

    override suspend fun open(url: String): InputStream = withContext(Dispatchers.IO) {
        when {
            url.startsWith("asset://") -> context.assets.open(url.removePrefix("asset://").trimStart('/'))
            url.startsWith("http://") || url.startsWith("https://") -> openHttp(url)
            else -> throw IOException("Unsupported content URI scheme: $url")
        }
    }

    private fun openHttp(url: String): InputStream {
        val response = okHttpClient.newCall(Request.Builder().url(url).build()).execute()
        if (!response.isSuccessful) {
            response.close()
            throw IOException("HTTP ${response.code} fetching $url")
        }
        return response.body?.byteStream() ?: run {
            response.close()
            throw IOException("Empty response body fetching $url")
        }
    }
}
