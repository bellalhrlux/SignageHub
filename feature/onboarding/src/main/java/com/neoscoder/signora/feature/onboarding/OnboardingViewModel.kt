package com.neoscoder.signora.feature.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neoscoder.signora.core.model.AppResult
import com.neoscoder.signora.feature.onboarding.domain.RegisterDeviceUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val registerDeviceUseCase: RegisterDeviceUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState: StateFlow<OnboardingUiState> = _uiState.asStateFlow()

    private val _registrationCompleted = MutableSharedFlow<Unit>()
    val registrationCompleted: SharedFlow<Unit> = _registrationCompleted.asSharedFlow()

    fun onPairingCodeChanged(value: String) {
        _uiState.update { it.copy(pairingCode = value, errorMessage = null) }
    }

    fun submit() {
        val pairingCode = _uiState.value.pairingCode.trim()
        if (pairingCode.isEmpty()) {
            _uiState.update { it.copy(errorMessage = "Enter a pairing code") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isSubmitting = true, errorMessage = null) }
            when (val result = registerDeviceUseCase(pairingCode)) {
                is AppResult.Success -> {
                    _uiState.update { it.copy(isSubmitting = false) }
                    _registrationCompleted.emit(Unit)
                }
                is AppResult.Error -> _uiState.update {
                    it.copy(isSubmitting = false, errorMessage = result.error.message)
                }
            }
        }
    }
}
