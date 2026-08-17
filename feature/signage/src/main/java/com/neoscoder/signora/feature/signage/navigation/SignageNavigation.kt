package com.neoscoder.signora.feature.signage.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.neoscoder.signora.feature.signage.SignageScreen

const val SIGNAGE_ROUTE = "signage"

fun NavGraphBuilder.signageScreen() {
    composable(SIGNAGE_ROUTE) {
        SignageScreen()
    }
}
