package com.neoscoder.signora.feature.signage

data class SignageUiState(
    val hasPlayableContent: Boolean = false,
    val statusMessage: String? = "Loading...",
)
