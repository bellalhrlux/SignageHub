package com.neoscoder.signora.core.network.fake

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FakeBackendDataTest {

    @Test
    fun `issues a command every 4th heartbeat and stops once one is pending`() {
        val backend = FakeBackendData()

        repeat(3) { assertTrue(backend.heartbeatCommands().isEmpty()) }
        val fourth = backend.heartbeatCommands()
        assertEquals(1, fourth.size)
        assertEquals("SYNC_NOW", fourth.first().type)

        // Still pending, so further heartbeats don't pile up a second command.
        val fifth = backend.heartbeatCommands()
        assertEquals(fourth, fifth)
    }

    @Test
    fun `acknowledging a command clears it so a new one can be issued later`() {
        val backend = FakeBackendData()

        repeat(4) { backend.heartbeatCommands() }
        val issued = backend.heartbeatCommands().single()

        backend.acknowledgeCommand(issued.id)

        assertTrue(backend.heartbeatCommands().isEmpty())
    }
}
