package com.neoscoder.signora.sync.domain

import com.neoscoder.signora.core.network.dto.ContentVersionDto
import org.junit.Assert.assertEquals
import org.junit.Test

class SyncDiffTest {

    @Test
    fun `new content is marked to fetch`() {
        val diff = computeSyncDiff(emptyMap(), listOf(ContentVersionDto("a", 1, null)))

        assertEquals(setOf("a"), diff.toFetch)
        assertEquals(emptySet<String>(), diff.toPrune)
    }

    @Test
    fun `unchanged version is not refetched`() {
        val diff = computeSyncDiff(mapOf("a" to 1), listOf(ContentVersionDto("a", 1, null)))

        assertEquals(emptySet<String>(), diff.toFetch)
    }

    @Test
    fun `changed version is refetched`() {
        val diff = computeSyncDiff(mapOf("a" to 1), listOf(ContentVersionDto("a", 2, null)))

        assertEquals(setOf("a"), diff.toFetch)
    }

    @Test
    fun `local content missing from remote is pruned`() {
        val diff = computeSyncDiff(mapOf("a" to 1, "b" to 1), listOf(ContentVersionDto("a", 1, null)))

        assertEquals(setOf("b"), diff.toPrune)
    }
}
