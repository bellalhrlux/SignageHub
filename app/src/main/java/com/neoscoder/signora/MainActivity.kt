package com.neoscoder.signora

import android.os.Bundle
import android.view.KeyEvent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.Surface
import com.neoscoder.signora.ui.theme.SignoraTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val appViewModel: AppViewModel by viewModels()

    @OptIn(ExperimentalTvMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        hideSystemBars()
        setContent {
            SignoraTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    shape = RectangleShape
                ) {
                    SignoraNavHost()
                }
            }
        }
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) hideSystemBars()
    }

    /**
     * The kiosk admin-access escape: kiosk (lock task) mode otherwise traps a
     * normal user in the signage screen with no way to reach Diagnostics.
     *
     * Deliberately *not* long-press Back: verified on-device that modern
     * Android now routes `KEYCODE_BACK` through the predictive-back callback
     * system before `onKeyLongPress` ever sees it, so a long-press-Back
     * handler here silently never fires — the key event just closes the task
     * instead. `KEYCODE_DPAD_CENTER` (a remote's OK/Select button) isn't
     * intercepted that way.
     *
     * `onKeyDown` must call `event.startTracking()` here: `onKeyLongPress` is
     * only ever dispatched by `KeyEvent.dispatch()` if `DispatcherState` was
     * told to track the key first. `ComponentActivity` only does this itself
     * for BACK/MENU, so without this override the long-press event arrives
     * with `FLAG_LONG_PRESS` set (confirmed via logcat) but `onKeyLongPress`
     * still silently never fires. This only reaches the Activity at all when
     * Compose doesn't already consume the key itself (i.e. no focused
     * clickable in view, as on the plain Signage screen), so it can't
     * interfere with normal OK/Select clicks on Onboarding/Diagnostics.
     */
    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (keyCode == KeyEvent.KEYCODE_DPAD_CENTER || keyCode == KeyEvent.KEYCODE_ENTER) {
            event.startTracking()
            return true
        }
        return super.onKeyDown(keyCode, event)
    }

    override fun onKeyLongPress(keyCode: Int, event: KeyEvent): Boolean {
        if (keyCode == KeyEvent.KEYCODE_DPAD_CENTER || keyCode == KeyEvent.KEYCODE_ENTER) {
            appViewModel.requestAdminAccess()
            return true
        }
        return super.onKeyLongPress(keyCode, event)
    }

    /** Kiosk-style fullscreen — no status/nav bar chrome on the signage surface. */
    private fun hideSystemBars() {
        WindowCompat.setDecorFitsSystemWindows(window, false)
        WindowInsetsControllerCompat(window, window.decorView).apply {
            hide(WindowInsetsCompat.Type.systemBars())
            systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }
    }
}
