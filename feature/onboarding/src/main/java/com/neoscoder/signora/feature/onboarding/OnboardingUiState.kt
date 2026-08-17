package com.neoscoder.signora.feature.onboarding

data class OnboardingUiState(
    val pairingCode: String = "",
    val isSubmitting: Boolean = false,
    val errorMessage: String? = null,
)
