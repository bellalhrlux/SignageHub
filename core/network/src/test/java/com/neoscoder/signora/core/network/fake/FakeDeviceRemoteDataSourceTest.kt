package com.neoscoder.signora.core.network.fake

import com.neoscoder.signora.core.model.AppError
import com.neoscoder.signora.core.model.AppResult
import com.neoscoder.signora.core.network.dto.CommandAckRequestDto
import com.neoscoder.signora.core.network.dto.HeartbeatRequestDto
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class FakeDeviceRemoteDataSourceTest {

    @Test
    fun `every 4th call simulates an authentication failure`() = runTest {
        val dataSource = FakeDeviceRemoteDataSource(FakeBackendData())
        val request = HeartbeatRequestDto(currentContentId = null, appVersion = "1.0")

        repeat(3) { dataSource.heartbeat(request) }
        val fourth = dataSource.heartbeat(request)

        assertTrue(fourth is AppResult.Error && fourth.error is AppError.UnauthorizedError)
    }

    @Test
    fun `calls that aren't simulated failures succeed`() = runTest {
        val dataSource = FakeDeviceRemoteDataSource(FakeBackendData())
        val request = HeartbeatRequestDto(currentContentId = null, appVersion = "1.0")

        val result = dataSource.heartbeat(request)

        assertTrue(result is AppResult.Success)
    }

    @Test
    fun `acknowledging a command succeeds when not simulating a failure`() = runTest {
        val dataSource = FakeDeviceRemoteDataSource(FakeBackendData())

        val result = dataSource.acknowledgeCommand(CommandAckRequestDto("cmd-1", success = true))

        assertTrue(result is AppResult.Success)
    }
}
