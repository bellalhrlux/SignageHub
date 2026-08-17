package com.neoscoder.signora

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neoscoder.signora.core.device.KioskManager
import com.neoscoder.signora.core.model.repository.DeviceRepository
import com.neoscoder.signora.feature.onboarding.navigation.ONBOARDING_ROUTE
import com.neoscoder.signora.feature.signage.navigation.SIGNAGE_ROUTE
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * Decides which destination the app boots into: unregistered devices get the
 * pairing screen, registered ones go straight to signage. `SignoraNavHost`
 * doesn't build a `NavHost` at all until this resolves past [Loading], so
 * there's no signage-then-redirect flash.
 */
sealed interface AppStartDestination {
    data object Loading : AppStartDestination
    data object Onboarding : AppStartDestination {
        const val ROUTE = ONBOARDING_ROUTE
    }
    data object Signage : AppStartDestination {
        const val ROUTE = SIGNAGE_ROUTE
    }
}

@HiltViewModel
class AppViewModel @Inject constructor(
    deviceRepository: DeviceRepository,
    val kioskManager: KioskManager,
) : ViewModel() {
    val startDestination: StateFlow<AppStartDestination> = deviceRepository.observeDevice()
        .map { device -> if (device != null) AppStartDestination.Signage else AppStartDestination.Onboarding }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), AppStartDestination.Loading)

    private val _adminAccessRequested = MutableSharedFlow<Unit>(extraBufferCapacity = 1)

    /** The kiosk admin-access escape: MainActivity emits this on long-press OK/Select. */
    val adminAccessRequested: SharedFlow<Unit> = _adminAccessRequested.asSharedFlow()

    fun requestAdminAccess() {
        _adminAccessRequested.tryEmit(Unit)
    }
}
