# Architecture

## Layering

Clean Architecture + unidirectional data flow, offline-first:

```
Compose
   ↓
ViewModel
   ↓
Use Case
   ↓
Repository / Manager
   ↓
Data / Platform layer (Room, Retrofit, DataStore, Media3, Keystore, ...)
```

The UI layer never touches Retrofit, Room, the filesystem, DataStore, device
APIs, WorkManager, or Device Owner APIs directly — everything goes through a
ViewModel → use case → repository chain. Phase 2 added the repository layer;
Phase 3 added the first ViewModel (`SignageViewModel`) and use-case-style
resolvers (`ActivePlaylistResolver`, `PlayableItemsResolver`); Phase 5 adds
`OnboardingViewModel`/`RegisterDeviceUseCase` for the pairing flow and a thin
`AppViewModel` in `app` for boot-time navigation routing (see below).

## Module dependency graph

```
                         app
        ┌───────┬────────┼────────┬─────────┬───────────┐
   feature:*   sync ─┐ core:network core:data core:datastore ...
        │        │   └──────┤            │
        │        │        ┌─┴─────────────┴───────┐
        │        │   core:database              core:model
        │        │        │                (pure Kotlin, zero deps)
        └────────┴────────┴──────────┬──────────────┘
                                core:common

core:media, core:device, core:security, core:logging → core:common (same shape, omitted above for brevity)
```

- **`core:model`** is a pure Kotlin/JVM module — no Android or Retrofit
  dependency at all. It owns `AppError`, `AppResult<T>`, the domain enums, the
  aggregate domain models (`Device`, `Content`, `MediaFile`, `Playlist`,
  `PlaylistItem`, `Schedule`, `AppConfig`, `DeviceHealth`), and the repository
  *interfaces* (`DeviceRepository`, `ContentRepository`, `PlaylistRepository`,
  `ScheduleRepository`, `AppConfigRepository`, and — new in Phase 4 —
  `SyncRepository`) — the domain boundary, per Clean Architecture.
  `DeviceHealth` has no repository/entity: it's live telemetry owned by
  `DeviceHealthManager` (Phase 6), not persisted state. `ContentRepository`,
  `PlaylistRepository`, and `ScheduleRepository` each gained a `pruneExcept(...)`
  method in Phase 4, for the sync engine's "remove obsolete content" step.
- **`core:database`** owns Room: entities, DAOs, `Converters` (enum ⇄
  `String`), and `AppDatabase` (v1, 8 entities, `exportSchema = true`, no
  destructive-migration fallback). It depends on `core:model` only for the
  shared enums used as entity column types — it has no knowledge of
  repositories or domain aggregate models.
- **`core:data`** (added in Phase 2) is where Room and domain actually meet:
  entity ⇄ domain mappers, the repository *implementations* (Room as sole
  source of truth — the sync engine is what keeps Room in sync with the
  remote side, repositories themselves still only ever talk to Room), the
  `RepositoryModule` Hilt bindings, and `LocalDataSeeder` (trimmed in Phase 4
  to just `Device`/`AppConfig` bootstrap — see below). This keeps
  `core:database` a persistence-only leaf and `core:model` platform-agnostic.
- **`core:common`** has zero project dependencies — just `DispatcherProvider`
  for testable coroutine dispatching.
- Every other `core/*` module depends only on `core:common` (`core:network`,
  `core:database`, and — new in Phase 6 — `core:device` also depend on
  `core:model`, for `AppError`/enum column types/`DeviceHealth` respectively).
  No `core/*` module depends on another `core/*` module except `core:data`,
  which is explicitly the coordination point between `core:database` and
  `core:model` — everything else stays a leaf to avoid dependency cycles.
- **`sync/`** (built out in Phase 4) depends on `core:common`, `core:model`,
  and `core:network` — it orchestrates via repository *interfaces* and
  `RemoteDataSource` interfaces, never touching Room or Retrofit directly
  itself (`ContentDownloader` does touch the filesystem and the shared
  `OkHttpClient`, since "download media bytes to disk" is squarely its job).
  Phase 6 adds `core:device` (`DeviceHealthManager`, for `HeartbeatWorker`)
  and `core:media` (the live current-content id, same as `feature:signage`).
- **`feature/*`** modules depend on `core:common`/`core:model`, plus exactly
  what each one genuinely needs — an established pattern, not a growing
  exception list: `feature:signage` adds `core:media` (Phase 3);
  `feature:onboarding` adds `core:network` (Phase 5 — registration is the one
  place a feature must call a `RemoteDataSource` directly, since there's no
  repository-mediated way to "call an endpoint"), `core:security`
  (`DeviceIdentityStore`), and `core:device` (`DeviceInfoProvider`, reused
  instead of reading `Build.MODEL` directly); `feature:diagnostics` adds
  `core:device` (`DeviceHealthManager`) and `core:media` (current content) in
  Phase 6. No feature depends on `core:data`/`core:database` directly —
  repository *interfaces* from `core:model` are always the boundary; Hilt
  resolves them to `core:data`'s implementations at the `app`-assembled graph
  level. No feature module depends on another feature module.
- **`app`** depends directly on every `core/*`, `feature/*`, and `sync`
  module. This is intentional, not a layering violation: Hilt requires every
  `@Module` to be on the classpath of the component that installs it. Since
  `SingletonComponent` is hosted by `SignoraApplication` (in `app`), and most
  `core/*` Hilt modules aren't yet pulled in transitively through a feature
  module, `app` must depend on them directly to assemble the graph. `app`
  itself contains no business logic — only DI aggregation, the Compose
  `NavHost`, the `Application`/`Activity` entry points, `Configuration.Provider`
  (Hilt `WorkerFactory` for WorkManager), and kicking off
  `LocalDataSeeder.ensureDefaults()` + `SyncScheduler.enqueue()` +
  `HeartbeatScheduler.enqueue()` from `SignoraApplication.onCreate()`. `app`'s
  one narrow exception to "no business logic" (since Phase 5): `AppViewModel`,
  which decides Onboarding vs. Signage at boot and — since Phase 6 — also
  drives kiosk lock task off the current route and the admin-access escape.

## Fake → real backend migration

`core:network` owns the Retrofit/OkHttp/kotlinx-serialization plumbing
(dormant — the fakes don't use it) plus, as of Phase 4, the actual contract:
DTOs (`dto/`), `RemoteDataSource` interfaces (`remote/`), and
`Fake*RemoteDataSource` implementations (`fake/`) bound in
`di/RemoteDataSourceModule.kt`. When a real backend exists, the swap is
exactly what this module was designed for: implement `RealXRemoteDataSource`
per interface using the existing Retrofit/OkHttp setup, change five lines in
`RemoteDataSourceModule`, done — no changes to `core:model`, `core:data`,
`sync/`, ViewModels, or Compose. `ContentDownloader` (`sync/`) already fetches
real bytes over `https://` via the shared `OkHttpClient` for the two video
items (which fail today only because `cdn.signora.example.com` doesn't
resolve — the download *mechanism* is real, not simulated).

## Security

`core:security` implements Keystore-backed encryption directly
(`KeystoreSecureStorage`: AES/256-GCM key generated in `AndroidKeyStore`,
ciphertext stored in a private `SharedPreferences` file) rather than using
`androidx.security:security-crypto`, which Google has deprecated in favor of
using the platform Keystore APIs directly.

## Local seed data vs. the sync engine (Phase 4) and onboarding (Phase 5)

`LocalDataSeeder` (`core:data`) now seeds only a default `AppConfig` row —
nothing else. Content/media/playlists/schedules have come from `SyncEngine`
pulling `Fake*RemoteDataSource` since Phase 4; as of Phase 5, `Device` is no
longer seeded either. An unregistered device (no local `Device` row) is now
the honest starting state — `feature:onboarding`'s `RegisterDeviceUseCase` is
what creates a real one.

## Offline sync (Phase 4)

**`core:network`'s fake backend** is centralized in one `@Singleton`,
`FakeBackendData`: the canonical Welcome.mp4/Promo.jpg/Offer.mp4/Menu.jpg set
(the spec's own playlist example), real `delay()` latency, a deterministic
(so it's testable, not flaky) occasional auth/network error on device
endpoints, and a content-version bump every 3rd manifest poll — proving the
version-diffing logic actually does something rather than mocking a static
payload. Five `Fake*RemoteDataSource` classes (`Device`/`Content`/`Playlist`/
`Schedule`/`Sync`) read from it and are bound behind their interfaces in
`RemoteDataSourceModule` — see the migration section above for the swap path.
`media-promo`/`media-menu` point at `asset:///sample_media/*.png` (our
stand-in CDN, same bundled assets from Phase 3); `media-welcome`/`media-offer`
point at the real (nonexistent) `https://cdn.signora.example.com/*.mp4` host,
so their downloads fail for a genuine reason, not a contrived one.

**`sync/SyncEngine`** orchestrates one pass: record a `SyncJob` start →
fetch the manifest (`computeSyncDiff`, `sync/domain/SyncDiff.kt`, pure and
unit-tested, compares local content versions against the remote list) →
fetch full content/media/playlists/schedules → upsert via the existing
repositories (merging remote metadata with locally-known download state —
`MediaFileDto.toDomainMerged`, so an unchanged, already-`READY` file is never
reset to `PENDING` just because a sync ran) → `pruneExcept(...)` anything no
longer remote → download anything `PENDING`/`FAILED`/`RETRY` → record the job
result. Playback is untouched by any of this — `SignageViewModel` only ever
observes repository `Flow`s, exactly as designed since Phase 2/3. `runSync()`
is wrapped in a `Mutex` — the launch-time one-time request and the periodic
request's own first run land at nearly the same instant, and this whole
sequence isn't safe to interleave with itself.

Every upsert-style DAO method (`core:database`) uses Room's `@Upsert`, not
`@Insert(onConflict = REPLACE)`. This matters more than it looks: `REPLACE`
makes SQLite physically delete-then-reinsert the conflicting row, which fires
`ON DELETE CASCADE` on that row's FK children even though the row "looks"
unchanged — re-upserting a `MediaFile` (a `Content` row's FK parent) during
the download loop was silently wiping out `Content`/`PlaylistItem` rows every
sync pass until this was caught and fixed. `@Upsert` does a real `UPDATE` for
existing rows instead. Regression-tested in
`core:database`'s `UpsertPreservesForeignKeyChildrenTest`.

**`sync/ContentDownloader`** is the spec's download lifecycle verbatim:
fetches to a `.tmp` file (`ContentSource`: `asset://` via `AssetManager`,
`http(s)://` via the real Hilt-provided `OkHttpClient`), verifies SHA-256 if
the backend provided one, and only *then* atomically replaces the previous
file — a checksum mismatch or a network failure never touches a file that
was already valid. `SyncEngine` wraps each attempt with one bounded retry
before settling on `RETRY` (eligible next cycle) rather than looping forever.

**WorkManager**: `SyncWorker` (`@HiltWorker`) calls `SyncEngine.runSync()`;
`SyncScheduler` enqueues it once immediately on app start (so a sync is
observable right away) plus a 15-minute periodic request (WorkManager's
system-enforced floor) to keep it self-sustaining. `SignoraApplication`
implements `Configuration.Provider` to supply the Hilt-aware `WorkerFactory`;
the manifest removes the default `WorkManagerInitializer` accordingly.

## Signage player (Phase 3)

`core:media` owns the Media3 mechanics and stays domain-agnostic — it knows
nothing about `Content`/`MediaFile`/`Playlist`. `SignagePlayerManager` wraps
the Hilt-singleton `ExoPlayer` (`MediaModule`, `core:media`): building a
Media3 playlist from its own `SignageMediaItem` value type, setting repeat
mode, and — via a `Player.Listener` — auto-advancing past any item that fails
to play, giving up with a `NoPlayableContent` error only once every item in
the current cycle has failed (so a single bad file never gets retried
forever, but one failure also never stops the whole playlist).

`feature:signage` is where domain meets player: `ActivePlaylistResolver`
(pure — schedule time-window + day-of-week-mask matching, first match wins)
picks the active `Playlist` from `TimeProvider.now()`; `PlayableItemsResolver`
(pure) filters it down to items whose `MediaFile` is actually `READY` with a
`localPath`. `SignageViewModel` recombines these on every repository change
*and* a 30s ticker (to catch pure time-based schedule transitions with no
data change), and only pushes to `SignagePlayerManager.setPlaylist(...)` when
the resolved list actually changed — otherwise every tick would restart
playback. `SignageScreen` is a single fullscreen `AndroidView`-wrapped
`PlayerView`, chromeless (`useController = false`); ExoPlayer renders still
images through the same surface as video (native Media3 1.11 behavior, no
custom `RenderersFactory` needed), so there's no separate image/video
Compose branch.

`MainActivity` now locks landscape orientation and hides system bars
(kiosk-style immersive fullscreen) — deferred from Phase 1 since there was
only placeholder text to show fullscreen back then.

## Onboarding (Phase 5)

`core:security`'s `SecureStorage` (built in Phase 1, unused until now) backs
a new `DeviceIdentityStore`: `getOrCreateInstallationId()` generates a UUID
once and persists it — never a hardware identifier, per spec — and
`saveAuthToken`/`getAuthToken` hold the backend-issued credential. Neither
lives in Room, which isn't a secure store. `core:network`'s `AuthInterceptor`
(a structural no-op since Phase 1) now reads the stored token and attaches
`Authorization: Bearer <token>` to real Retrofit calls — still unexercised by
the Fakes (they don't use OkHttp), but the real backend swap path is now
actually complete, not just structurally present.

`feature:onboarding`'s `RegisterDeviceUseCase` is the one place a feature
talks to a `RemoteDataSource` directly: it calls
`DeviceRemoteDataSource.register(...)` and, only on success, persists the
returned `Device` (via the existing `DeviceRepository`) and the token (via
`DeviceIdentityStore`) — a failure (including the fake backend's genuine,
deterministic simulated auth/network errors) persists nothing and surfaces
the `AppError` to `OnboardingViewModel`/`OnboardingScreen`.

`app`'s new `AppViewModel` derives `Onboarding`/`Signage`/`Loading` from
`DeviceRepository.observeDevice()`; `SignoraNavHost` doesn't build a `NavHost`
at all until it resolves past `Loading`, so an unregistered device never
flashes signage before redirecting. Post-registration navigation is a direct
`navController.navigate(...)` call from a callback wired in `SignoraNavHost`
(NavHost's `startDestination` isn't meant to change after first composition,
so the gating decision and the post-registration transition are deliberately
two different mechanisms, not one reactive one).

## Device management (Phase 6)

**Kiosk**: superseded by the ad hoc Kiosk Phase 1/2 work below — see
"Kiosk & boot: HOME role, Device Owner, Lock Task" after Phase 7. The
short version: `KioskManager.startLockTask()` now only ever does anything
when the app is Device Owner-provisioned; a non-provisioned device is plain
"Normal/Launcher" (Phase 1's HOME role only), matching the on-device finding
below that non-owner screen pinning never functionally engaged on TV hardware
anyway. `AppNavigation`'s `SignoraNavHost` tracks the current back-stack
route to engage lock task on entering Signage — see the Kiosk section for why
it deliberately does **not** auto-release it on leaving Signage.

**Admin escape**: kiosk mode traps a normal user in signage by design, so
`MainActivity.onKeyLongPress` calls `AppViewModel.requestAdminAccess()` on
long-press of `KEYCODE_DPAD_CENTER`/`KEYCODE_ENTER` (a remote's OK/Select
button), which `SignoraNavHost` observes to navigate to the real Diagnostics
screen. **Not** long-press Back: verified on-device that a long-press-Back
handler here never actually fires — modern Android routes `KEYCODE_BACK`
through the predictive-back callback system before `onKeyLongPress` sees it
at all, so the key event just closed the whole task instead of reaching the
handler. OK/Select isn't intercepted that way. Ordinary Back from Diagnostics
returns to Signage via the existing back stack, re-engaging lock task.

**Boot**: `BootReceiver`/`BootManager` (`core:device`, manifest-merged via
`core:device`'s own `AndroidManifest.xml` — no `app`-manifest changes needed)
only attempt a direct launch when `KioskManager.isDeviceOwner` is true;
otherwise Android 10+'s background-activity-start restriction would make the
attempt a guaranteed crash, so a non-provisioned install just relies on the
existing `LEANBACK_LAUNCHER` intent filter instead. `SignoraDeviceAdminReceiver`
+ `res/xml/device_admin.xml` exist purely as the component `dpm
set-device-owner` needs to designate — no admin-callback logic of its own.

**Device health**: `DeviceHealthManager.snapshot()` is a thin platform reader
(`StatFs`, `ConnectivityManager`, `SystemClock`, `PackageManager`, plus the
existing `DeviceInfoProvider`) — deliberately not a repository-aware use
case, so `core:device` doesn't need `core:model` repositories, only the
`DeviceHealth` type. It returns `DeviceHealth` with the domain-sourced fields
(`deviceId`, `currentContentId`, `lastSuccessfulSyncAt`, `lastError`) blank;
callers (`feature:diagnostics`'s `DiagnosticsViewModel`, `sync/`'s
`HeartbeatWorker`) fill those in from whatever repositories/state they
already have. `HeartbeatWorker` (mirrors `SyncWorker`'s shape, periodic-only —
no launch-time one-time request, since there's no "observable right away"
need) is what finally calls the `DeviceRemoteDataSource.heartbeat(...)`
abstraction that's existed since Phase 4/5 — "a repository abstraction for
sending heartbeat information" per spec, now actually used.

**Diagnostics**: `feature:diagnostics`'s `findPlaylistNameForContent` derives
"current playlist" from what's *actually playing* — a scan for which
playlist's items contain the live current-item id from
`SignagePlayerManager.state` — rather than duplicating `feature:signage`'s
schedule-matching `ActivePlaylistResolver`. Matched by `PlaylistItem.id`, not
`contentId`: `PlayableItemsResolver` sets `SignageMediaItem.id = item.id` (the
playlist item's own id), so that's what the player's current-item id actually
is; matching against `contentId` there was a real bug (found on-device — the
field showed nothing) fixed during Phase 6.

## Remote commands (Phase 7)

`DeviceCommandHandler` (`core:model`) is the transport-agnostic abstraction
the spec asks for: `suspend fun handle(command: PendingCommand): AppResult<Unit>`.
Nothing about it assumes *how* a command arrived — today's transport is
heartbeat-response polling (`HeartbeatResponseDto.pendingCommands`, wired
since Phase 6 but always empty until now); a push/MQTT/WebSocket listener
later would just call the same `handle()` with the same `PendingCommand`,
untouched by this interface or its implementation.

`sync`'s `DefaultDeviceCommandHandler` is the concrete implementation — it
lives there because `sync` already aggregates the pieces each command needs:
- `SYNC_NOW` → `SyncScheduler.enqueueNow()` (new: `ExistingWorkPolicy.REPLACE`
  on the existing one-time work, forcing a fresh run regardless of anything
  already queued — unlike `enqueue()`'s passive `KEEP` for the boot-time case).
- `RESTART_APP` → new `core:device` `AppRestartManager`: schedules the
  launcher intent via `AlarmManager` a moment out, then
  `Process.killProcess`. No Device Owner needed.
- `REBOOT_DEVICE` → `KioskManager.rebootDevice()` (`DevicePolicyManager.reboot()`,
  gated on `isDeviceOwner` exactly like `startLockTask`'s silent-vs-pinning
  split). Honest, not best-effort: returns `false` on a non-provisioned
  device instead of pretending to succeed, and the handler reports that back
  as an `AppResult.Error` rather than a silent no-op — same pattern as
  Phase 6's kiosk/screen-pinning limitation.
- `CLEAR_CACHE` → `ContentRepository.clearDownloadedMedia()` (resets every
  media file's Room row to `PENDING`/no local path) + deletes everything
  under `@MediaStorageDir`, then `enqueueNow()` so content redownloads
  promptly instead of sitting broken until the next periodic sync.

`HeartbeatWorker` is today's only caller: on a successful heartbeat it maps
each `CommandDto` to a `PendingCommand` (`DeviceCommand.valueOf(type)`, same
convention as `ContentType`/`ScheduleType` elsewhere), calls
`DeviceCommandHandler.handle`, then acknowledges via the now-implemented
`DeviceRemoteDataSource.acknowledgeCommand` (`POST /devices/commands/ack`,
wire shape already in `docs/API_CONTRACT.md` since Phase 4/5). Each command's
mapping+handling is wrapped individually — one malformed or unrecognized
command can't abort the rest of the batch or fail the whole heartbeat, same
rule as `ContentDownloader`'s per-item error isolation.

`FakeBackendData` now actually simulates the backend issuing commands (per
the spec's fake-backend checklist), deterministically: a `SYNC_NOW` every 4th
heartbeat if nothing is already pending, cleared on acknowledgment — same
modulo-counter style as its existing auth/network-error simulation.

## Kiosk & boot: HOME role, Device Owner, Lock Task (ad hoc, post-Phase-7)

Requested outside the numbered phase sequence, after Phase 7: reliable
boot-to-signage with real kiosk enforcement. Two independent mechanisms,
often confused with each other — this section exists specifically to keep
them straight, per the user's explicit instruction not to claim HOME+DEFAULT
alone provides kiosk security.

**HOME role (boot auto-launch, no enforcement)**: `MainActivity`'s manifest
gained a second intent filter (`android.intent.category.HOME` + `DEFAULT`,
alongside the existing `LAUNCHER`/`LEANBACK_LAUNCHER` one), making Signora a
selectable Home-app candidate. That's a static, declarative eligibility flag
only — nothing about it *assigns* the role. Which app actually answers
`ACTION_MAIN`/`HOME` is tracked by Android's `RoleManager` as a single
runtime OS setting (persisted independently of any app, surviving reboots),
changeable only by the user (Settings, or the system's own Home-picker
dialog) or a privileged caller (`adb shell cmd role add-role-holder
android.app.role.HOME <package>` — same privilege class as `set-home-activity`,
not something a regular app can do to itself). **Verified on real hardware**
(Amlogic ZX5M, `com.android.launcher3` as its original launcher — a generic
AOSP box, not Google-TV-certified): assigning the role + a *graceful* reboot
reliably auto-launches Signora with zero manual interaction after boot.
**Also verified**: an abrupt power cut (unplug/replug) is not equivalent —
this box's firmware has a "resume last foreground app" recovery behavior on
unclean shutdown that bypasses normal Home resolution entirely; a graceful
`adb reboot` (or the device's own Settings → Restart) is required to observe
the real Home-role behavior. **Also verified, and explicitly documented
since Google TV behaves differently**: on a Google-TV-*certified* image (the
`sdk_google_atv64_arm64` emulator), the system TV Launcher refuses to yield
even after `RoleManager` reports Signora as the role holder — a platform
restriction on certified builds, not a Signora defect.

HOME role alone provides **zero enforcement**: Back/Recents/Settings all
still work normally, and any user can pick a different Home app at any time.
That's exactly what the next mechanism is for.

**Device Owner + Lock Task (real enforcement)**: `SignoraDeviceAdminReceiver`
+ `res/xml/device_admin.xml` (both already existed from Phase 6, reused
verbatim — the component `dpm set-device-owner` needs to designate) plus
`KioskManager.isDeviceOwner` (queries `DevicePolicyManager.isDeviceOwnerApp`
at runtime — **never** inferred from build type or from the APK simply being
installed) gate everything real. `KioskManager.startLockTask()` now does
*nothing at all* on a non-provisioned device (logged, not attempted) —
"Normal/Launcher" per the diagram this phase was scoped against — rather
than Phase 6's screen-pinning fallback, since that pinning never
functionally engaged on this project's TV hardware anyway (see the
Phase 6 section above) and the new gating matches the production model
exactly: every non-trivial kiosk behavior requires Device Owner, full stop.
When `isDeviceOwner`, `startLockTask()` also calls:
- `setLockTaskFeatures(admin, LOCK_TASK_FEATURE_SYSTEM_INFO)` — Lock Task's
  *default* (no features enabled) already blocks Home, Recents,
  Notifications and Overview entirely; this one addition only keeps the
  status-bar clock/system-info readable for an operator glancing at the box.
  It does not expose the notification shade or quick settings, so it opens
  no escape route.
- `addUserRestriction(DISALLOW_SAFE_BOOT)` — Safe Mode disables every
  third-party app, dropping straight to the system launcher; it's the
  single most common way to bypass any kiosk launcher, so disallowing it is
  close to mandatory for a real deployment.
- `addUserRestriction(DISALLOW_FACTORY_RESET)` — defense in depth for any
  factory-reset path that doesn't go through Settings (which Lock Task
  already makes unreachable). Both restrictions are cleared automatically by
  Android when Device Owner is removed — see `docs/DEVICE_PROVISIONING.md`.

**Fixed a real hidden-backdoor bug found while implementing this**:
`AppNavigation`'s route-reactive effect used to call `stopLockTask()` any
time the current route wasn't Signage — including the admin-escape
navigation to Diagnostics. That meant, in *every* build including release,
long-press OK/Select silently exited Lock Task Mode as a side effect of
viewing Diagnostics. Fixed: the effect now only ever *engages* Lock Task on
entering Signage; it never auto-releases it. Diagnostics is in-app Compose
navigation within the same Activity/task, so viewing it was never something
that actually required releasing Lock Task Mode.

**Development vs. Production kiosk**: identical up through Device Owner +
Lock Task engagement — the only difference is whether an *exit* exists, and
that's gated by `BuildConfig.DEBUG` (`app/build.gradle.kts` opts into
`buildFeatures.buildConfig` for exactly this), never by Device Owner status
(which stays purely a runtime provisioning check, per the spec's explicit
warning not to conflate the two). `feature:diagnostics`'s `DiagnosticsScreen`
takes `showExitKioskAction`/`onExitKiosk` params; `AppNavigation` passes
`BuildConfig.DEBUG` and `{ kioskManager.stopLockTask(activity) }` — the
*only* code path anywhere in the app that can release Lock Task Mode. In a
release build this is unreachable at runtime (`BuildConfig.DEBUG` is a
compile-time `false`); note the app's release build type currently has R8
optimization disabled (`optimization { enable = false }` in
`app/build.gradle.kts`), so this is "unreachable," not literally stripped
from the APK's bytecode — worth knowing precisely, not overclaiming. The
Diagnostics screen also surfaces `isDeviceOwner`/`isLockTaskActive`
read-only, for operator visibility.

Real Device Owner-provisioned Lock Task enforcement (the "no normal exit"
guarantee) has not been verified on a provisioned device as of this
writing — that requires the separate, manual, explicitly-approved
provisioning step in `docs/DEVICE_PROVISIONING.md`, deliberately never done
against the shared development device.

## What's still deliberately not present

Per the project spec's phased execution rule, the following are out of scope
until their named phase (or, for HDMI-CEC, aren't assigned to any of the 9
named phases at all) and are not present anywhere in this codebase yet:
`feature:settings` (still a placeholder) and HDMI-CEC handling.
