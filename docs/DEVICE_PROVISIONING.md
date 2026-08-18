# Device Provisioning

How a fresh Android box gets set up to run Signora, for development vs.
production. **Device Owner provisioning is a one-way, hard-to-reverse
change** (removing it can require a factory reset, depending on OEM/Android
version — see Recovery below) — it is a deliberate, manual step an operator
runs, never something the app or this repo does automatically.

**Installing the APK never implies Device Owner.** `KioskManager.isDeviceOwner`
is a runtime query (`DevicePolicyManager.isDeviceOwnerApp`) — it is `false`
on every device until the explicit `dpm set-device-owner` step below is run
on that specific device. There is no build flag, code path, or install step
that changes this.

## Two independent mechanisms

- **HOME role** — controls what launches after boot. No enforcement: a user
  can always pick a different Home app, Back/Recents/Settings all work
  normally. Requires no Device Owner.
- **Device Owner + Lock Task Mode** — real kiosk enforcement (blocks Home,
  Recents, Notifications, Overview; can restrict Settings/factory
  reset/Safe Mode). Requires the explicit provisioning step below.

They compose: a production box needs both — HOME role so Signora is what
boots, Device Owner + Lock Task so the user can't leave it once it's there.

## Development (no Device Owner)

Just `./gradlew :app:installDebug` / run from Android Studio, same as any
Android app. In this mode:

- `KioskManager.isDeviceOwner` is `false`.
- Reaching the signage screen calls `startLockTask()`, which now does
  **nothing at all** — logged (`"not device-owner-provisioned; not
  attempted (Normal/Launcher)"`), not attempted. (Earlier this project's
  Phase 6 had it fall back to plain OS screen pinning; that never
  functionally engaged on TV hardware anyway — see Known Limitations below
  — so the current behavior is simpler and loses nothing real.)
- `BootReceiver` fires on `BOOT_COMPLETED` but does **not** attempt to
  launch the app directly (Android 10+ blocks background-activity-starts
  for everything except Device Owner apps — attempting it unconditionally
  would just crash).
- Boot auto-launch instead comes from the **HOME role** (see below), which
  needs no Device Owner at all.

This is sufficient for all development and testing, including everything
Phases 1–7 built, and for exercising the "Exit Kiosk (Dev)" UI path (which
is harmless here since nothing is ever actually locked).

## Setting up boot auto-launch (HOME role) — no Device Owner needed

1. Install the app (`./gradlew :app:installDebug`).
2. Set it as the default Home app:
   - Via Settings on the device: Settings → Apps → Default apps → Home app
     (wording/location varies by OEM skin) → select Signora.
   - Or via adb (same privilege class as any `cmd role` call, not
     destructive, fully reversible):
     ```bash
     adb shell cmd role add-role-holder android.app.role.HOME com.neoscoder.signora
     ```
3. Reboot **gracefully** (`adb reboot`, or the device's own Settings →
   Restart). **Do not test this with an abrupt power cut** (unplug/replug)
   — some OEM firmware "resumes the last foreground app" on unclean
   shutdown instead of doing a clean boot-to-Home sequence, which looks like
   a failure but isn't; it's a different, unrelated recovery path some boxes
   implement.
4. Verify:
   ```bash
   adb shell cmd role get-role-holders android.app.role.HOME   # → com.neoscoder.signora
   adb shell dumpsys activity activities | grep topResumedActivity  # → com.neoscoder.signora/.MainActivity
   ```

To switch back to the original launcher at any time (dev/testing — this
must remain possible per the project's safety requirements):
```bash
adb shell cmd role add-role-holder android.app.role.HOME <original-launcher-package>
```
Find `<original-launcher-package>` beforehand with
`adb shell cmd role get-role-holders android.app.role.HOME` while it's still
the current Home app. This never uninstalls, disables, or deletes anything —
only changes which app answers the Home role.

## Development Kiosk Mode (Device Owner + debug build)

Once a test device is Device Owner-provisioned (see below), a **debug**
build additionally exposes a real, working exit: on the Diagnostics screen
(reached via long-press OK/Select from Signage), an "Exit Kiosk (Dev)"
button calls `KioskManager.stopLockTask()`. This is the only code path
anywhere in the app that releases Lock Task Mode, and it only renders when
`BuildConfig.DEBUG` is true — never in a release build, and never gated by
Device Owner status (Device Owner is a device-provisioning fact, not
something a build type should ever imply or control).

## Production Kiosk Mode (Device Owner + release build)

Same Device Owner + Lock Task engagement as above, but a **release** build
has no in-app exit at all — the "Exit Kiosk" affordance simply doesn't
render. The only ways out of a production-provisioned device are the
operator-controlled recovery steps below (adb/DPC access), never anything
inside Signora's own UI.

Requires a **factory-reset device with no Google account ever added**
(Device Owner provisioning is blocked once any account exists).

1. Factory reset the device (or use a device that's never been set up).
2. Sideload the Signora **release** APK — do **not** sign in to any account
   during initial setup.
3. Enable Developer Options + USB debugging, connect via `adb`.
4. Provision Device Owner:
   ```bash
   adb shell dpm set-device-owner com.neoscoder.signora/.core.device.SignoraDeviceAdminReceiver
   ```
   (The class is `core.device.SignoraDeviceAdminReceiver` — `core:device`'s
   own `AndroidManifest.xml` declares it and merges into the app's final
   manifest; no `app`-module manifest changes are needed. This infrastructure
   already existed from Phase 6 — nothing new was added for it.)
   Expected output: `Success: Device owner set to package com.neoscoder.signora`.
5. Verify Device Owner:
   ```bash
   adb shell dpm list-owners
   ```
   Expected: shows `com.neoscoder.signora` as the device owner.
6. Set the HOME role (same command as the development section above):
   ```bash
   adb shell cmd role add-role-holder android.app.role.HOME com.neoscoder.signora
   ```
7. Reboot gracefully and verify:
   - `adb shell dumpsys activity activities | grep topResumedActivity` →
     Signora launched automatically.
   - Reach Signage, then try Home/Recents/Back — none should leave the app.
   - Verify Lock Task is actually active:
     ```bash
     adb shell dumpsys activity activities | grep mLockTaskModeState
     ```
     Expected: `mLockTaskModeState=LOCKED` (not `NONE`).
8. Ship the device.

From this point on: `KioskManager.isDeviceOwner` is `true`,
`startLockTask()` self-allowlists via `setLockTaskPackages`, sets
`LOCK_TASK_FEATURE_SYSTEM_INFO`, adds `DISALLOW_SAFE_BOOT` and
`DISALLOW_FACTORY_RESET`, and becomes real enforced kiosk — see
`docs/ARCHITECTURE.md`'s Kiosk section for exactly what each restriction
does and why.

An EMM/MDM console using the standard Android Management API QR-code or
zero-touch enrollment flow achieves the same Device Owner result at fleet
scale — the app-side behavior (`SignoraDeviceAdminReceiver` + `KioskManager`)
doesn't change either way.

## Recovery / deprovisioning (operator-only — production users cannot reach this)

For an authorized operator or developer to return a provisioned test device
to normal Android behavior. Requires `adb` access (USB debugging), which a
production end user does not have.

1. **Exit Lock Task Mode** (if currently locked):
   ```bash
   adb shell am task lock stop
   ```
   This is a shell-level command, same privilege class as `cmd role`/
   `cmd package` — it does not require a debug build; it works against a
   release-provisioned device too, since the authorization is "has adb
   access to this device," not "this is a debug build."
2. **Remove Signora as Device Owner**:
   ```bash
   adb shell dpm remove-active-admin com.neoscoder.signora/.core.device.SignoraDeviceAdminReceiver
   ```
   This also clears the `DISALLOW_SAFE_BOOT`/`DISALLOW_FACTORY_RESET`
   restrictions and the Lock Task package allowlist automatically — no
   separate cleanup needed. **Some OEM skins/Android versions refuse this
   while the device is actively locked or restrict admin removal further —
   if it fails, factory reset is the fallback** (this is an OS/OEM policy
   decision, not something `KioskManager` controls).
3. **Restore the original launcher**:
   ```bash
   adb shell cmd role add-role-holder android.app.role.HOME <original-launcher-package>
   ```
4. **Verify fully deprovisioned**:
   ```bash
   adb shell dpm list-owners          # should no longer list com.neoscoder.signora
   adb shell cmd role get-role-holders android.app.role.HOME   # should show the original launcher
   ```

If a particular Android version/OEM blocks step 2 outright, factory reset
is the only remaining path to remove Device Owner — this is a platform
restriction some manufacturers apply, not a Signora limitation, and is
called out here rather than silently assumed away.

## Known OEM / Android-version limitations

- **`BOOT_COMPLETED` delivery**: some OEM battery-optimization skins (common
  on budget/no-name Android TV boxes) delay or suppress this broadcast even
  when the permission is granted. There's no code-level fix — this is why
  boot auto-launch relies on the HOME role (OS-level, not broadcast-based)
  rather than solely on `BootReceiver`.
- **Background-activity-start restriction**: Android 10 (API 29) introduced
  it; only Device Owner (and a short list of other privileged states) are
  exempt. This is exactly why `BootManager` gates its direct-launch attempt
  on `isDeviceOwner`.
- **Abrupt power loss ≠ graceful reboot**: verified on the Amlogic ZX5M —
  an unplug/replug power cycle can trigger OEM "resume last foreground app"
  recovery behavior instead of normal Home-role boot resolution. Always
  test boot behavior with a graceful `adb reboot` or the device's own
  Settings → Restart.
- **Google TV-certified builds lock the Home role**: verified on the
  `sdk_google_atv64_arm64` emulator — even after `RoleManager` reports
  Signora as the HOME role holder, the system TV Launcher stays in the
  foreground after reboot. This is a platform restriction on
  Google-TV-certified images specifically; generic/AOSP Android TV boxes
  (confirmed on the ZX5M, which ships `com.android.launcher3`) do not have
  this restriction.
- **`dpm set-device-owner` refusal**: fails if any account exists on the
  device, or if the device was already provisioned once (persists until
  factory reset).
- **Screen pinning without Device Owner on Android TV/leanback images**:
  historical note from Phase 6 (no longer relevant behavior, since
  `KioskManager` no longer attempts Lock Task at all without Device Owner) —
  verified at the time that `Activity.startLockTask()` returned normally on
  the Android TV emulator but never actually reported a locked state,
  because leanback has no SystemUI surface to show the phone-style pinning
  confirmation on. This is why Phase 2 changed the design to require Device
  Owner for any Lock Task attempt at all, rather than treating non-owner
  screen pinning as a usable fallback.
