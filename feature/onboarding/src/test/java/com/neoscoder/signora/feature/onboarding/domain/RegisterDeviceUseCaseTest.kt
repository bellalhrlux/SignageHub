package com.neoscoder.signora.feature.onboarding.domain

import com.neoscoder.signora.core.device.DeviceInfoProvider
import com.neoscoder.signora.core.model.AppError
import com.neoscoder.signora.core.model.AppResult
import com.neoscoder.signora.core.model.Device
import com.neoscoder.signora.core.network.dto.CommandAckRequestDto
import com.neoscoder.signora.core.network.dto.DeviceRegisterRequestDto
import com.neoscoder.signora.core.network.dto.DeviceResponseDto
import com.neoscoder.signora.core.network.dto.HeartbeatRequestDto
import com.neoscoder.signora.core.network.dto.HeartbeatResponseDto
import com.neoscoder.signora.core.network.remote.DeviceRemoteDataSource
import com.neoscoder.signora.core.security.DeviceIdentityStore
import com.neoscoder.signora.core.model.repository.DeviceRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

private class FakeDeviceRemoteDataSource(
    private val result: AppResult<DeviceResponseDto>,
) : DeviceRemoteDataSource {
    var lastRequest: DeviceRegisterRequestDto? = null
        private set

    override suspend fun register(request: DeviceRegisterRequestDto): AppResult<DeviceResponseDto> {
        lastRequest = request
        return result
    }

    override suspend fun getMe(): AppResult<DeviceResponseDto> = result
    override suspend fun heartbeat(request: HeartbeatRequestDto): AppResult<HeartbeatResponseDto> =
        AppResult.Success(HeartbeatResponseDto(0, emptyList()))
    override suspend fun acknowledgeCommand(request: CommandAckRequestDto): AppResult<Unit> = throw NotImplementedError()
}

private class FakeDeviceRepository : DeviceRepository {
    val savedDevices = mutableListOf<Device>()
    private val state = MutableStateFlow<Device?>(null)

    override fun observeDevice(): Flow<Device?> = state
    override suspend fun saveDevice(device: Device) {
        savedDevices += device
        state.value = device
    }
}

private class FakeDeviceIdentityStore : DeviceIdentityStore {
    var savedToken: String? = null
        private set

    override fun getOrCreateInstallationId(): String = "installation-123"
    override fun saveAuthToken(token: String) { savedToken = token }
    override fun getAuthToken(): String? = savedToken
}

private class FakeDeviceInfoProvider : DeviceInfoProvider {
    override val manufacturer = "TestCo"
    override val model = "test-model"
    override val androidVersion = "14"
    override val sdkInt = 34
}

class RegisterDeviceUseCaseTest {

    @Test
    fun `successful registration saves the device and the auth token`() = runTest {
        val remote = FakeDeviceRemoteDataSource(
            AppResult.Success(
                DeviceResponseDto(
                    id = "demo-device",
                    organizationId = null,
                    name = "Signora Demo Device",
                    status = "REGISTERED",
                    registeredAt = 123L,
                    authToken = "fake-token",
                ),
            ),
        )
        val repository = FakeDeviceRepository()
        val identityStore = FakeDeviceIdentityStore()
        val useCase = RegisterDeviceUseCase(remote, repository, identityStore, FakeDeviceInfoProvider())

        val result = useCase("ABC-123")

        assertTrue(result is AppResult.Success)
        assertEquals(1, repository.savedDevices.size)
        assertEquals("demo-device", repository.savedDevices.single().id)
        assertEquals("fake-token", identityStore.savedToken)
        assertEquals("installation-123", remote.lastRequest?.installationId)
        assertEquals("test-model", remote.lastRequest?.deviceModel)
    }

    @Test
    fun `a simulated auth failure saves nothing and surfaces the error`() = runTest {
        val remote = FakeDeviceRemoteDataSource(AppResult.Error(AppError.UnauthorizedError("Simulated auth failure")))
        val repository = FakeDeviceRepository()
        val identityStore = FakeDeviceIdentityStore()
        val useCase = RegisterDeviceUseCase(remote, repository, identityStore, FakeDeviceInfoProvider())

        val result = useCase("ABC-123")

        assertTrue(result is AppResult.Error)
        assertTrue((result as AppResult.Error).error is AppError.UnauthorizedError)
        assertTrue(repository.savedDevices.isEmpty())
        assertNull(identityStore.savedToken)
    }
}
