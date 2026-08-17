package com.neoscoder.signora

import androidx.activity.compose.LocalActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.neoscoder.signora.feature.diagnostics.navigation.DIAGNOSTICS_ROUTE
import com.neoscoder.signora.feature.diagnostics.navigation.diagnosticsScreen
import com.neoscoder.signora.feature.onboarding.navigation.onboardingScreen
import com.neoscoder.signora.feature.settings.navigation.settingsScreen
import com.neoscoder.signora.feature.signage.navigation.signageScreen

/**
 * Aggregates every feature module's navigation graph. Nothing is composed
 * until [AppViewModel] resolves past [AppStartDestination.Loading] — that's
 * what avoids a signage-then-redirect flash on an unregistered device.
 */
@Composable
fun SignoraNavHost(viewModel: AppViewModel = hiltViewModel()) {
    val startDestination by viewModel.startDestination.collectAsStateWithLifecycle()

    when (val destination = startDestination) {
        AppStartDestination.Loading -> Unit
        else -> {
            val navController = rememberNavController()
            val startRoute = when (destination) {
                AppStartDestination.Onboarding -> AppStartDestination.Onboarding.ROUTE
                AppStartDestination.Signage -> AppStartDestination.Signage.ROUTE
                AppStartDestination.Loading -> error("unreachable")
            }
            val activity = LocalActivity.current ?: error("SignoraNavHost must be hosted by an Activity")

            // Kiosk lock task tracks the current route, not just the boot-time
            // destination — it engages entering Signage and releases leaving it,
            // regardless of which path (onboarding completion, admin escape,
            // back navigation) got us there.
            val currentBackStackEntry by navController.currentBackStackEntryAsState()
            LaunchedEffect(currentBackStackEntry) {
                when (currentBackStackEntry?.destination?.route) {
                    AppStartDestination.Signage.ROUTE -> viewModel.kioskManager.startLockTask(activity)
                    null -> Unit
                    else -> viewModel.kioskManager.stopLockTask(activity)
                }
            }

            LaunchedEffect(navController) {
                viewModel.adminAccessRequested.collect {
                    navController.navigate(DIAGNOSTICS_ROUTE)
                }
            }

            NavHost(navController = navController, startDestination = startRoute) {
                signageScreen()
                onboardingScreen(
                    onRegistered = {
                        navController.navigate(AppStartDestination.Signage.ROUTE) {
                            popUpTo(AppStartDestination.Onboarding.ROUTE) { inclusive = true }
                        }
                    },
                )
                diagnosticsScreen()
                settingsScreen()
            }
        }
    }
}
