# Device Provisioning

How a fresh Android box gets set up to run Signora, for development vs. production. **Device Owner provisioning is a one-way, hard-to-reverse change** (it can only be removed by a factory reset, or `dpm remove-active-admin` before removal is blocked by policy) — it is a deliberate, manual step an operator runs, never something the app or this repo does automatically.

## Development (no Device Owner)

Just `./gradlew :app:installDebug` / run from Android Studio, same as any Android app. In this mode:

- `KioskManager.isDeviceOwner` is `false`.
- Reaching the signage screen calls `Activity.startLockTask()`, which the OS honors as ordinary **screen pinning** — the user sees the standard "App is pinned" confirmation and can unpin via the back+overview gesture/button combo the OS defines. This is the same code path production uses, just without the enforced/silent behavior.
- `BootReceiver` fires on `BOOT_COMPLETED` but does **not** attempt to launch the app directly (Android 10+ blocks background-activity-starts for everything except Device Owner apps — attempting it unconditionally would just crash). The app instead relies on the existing `LEANBACK_LAUNCHER` intent filter: set it as the device's default/leanback launcher, or launch it manually.

This is sufficient for all development and testing, including everything Phases 1–6 built.

## Production (Device Owner)

Device Owner mode is what makes kiosk lock task **silent** (no pinning confirmation, not user-dismissible) and lets `BootReceiver` launch the app directly after a reboot with no user interaction. It requires a **factory-reset device with no Google account ever added** (Device Owner provisioning is blocked once any account exists).

1. Factory reset the device (or use a device that's never been set up).
2. Sideload the Signora APK — do **not** sign in to any account during initial setup.
3. Enable Developer Options + USB debugging, connect via `adb`.
4. Provision:
   ```bash
   adb shell dpm set-device-owner com.neoscoder.signora/.core.device.SignoraDeviceAdminReceiver
   ```
   (The class is `core.device.SignoraDeviceAdminReceiver` — `core:device`'s own `AndroidManifest.xml` declares it and merges into the app's final manifest; no `app`-module manifest changes are needed.)
5. From this point on: `KioskManager.isDeviceOwner` is `true`, `startLockTask()` self-allowlists via `setLockTaskPackages` and becomes silent enforced kiosk, and `BootReceiver` launches the app directly on every boot.

An EMM/MDM console using the standard Android Management API QR-code or zero-touch enrollment flow achieves the same result at fleet scale — the app-side behavior (`SignoraDeviceAdminReceiver` + `KioskManager`) doesn't change either way.

## Known OEM / Android-version limitations

- **`BOOT_COMPLETED` delivery**: some OEM battery-optimization skins (common on budget/no-name Android TV boxes) delay or suppress this broadcast even when the permission is granted. There's no code-level fix — this is why the app is designed to work either way (leanback launcher as the fallback path).
- **Background-activity-start restriction**: Android 10 (API 29) introduced it; only Device Owner (and a short list of other privileged states, e.g. having recently launched an Activity) are exempt. This is exactly why `BootManager` gates the direct-launch attempt on `isDeviceOwner`.
- **Screen pinning without Device Owner**: cosmetically different across OEM skins (the confirmation dialog wording/behavior varies), but functionally consistent — `startLockTask()`/`stopLockTask()` behave the same from the app's perspective everywhere.
- **`dpm set-device-owner` refusal**: fails if any account exists on the device, or if the device was already provisioned once (persists until factory reset).
- **Screen pinning without Device Owner on Android TV/leanback images**: verified on the Android TV emulator (`sdk_google_atv64_arm64`) that `Activity.startLockTask()` returns normally (no exception) but `dumpsys activity activities`'s `LockTaskController` still reports `mLockTaskModeState=NONE` — the call is silently not honored. Screen pinning's confirmation UI is a phone/tablet SystemUI construct (drawn by the navigation bar); leanback has no equivalent surface to show it on, so there may be no way to get *enforced* kiosk behavior on TV hardware without Device Owner provisioning. This isn't a bug in `KioskManager` — it calls the documented API correctly and the behavior is entirely OS/OEM-controlled — but it means real kiosk lockdown on an Android TV box should be treated as a Device-Owner-only capability in practice, not "screen pinning as a fallback."
