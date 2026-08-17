package com.neoscoder.signora.feature.onboarding.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.neoscoder.signora.feature.onboarding.OnboardingScreen

const val ONBOARDING_ROUTE = "onboarding"

fun NavGraphBuilder.onboardingScreen(onRegistered: () -> Unit) {
    composable(ONBOARDING_ROUTE) {
        OnboardingScreen(onRegistered = onRegistered)
    }
}
