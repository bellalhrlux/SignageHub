# Signora — Android Digital Signage Player

Android application that turns a dedicated HDMI box into an unattended digital
signage player: plays videos/images from playlists, follows schedules, works
offline, and syncs content from a backend. There is no iOS version — this is a
managed Android appliance, not a conventional mobile app.

## Status

**Phase 7 of 9 complete: remote command abstraction**, plus post-Phase-7
kiosk work (requested separately, outside the numbered phases): a periodic
`HeartbeatWorker` exercises the `heartbeat` endpoint; remote commands
(`SYNC_NOW`, `RESTART_APP`, `REBOOT_DEVICE`, `CLEAR_CACHE`) are dispatched
through a transport-agnostic `DeviceCommandHandler`; Signora can be set as
the device's default Home app for boot auto-launch (**verified on real
Amlogic ZX5M hardware**); and real kiosk enforcement (Device Owner + Lock
Task Mode, with a debug-only "Exit Kiosk" escape and no exit at all in
release) is implemented and documented but not yet verified on a
Device-Owner-provisioned device — see `docs/DEVICE_PROVISIONING.md` for the
manual provisioning/recovery procedures. Long-press of the remote's
OK/Select button reaches a real Diagnostics screen (device ID, network,
storage, sync status, current playlist/content, last error, Device
Owner/Lock Task status). See `docs/ARCHITECTURE.md`.

## Requirements

- Android Studio (a recent version supporting AGP 9.2.1 / Kotlin 2.2.10)
- JDK 17 (bundled with recent Android Studio)
- Android SDK Platform 37

## Getting started

```bash
git clone <repo-url>
cd Signora
./gradlew :app:assembleDebug
```

Or open the project root in Android Studio and let it sync, then run the
`app` configuration on an emulator/device. The app declares both
`LAUNCHER` and `LEANBACK_LAUNCHER` intent filters, so it also shows up on an
Android TV emulator/device.

## Module map

```
app/                    application entry point, Hilt graph aggregation, navigation host

core/
  common/                DispatcherProvider (coroutine dispatcher abstraction)
  model/                 pure Kotlin domain: AppError, AppResult<T>, enums, domain models, repository interfaces
  network/               Retrofit/OkHttp foundation + DTOs, RemoteDataSource interfaces, Fake*RemoteDataSource (centralized fake backend)
  database/              Room: entities, DAOs, AppDatabase (v1)
  data/                  repository implementations (Room-backed), mappers, local data seeder (AppConfig bootstrap only)
  datastore/             Preferences DataStore foundation
  media/                 Media3/ExoPlayer instance provider
  device/                DeviceInfoProvider, KioskManager, BootManager/BootReceiver, DeviceAdminReceiver, DeviceHealthManager
  security/              Keystore-backed SecureStorage (AES/GCM) + DeviceIdentityStore (installation id, auth token)
  logging/               AppLogger abstraction

feature/
  onboarding/            real pairing/registration flow (RegisterDeviceUseCase, OnboardingViewModel)
  signage/               real player: schedule/playlist resolution + fullscreen Media3 playback
  diagnostics/           real admin screen (device health, sync status, current playlist/content)
  settings/              placeholder screen

sync/                    SyncEngine, ContentDownloader, SyncWorker/SyncScheduler, HeartbeatWorker/HeartbeatScheduler
```

See `docs/ARCHITECTURE.md` for the dependency graph and the reasoning behind
each module boundary, and `docs/DEVICE_PROVISIONING.md` for dev vs. production
(Device Owner) setup.

## Backend

The real backend does not exist yet. `docs/API_CONTRACT.md` defines the full
expected REST contract; every endpoint in it is currently served by
`Fake*RemoteDataSource` (`core:network`). When a real backend exists, only
`core/network/.../di/RemoteDataSourceModule.kt`'s bindings need to change —
UI, ViewModels, repositories, and the sync engine stay untouched.

## Verification

- `./gradlew :app:assembleDebug` — compiles every module and runs Hilt/KSP/Room codegen.
- `./gradlew build` — full build including default checks.
- Run on an emulator/device: launches straight into the Signage placeholder screen.
