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

            // Kiosk lock task engages on entering Signage, whichever path got
            // us there (onboarding completion, back navigation from
            // Diagnostics, ...). It is deliberately NOT released just because
            // the route changes away from Signage: Diagnostics is in-app
            // Compose navigation within this same Activity/task, so viewing
            // it never requires releasing Lock Task Mode. The only way Lock
            // Task Mode is ever released is the explicit, debug-build-only
            // exit action wired into diagnosticsScreen() below — anything
            // else here would be exactly the kind of hidden production
            // kiosk-exit backdoor Phase 2 exists to prevent.
            val currentBackStackEntry by navController.currentBackStackEntryAsState()
            LaunchedEffect(currentBackStackEntry) {
                if (currentBackStackEntry?.destination?.route == AppStartDestination.Signage.ROUTE) {
                    viewModel.kioskManager.startLockTask(activity)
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
                diagnosticsScreen(
                    showExitKioskAction = BuildConfig.DEBUG,
                    onExitKiosk = { viewModel.kioskManager.stopLockTask(activity) },
                )
                settingsScreen()
            }
        }
    }
}
