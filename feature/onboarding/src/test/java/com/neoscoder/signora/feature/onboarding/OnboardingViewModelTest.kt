package com.neoscoder.signora.feature.onboarding

import com.neoscoder.signora.core.device.DeviceInfoProvider
import com.neoscoder.signora.core.model.AppResult
import com.neoscoder.signora.core.model.Device
import com.neoscoder.signora.core.model.repository.DeviceRepository
import com.neoscoder.signora.core.network.dto.CommandAckRequestDto
import com.neoscoder.signora.core.network.dto.DeviceRegisterRequestDto
import com.neoscoder.signora.core.network.dto.DeviceResponseDto
import com.neoscoder.signora.core.network.dto.HeartbeatRequestDto
import com.neoscoder.signora.core.network.dto.HeartbeatResponseDto
import com.neoscoder.signora.core.network.remote.DeviceRemoteDataSource
import com.neoscoder.signora.core.security.DeviceIdentityStore
import com.neoscoder.signora.feature.onboarding.domain.RegisterDeviceUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

private class NeverCalledDeviceRemoteDataSource : DeviceRemoteDataSource {
    var wasCalled = false
        private set

    override suspend fun register(request: DeviceRegisterRequestDto): AppResult<DeviceResponseDto> {
        wasCalled = true
        return AppResult.Success(DeviceResponseDto("d", null, null, "REGISTERED", null, null))
    }

    override suspend fun getMe(): AppResult<DeviceResponseDto> = throw NotImplementedError()
    override suspend fun heartbeat(request: HeartbeatRequestDto): AppResult<HeartbeatResponseDto> =
        AppResult.Success(HeartbeatResponseDto(0, emptyList()))
    override suspend fun acknowledgeCommand(request: CommandAckRequestDto): AppResult<Unit> = throw NotImplementedError()
}

private class NoOpDeviceRepository : DeviceRepository {
    override fun observeDevice(): Flow<Device?> = MutableStateFlow(null)
    override suspend fun saveDevice(device: Device) = Unit
}

private class NoOpDeviceIdentityStore : DeviceIdentityStore {
    override fun getOrCreateInstallationId(): String = "installation-123"
    override fun saveAuthToken(token: String) = Unit
    override fun getAuthToken(): String? = null
}

private class StubDeviceInfoProvider : DeviceInfoProvider {
    override val manufacturer = "TestCo"
    override val model = "test-model"
    override val androidVersion = "14"
    override val sdkInt = 34
}

class OnboardingViewModelTest {

    @Test
    fun `submitting a blank pairing code shows an error and never calls the backend`() = runTest {
        val remote = NeverCalledDeviceRemoteDataSource()
        val useCase = RegisterDeviceUseCase(remote, NoOpDeviceRepository(), NoOpDeviceIdentityStore(), StubDeviceInfoProvider())
        val viewModel = OnboardingViewModel(useCase)

        viewModel.submit()

        assertEquals("Enter a pairing code", viewModel.uiState.value.errorMessage)
        assertEquals(false, remote.wasCalled)
    }

    @Test
    fun `changing the pairing code clears any prior error`() {
        val remote = NeverCalledDeviceRemoteDataSource()
        val useCase = RegisterDeviceUseCase(remote, NoOpDeviceRepository(), NoOpDeviceIdentityStore(), StubDeviceInfoProvider())
        val viewModel = OnboardingViewModel(useCase)

        viewModel.submit() // sets the blank-code error
        viewModel.onPairingCodeChanged("A")

        assertNull(viewModel.uiState.value.errorMessage)
        assertEquals("A", viewModel.uiState.value.pairingCode)
    }
}
