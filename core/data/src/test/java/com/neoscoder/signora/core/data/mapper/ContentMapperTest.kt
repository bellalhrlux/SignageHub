package com.neoscoder.signora.core.data.mapper

import com.neoscoder.signora.core.model.Content
import com.neoscoder.signora.core.model.ContentType
import org.junit.Assert.assertEquals
import org.junit.Test

class ContentMapperTest {
    @Test
    fun `domain to entity to domain round trip preserves all fields`() {
        val original = Content(
            id = "content-1",
            name = "Welcome",
            type = ContentType.VIDEO,
            mediaFileId = "media-1",
            durationOverrideMillis = 5_000,
            version = 2,
            updatedAt = 1_700_000_000,
        )

        val roundTripped = original.toEntity().toDomain()

        assertEquals(original, roundTripped)
    }
}
