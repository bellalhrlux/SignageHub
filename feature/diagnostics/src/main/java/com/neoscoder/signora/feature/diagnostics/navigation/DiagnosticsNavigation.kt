package com.neoscoder.signora.feature.diagnostics.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.neoscoder.signora.feature.diagnostics.DiagnosticsScreen

const val DIAGNOSTICS_ROUTE = "diagnostics"

fun NavGraphBuilder.diagnosticsScreen(
    showExitKioskAction: Boolean = false,
    onExitKiosk: () -> Unit = {},
) {
    composable(DIAGNOSTICS_ROUTE) {
        DiagnosticsScreen(showExitKioskAction = showExitKioskAction, onExitKiosk = onExitKiosk)
    }
}
