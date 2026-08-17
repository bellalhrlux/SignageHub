package com.neoscoder.signora.feature.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface as Material3Surface
import androidx.compose.material3.Text as Material3Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.Surface
import androidx.tv.material3.Text

/**
 * First-boot pairing screen. The one screen in the app a normal user is
 * expected to interact with — everything else runs unattended.
 */
@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun OnboardingScreen(
    onRegistered: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: OnboardingViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) {
        viewModel.registrationCompleted.collect { onRegistered() }
    }

    Surface(modifier = modifier.fillMaxSize()) {
        // androidx.compose.material3 components (used here for the one real
        // text-input field in the app — androidx.tv.material3 alpha07 has
        // none) don't inherit SignoraTheme's tv-material3 MaterialTheme, so
        // without this they'd fall back to compose-material3's default
        // *light* scheme and render near-invisible on this dark background.
        // The nested compose-material3 Surface (transparent, over the
        // tv-material3 one above) is what actually propagates the correct
        // LocalContentColor to plain Text — Button/OutlinedTextField set
        // their own content colors regardless, but bare Text doesn't.
        MaterialTheme(colorScheme = darkColorScheme()) {
            Material3Surface(color = Color.Transparent, contentColor = MaterialTheme.colorScheme.onBackground) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Text(text = "Pair this device")
                    Spacer(modifier = Modifier.height(8.dp))
                    Material3Text(
                        text = "Enter the pairing code shown in your Signora dashboard.",
                        style = MaterialTheme.typography.bodyMedium,
                    )
                    Spacer(modifier = Modifier.height(24.dp))

                    OutlinedTextField(
                        value = uiState.pairingCode,
                        onValueChange = viewModel::onPairingCodeChanged,
                        label = { Material3Text("Pairing code") },
                        singleLine = true,
                        isError = uiState.errorMessage != null,
                        enabled = !uiState.isSubmitting,
                        modifier = Modifier.width(280.dp),
                    )

                    if (uiState.errorMessage != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Material3Text(
                            text = uiState.errorMessage.orEmpty(),
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall,
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    if (uiState.isSubmitting) {
                        CircularProgressIndicator()
                    } else {
                        Button(onClick = viewModel::submit, modifier = Modifier.fillMaxWidth(0.6f)) {
                            Material3Text("Pair device")
                        }
                    }
                }
            }
        }
    }
}
